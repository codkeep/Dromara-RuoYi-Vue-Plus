package org.dromara.app.car.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xwpf.usermodel.*;
import org.dromara.app.car.domain.CarReturnRecord;
import org.dromara.app.car.domain.CarUseApply;
import org.dromara.app.car.domain.CarVehicle;
import org.dromara.app.car.domain.bo.CarReturnRecordBo;
import org.dromara.app.car.domain.vo.CarReturnRecordVo;
import org.dromara.app.car.mapper.CarReturnRecordMapper;
import org.dromara.app.car.mapper.CarUseApplyMapper;
import org.dromara.app.car.mapper.CarVehicleMapper;
import org.dromara.app.car.service.ICarReturnRecordService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 还车登记Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CarReturnRecordServiceImpl implements ICarReturnRecordService {

    private static final String RETURN_RECORD_BUSINESS_TYPE = "car_return_record";
    private static final int RETURN_RECORD_FILE_POSITION = 1;

    private final CarReturnRecordMapper baseMapper;
    private final CarUseApplyMapper carUseApplyMapper;
    private final CarVehicleMapper carVehicleMapper;
    private final JdbcTemplate jdbcTemplate;

    /**
     * 查询还车登记
     *
     * @param id 主键
     * @return 还车登记
     */
    @Override
    public CarReturnRecordVo queryById(Long id){
        CarReturnRecordVo vo = baseMapper.selectVoById(id);
        enrichReturnRecords(vo == null ? Collections.emptyList() : List.of(vo));
        return vo;
    }

    /**
     * 分页查询还车登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 还车登记分页列表
     */
    @Override
    public TableDataInfo<CarReturnRecordVo> queryPageList(CarReturnRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CarReturnRecord> lqw = buildQueryWrapper(bo);
        Page<CarReturnRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        enrichReturnRecords(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的还车登记列表
     *
     * @param bo 查询条件
     * @return 还车登记列表
     */
    @Override
    public List<CarReturnRecordVo> queryList(CarReturnRecordBo bo) {
        LambdaQueryWrapper<CarReturnRecord> lqw = buildQueryWrapper(bo);
        List<CarReturnRecordVo> list = baseMapper.selectVoList(lqw);
        enrichReturnRecords(list);
        return list;
    }

    private LambdaQueryWrapper<CarReturnRecord> buildQueryWrapper(CarReturnRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CarReturnRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CarReturnRecord::getId);
        lqw.eq(bo.getApplyId() != null, CarReturnRecord::getApplyId, bo.getApplyId());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyNo()), CarReturnRecord::getApplyNo, bo.getApplyNo());
        lqw.eq(bo.getVehicleId() != null, CarReturnRecord::getVehicleId, bo.getVehicleId());
        lqw.eq(bo.getDriverUserId() != null, CarReturnRecord::getDriverUserId, bo.getDriverUserId());
        lqw.eq(bo.getActualReturnTime() != null, CarReturnRecord::getActualReturnTime, bo.getActualReturnTime());
        lqw.eq(bo.getActualMileage() != null, CarReturnRecord::getActualMileage, bo.getActualMileage());
        lqw.eq(bo.getTollFee() != null, CarReturnRecord::getTollFee, bo.getTollFee());
        lqw.eq(bo.getParkingFee() != null, CarReturnRecord::getParkingFee, bo.getParkingFee());
        lqw.eq(bo.getMaintenanceFee() != null, CarReturnRecord::getMaintenanceFee, bo.getMaintenanceFee());
        lqw.eq(bo.getCarWashFee() != null, CarReturnRecord::getCarWashFee, bo.getCarWashFee());
        lqw.eq(bo.getOtherFee() != null, CarReturnRecord::getOtherFee, bo.getOtherFee());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherFeeRemark()), CarReturnRecord::getOtherFeeRemark, bo.getOtherFeeRemark());
        lqw.eq(bo.getTotalFee() != null, CarReturnRecord::getTotalFee, bo.getTotalFee());
        lqw.eq(bo.getVehicleConditionId() != null, CarReturnRecord::getVehicleConditionId, bo.getVehicleConditionId());
        lqw.eq(bo.getReturnUserId() != null, CarReturnRecord::getReturnUserId, bo.getReturnUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getDamageDesc()), CarReturnRecord::getDamageDesc, bo.getDamageDesc());
        return lqw;
    }

    /**
     * 新增还车登记
     *
     * @param bo 还车登记
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(CarReturnRecordBo bo) {
        CarReturnRecord add = MapstructUtils.convert(bo, CarReturnRecord.class);
        if (add.getTotalFee() == null) {
            add.setTotalFee(sumFees(add));
        }
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            bindAttachmentFiles(add.getId(), bo.getAttachmentFileIds());
            syncUseApplyAndVehicle(add);
        }
        return flag;
    }

    /**
     * 修改还车登记
     *
     * @param bo 还车登记
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(CarReturnRecordBo bo) {
        CarReturnRecord update = MapstructUtils.convert(bo, CarReturnRecord.class);
        validEntityBeforeSave(update);
        boolean success = baseMapper.updateById(update) > 0;
        if (success) {
            bindAttachmentFiles(update.getId(), bo.getAttachmentFileIds());
        }
        return success;
    }

    @Override
    public void downloadPrintFile(Long id, HttpServletResponse response) throws Exception {
        CarReturnRecordVo detail = queryById(id);
        if (detail == null) {
            return;
        }
        String fileName = "还车记录-" + detail.getApplyNo() + ".docx";
        FileUtils.setAttachmentResponseHeader(response, fileName);
        response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        try (XWPFDocument document = new XWPFDocument()) {
            XWPFParagraph title = document.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun titleRun = title.createRun();
            titleRun.setBold(true);
            titleRun.setFontSize(18);
            titleRun.setText("还 车 记 录");

            createSection(document, "基本信息", new String[][] {
                {"登记编号", defaultText(detail.getId())},
                {"申请编号", defaultText(detail.getApplyNo())},
                {"还车时间", formatDateTime(detail.getActualReturnTime())},
                {"还车人", defaultText(detail.getReturnUserName())},
                {"行驶里程", defaultText(detail.getActualMileage()) + " km"},
                {"车辆状况", defaultText(detail.getVehicleConditionId())}
            });

            createSection(document, "车辆信息", new String[][] {
                {"车牌号", defaultText(detail.getPlateNo())},
                {"品牌型号", defaultText(detail.getBrandModel())},
                {"车辆类型", defaultText(detail.getVehicleTypeId())}
            });

            createSection(document, "驾驶员信息", new String[][] {
                {"姓名", defaultText(detail.getDriverName())},
                {"联系电话", defaultText(detail.getDriverPhone())},
                {"所属部门", defaultText(detail.getDriverDeptName())}
            });

            XWPFParagraph feeTitle = document.createParagraph();
            feeTitle.createRun().setText("费用明细");
            XWPFTable feeTable = document.createTable(6, 3);
            writeCell(feeTable, 0, 0, "费用类型");
            writeCell(feeTable, 0, 1, "金额");
            writeCell(feeTable, 0, 2, "备注");
            writeCell(feeTable, 1, 0, "过路费"); writeCell(feeTable, 1, 1, formatMoney(detail.getTollFee())); writeCell(feeTable, 1, 2, "");
            writeCell(feeTable, 2, 0, "停车费"); writeCell(feeTable, 2, 1, formatMoney(detail.getParkingFee())); writeCell(feeTable, 2, 2, "");
            writeCell(feeTable, 3, 0, "维修费用"); writeCell(feeTable, 3, 1, formatMoney(detail.getMaintenanceFee())); writeCell(feeTable, 3, 2, "");
            writeCell(feeTable, 4, 0, "洗车费用"); writeCell(feeTable, 4, 1, formatMoney(detail.getCarWashFee())); writeCell(feeTable, 4, 2, "");
            writeCell(feeTable, 5, 0, "其他费用"); writeCell(feeTable, 5, 1, formatMoney(detail.getOtherFee())); writeCell(feeTable, 5, 2, defaultText(detail.getOtherFeeRemark()));

            XWPFParagraph total = document.createParagraph();
            total.setAlignment(ParagraphAlignment.RIGHT);
            total.createRun().setText("总费用： " + formatMoney(detail.getTotalFee()));

            createSection(document, "损坏描述", new String[][] {
                {"描述", defaultText(detail.getDamageDesc())}
            });

            XWPFParagraph time = document.createParagraph();
            time.createRun().setText("登记时间： " + formatDateTime(detail.getCreateTime()));

            document.write(response.getOutputStream());
        }
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CarReturnRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除还车登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        clearAttachmentFiles(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    private void enrichReturnRecords(List<CarReturnRecordVo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Set<Long> userIds = list.stream()
            .flatMap(item -> java.util.stream.Stream.of(item.getDriverUserId(), item.getReturnUserId()))
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());
        Set<Long> vehicleIds = list.stream().map(CarReturnRecordVo::getVehicleId).filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Long> recordIds = list.stream().map(CarReturnRecordVo::getId).filter(Objects::nonNull).collect(Collectors.toSet());

        Map<Long, String> userNameMap = loadUserNames(userIds);
        Map<Long, Map<String, Object>> userInfoMap = loadUserInfo(userIds);
        Map<Long, String> attachmentFileMap = loadAttachmentFileIds(recordIds);
        Map<Long, CarVehicle> vehicleMap = vehicleIds.isEmpty()
            ? Collections.emptyMap()
            : carVehicleMapper.selectByIds(vehicleIds).stream().collect(Collectors.toMap(CarVehicle::getId, item -> item));

        list.forEach(item -> {
            item.setReturnUserName(userNameMap.getOrDefault(item.getReturnUserId(), "-"));
            item.setDriverName(userNameMap.getOrDefault(item.getDriverUserId(), "-"));
            Map<String, Object> userInfo = userInfoMap.get(item.getDriverUserId());
            if (userInfo != null) {
                item.setDriverPhone(String.valueOf(userInfo.getOrDefault("phonenumber", "-")));
                item.setDriverDeptName(String.valueOf(userInfo.getOrDefault("dept_name", "-")));
            }
            CarVehicle vehicle = vehicleMap.get(item.getVehicleId());
            if (vehicle != null) {
                item.setPlateNo(vehicle.getPlateNo());
                item.setBrandModel(vehicle.getBrandModel());
                item.setVehicleTypeId(vehicle.getVehicleTypeId());
            }
            item.setAttachmentFileIds(attachmentFileMap.getOrDefault(item.getId(), ""));
        });
    }

    private void bindAttachmentFiles(Long businessId, String fileIds) {
        if (businessId == null) {
            return;
        }
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id = ?",
            RETURN_RECORD_BUSINESS_TYPE, businessId
        );
        for (Long fileId : parseFileIds(fileIds)) {
            jdbcTemplate.update(
                "UPDATE sys_file SET business_type = ?, business_id = ?, position = ? WHERE id = ?",
                RETURN_RECORD_BUSINESS_TYPE, businessId, RETURN_RECORD_FILE_POSITION, fileId
            );
        }
    }

    private void clearAttachmentFiles(Collection<Long> businessIds) {
        if (businessIds == null || businessIds.isEmpty()) {
            return;
        }
        String placeholders = businessIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Object> params = new ArrayList<>();
        params.add(RETURN_RECORD_BUSINESS_TYPE);
        params.addAll(businessIds);
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id IN (" + placeholders + ")",
            params.toArray()
        );
    }

    private Map<Long, String> loadAttachmentFileIds(Set<Long> businessIds) {
        if (businessIds == null || businessIds.isEmpty()) {
            return Collections.emptyMap();
        }
        String placeholders = businessIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Object> params = new ArrayList<>();
        params.add(RETURN_RECORD_BUSINESS_TYPE);
        params.addAll(businessIds);
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
            "SELECT business_id, id FROM sys_file WHERE business_type = ? AND business_id IN (" + placeholders + ") ORDER BY position ASC, id ASC",
            params.toArray()
        );
        Map<Long, List<Long>> grouped = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            Object businessId = row.get("business_id");
            Object fileId = row.get("id");
            if (businessId instanceof Number businessNumber && fileId instanceof Number fileNumber) {
                grouped.computeIfAbsent(businessNumber.longValue(), key -> new ArrayList<>()).add(fileNumber.longValue());
            }
        }
        Map<Long, String> result = new LinkedHashMap<>();
        grouped.forEach((key, value) -> result.put(key, value.stream().map(String::valueOf).collect(Collectors.joining(","))));
        return result;
    }

    private void syncUseApplyAndVehicle(CarReturnRecord record) {
        if (record.getApplyId() != null) {
            CarUseApply apply = carUseApplyMapper.selectById(record.getApplyId());
            if (apply != null) {
                apply.setApplyStatus(4L);
                carUseApplyMapper.updateById(apply);
            }
        }
        if (record.getVehicleId() != null) {
            CarVehicle vehicle = carVehicleMapper.selectById(record.getVehicleId());
            if (vehicle != null) {
                vehicle.setVehicleStatus(Objects.equals(record.getVehicleConditionId(), 1L) ? 1L : 3L);
                vehicle.setCurrentMileage(record.getActualMileage());
                carVehicleMapper.updateById(vehicle);
            }
        }
    }

    private Long sumFees(CarReturnRecord record) {
        return n(record.getTollFee()) + n(record.getParkingFee()) + n(record.getMaintenanceFee()) + n(record.getCarWashFee()) + n(record.getOtherFee());
    }

    private Long n(Long value) {
        return value == null ? 0L : value;
    }

    private List<Long> parseFileIds(String rawIds) {
        if (StringUtils.isBlank(rawIds)) {
            return List.of();
        }
        List<Long> ids = new ArrayList<>();
        for (String segment : rawIds.split(",")) {
            if (StringUtils.isBlank(segment)) {
                continue;
            }
            try {
                ids.add(Long.parseLong(segment.trim()));
            } catch (NumberFormatException ignored) {
                // ignore illegal id
            }
        }
        return ids;
    }

    private Map<Long, String> loadUserNames(Set<Long> userIds) {
        if (userIds == null || userIds.isEmpty()) return Collections.emptyMap();
        String placeholders = userIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
            "SELECT user_id, nick_name, user_name FROM sys_user WHERE user_id IN (" + placeholders + ")",
            userIds.toArray()
        );
        Map<Long, String> result = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            Object id = row.get("user_id");
            if (id instanceof Number number) {
                String name = row.get("nick_name") == null || StringUtils.isBlank(String.valueOf(row.get("nick_name")))
                    ? String.valueOf(row.get("user_name"))
                    : String.valueOf(row.get("nick_name"));
                result.put(number.longValue(), name);
            }
        }
        return result;
    }

    private Map<Long, Map<String, Object>> loadUserInfo(Set<Long> userIds) {
        if (userIds == null || userIds.isEmpty()) return Collections.emptyMap();
        String placeholders = userIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
            "SELECT u.user_id, u.phonenumber, d.dept_name FROM sys_user u LEFT JOIN sys_dept d ON u.dept_id = d.dept_id WHERE u.user_id IN (" + placeholders + ")",
            userIds.toArray()
        );
        Map<Long, Map<String, Object>> result = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            Object id = row.get("user_id");
            if (id instanceof Number number) {
                result.put(number.longValue(), row);
            }
        }
        return result;
    }

    private void createSection(XWPFDocument document, String title, String[][] rows) {
        XWPFParagraph sectionTitle = document.createParagraph();
        sectionTitle.createRun().setText(title);
        XWPFTable table = document.createTable(rows.length, 2);
        for (int i = 0; i < rows.length; i++) {
            writeCell(table, i, 0, rows[i][0]);
            writeCell(table, i, 1, rows[i][1]);
        }
    }

    private void writeCell(XWPFTable table, int row, int col, String text) {
        table.getRow(row).getCell(col).setText(text == null ? "" : text);
    }

    private String defaultText(Object value) {
        return value == null || StringUtils.isBlank(String.valueOf(value)) ? "" : String.valueOf(value);
    }

    private String formatDateTime(java.util.Date value) {
        return value == null ? "" : new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(value);
    }

    private String formatMoney(Object value) {
        return "￥" + String.format("%.2f", value == null ? 0D : Double.parseDouble(String.valueOf(value)));
    }
}
