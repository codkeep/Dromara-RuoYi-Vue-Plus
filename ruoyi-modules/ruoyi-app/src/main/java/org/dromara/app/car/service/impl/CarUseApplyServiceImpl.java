package org.dromara.app.car.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xwpf.usermodel.*;
import org.dromara.app.car.domain.CarUseApply;
import org.dromara.app.car.domain.CarVehicle;
import org.dromara.app.car.domain.bo.CarUseApplyBo;
import org.dromara.app.car.domain.vo.CarUseApplyVo;
import org.dromara.app.car.mapper.CarUseApplyMapper;
import org.dromara.app.car.mapper.CarVehicleMapper;
import org.dromara.app.car.service.ICarUseApplyService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 出车申请Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CarUseApplyServiceImpl implements ICarUseApplyService {

    private final CarUseApplyMapper baseMapper;
    private final CarVehicleMapper carVehicleMapper;
    private final JdbcTemplate jdbcTemplate;

    /**
     * 查询出车申请
     *
     * @param id 主键
     * @return 出车申请
     */
    @Override
    public CarUseApplyVo queryById(Long id){
        CarUseApplyVo vo = baseMapper.selectVoById(id);
        enrichUseApplies(vo == null ? Collections.emptyList() : List.of(vo));
        return vo;
    }

    /**
     * 分页查询出车申请列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出车申请分页列表
     */
    @Override
    public TableDataInfo<CarUseApplyVo> queryPageList(CarUseApplyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CarUseApply> lqw = buildQueryWrapper(bo);
        Page<CarUseApplyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        enrichUseApplies(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出车申请列表
     *
     * @param bo 查询条件
     * @return 出车申请列表
     */
    @Override
    public List<CarUseApplyVo> queryList(CarUseApplyBo bo) {
        LambdaQueryWrapper<CarUseApply> lqw = buildQueryWrapper(bo);
        List<CarUseApplyVo> list = baseMapper.selectVoList(lqw);
        enrichUseApplies(list);
        return list;
    }

    private LambdaQueryWrapper<CarUseApply> buildQueryWrapper(CarUseApplyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CarUseApply> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CarUseApply::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getApplyNo()), CarUseApply::getApplyNo, bo.getApplyNo());
        lqw.eq(bo.getApplyVehicleDeptId() != null, CarUseApply::getApplyVehicleDeptId, bo.getApplyVehicleDeptId());
        lqw.eq(bo.getApplyDate() != null, CarUseApply::getApplyDate, bo.getApplyDate());
        lqw.eq(bo.getUseStartTime() != null, CarUseApply::getUseStartTime, bo.getUseStartTime());
        lqw.eq(bo.getUseEndTime() != null, CarUseApply::getUseEndTime, bo.getUseEndTime());
        lqw.eq(bo.getApplicantUserId() != null, CarUseApply::getApplicantUserId, bo.getApplicantUserId());
        lqw.eq(bo.getApplyDeptLeaderId() != null, CarUseApply::getApplyDeptLeaderId, bo.getApplyDeptLeaderId());
        lqw.eq(bo.getBranchLeaderId() != null, CarUseApply::getBranchLeaderId, bo.getBranchLeaderId());
        lqw.eq(StringUtils.isNotBlank(bo.getUseReason()), CarUseApply::getUseReason, bo.getUseReason());
        lqw.eq(bo.getDispatchDeptId() != null, CarUseApply::getDispatchDeptId, bo.getDispatchDeptId());
        lqw.eq(bo.getDispatchApproverUserId() != null, CarUseApply::getDispatchApproverUserId, bo.getDispatchApproverUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getRouteDesc()), CarUseApply::getRouteDesc, bo.getRouteDesc());
        lqw.eq(bo.getPlannedMileage() != null, CarUseApply::getPlannedMileage, bo.getPlannedMileage());
        lqw.eq(bo.getVehicleId() != null, CarUseApply::getVehicleId, bo.getVehicleId());
        lqw.eq(bo.getDriverUserId() != null, CarUseApply::getDriverUserId, bo.getDriverUserId());
        lqw.eq(bo.getApplyStatus() != null, CarUseApply::getApplyStatus, bo.getApplyStatus());
        return lqw;
    }

    /**
     * 新增出车申请
     *
     * @param bo 出车申请
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(CarUseApplyBo bo) {
        CarUseApply add = MapstructUtils.convert(bo, CarUseApply.class);
        if (StringUtils.isBlank(add.getApplyNo())) {
            add.setApplyNo(generateApplyNo());
        }
        if (add.getApplyDate() == null) {
            add.setApplyDate(new java.util.Date());
        }
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            if (add.getVehicleId() != null) {
                CarVehicle vehicle = carVehicleMapper.selectById(add.getVehicleId());
                if (vehicle != null) {
                    vehicle.setVehicleStatus(2L);
                    carVehicleMapper.updateById(vehicle);
                }
            }
        }
        return flag;
    }

    /**
     * 修改出车申请
     *
     * @param bo 出车申请
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CarUseApplyBo bo) {
        CarUseApply update = MapstructUtils.convert(bo, CarUseApply.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public void downloadDispatchSheet(Long id, HttpServletResponse response) throws Exception {
        CarUseApplyVo detail = queryById(id);
        if (detail == null) {
            return;
        }
        String fileName = "派车单-" + detail.getApplyNo() + ".docx";
        FileUtils.setAttachmentResponseHeader(response, fileName);
        response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        try (XWPFDocument document = new XWPFDocument()) {
            XWPFParagraph title = document.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun titleRun = title.createRun();
            titleRun.setBold(true);
            titleRun.setFontSize(18);
            titleRun.setText("派 车 单");

            XWPFParagraph sub = document.createParagraph();
            sub.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun subRun = sub.createRun();
            subRun.setText("申请编号：" + defaultText(detail.getApplyNo()));

            XWPFTable table = document.createTable(10, 4);
            writeCell(table, 0, 0, "申请用车单位：");
            writeCell(table, 0, 1, defaultText(detail.getApplyVehicleDeptName()));
            writeCell(table, 0, 2, "申请日期：");
            writeCell(table, 0, 3, formatDateTime(detail.getApplyDate()));

            writeCell(table, 1, 0, "用车时间：");
            writeCell(table, 1, 1, formatDateTime(detail.getUseStartTime()) + " 至 " + formatDateTime(detail.getUseEndTime()));
            writeCell(table, 1, 2, "");
            writeCell(table, 1, 3, "");

            writeCell(table, 2, 0, "申请人：");
            writeCell(table, 2, 1, defaultText(detail.getApplicantUserName()));
            writeCell(table, 2, 2, "申请单位负责人：");
            writeCell(table, 2, 3, defaultText(detail.getApplyDeptLeaderName()));

            writeCell(table, 3, 0, "分管队领导：");
            writeCell(table, 3, 1, defaultText(detail.getBranchLeaderName()));
            writeCell(table, 3, 2, "派车部门负责人：");
            writeCell(table, 3, 3, defaultText(detail.getDispatchApproverName()));

            writeCell(table, 4, 0, "用车事由：");
            writeCell(table, 4, 1, defaultText(detail.getUseReason()));
            writeCell(table, 4, 2, "");
            writeCell(table, 4, 3, "");

            writeCell(table, 5, 0, "派车部门（实体）：");
            writeCell(table, 5, 1, defaultText(detail.getDispatchDeptName()));
            writeCell(table, 5, 2, "行驶公里数：");
            writeCell(table, 5, 3, defaultText(detail.getPlannedMileage()) + " 公里");

            writeCell(table, 6, 0, "起止及途经地点：");
            writeCell(table, 6, 1, defaultText(detail.getRouteDesc()));
            writeCell(table, 6, 2, "");
            writeCell(table, 6, 3, "");

            writeCell(table, 7, 0, "车牌号：");
            writeCell(table, 7, 1, defaultText(detail.getPlateNo()));
            writeCell(table, 7, 2, "驾驶员：");
            writeCell(table, 7, 3, defaultText(detail.getDriverName()));

            writeCell(table, 8, 0, "申请人签字");
            writeCell(table, 8, 1, "申请单位负责人签字");
            writeCell(table, 8, 2, "分管队领导签字");
            writeCell(table, 8, 3, "派车部门负责人签字");

            writeCell(table, 9, 0, "驾驶员签字");
            writeCell(table, 9, 1, "日期");
            writeCell(table, 9, 2, "");
            writeCell(table, 9, 3, "");

            XWPFParagraph foot = document.createParagraph();
            foot.setAlignment(ParagraphAlignment.CENTER);
            foot.createRun().setText("生成时间：" + formatDateTime(new java.util.Date()));
            document.write(response.getOutputStream());
        }
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CarUseApply entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出车申请信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    private void enrichUseApplies(List<CarUseApplyVo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Set<Long> deptIds = list.stream()
            .flatMap(item -> java.util.stream.Stream.of(item.getApplyVehicleDeptId(), item.getDispatchDeptId()))
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());
        Set<Long> userIds = list.stream()
            .flatMap(item -> java.util.stream.Stream.of(item.getApplicantUserId(), item.getApplyDeptLeaderId(), item.getBranchLeaderId(), item.getDispatchApproverUserId(), item.getDriverUserId()))
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());
        Set<Long> vehicleIds = list.stream().map(CarUseApplyVo::getVehicleId).filter(Objects::nonNull).collect(Collectors.toSet());

        Map<Long, String> deptMap = loadDeptNames(deptIds);
        Map<Long, String> userMap = loadUserNames(userIds);
        Map<Long, CarVehicle> vehicleMap = vehicleIds.isEmpty()
            ? Collections.emptyMap()
            : carVehicleMapper.selectByIds(vehicleIds).stream().collect(Collectors.toMap(CarVehicle::getId, item -> item));

        list.forEach(item -> {
            item.setApplyVehicleDeptName(deptMap.getOrDefault(item.getApplyVehicleDeptId(), "-"));
            item.setDispatchDeptName(deptMap.getOrDefault(item.getDispatchDeptId(), "-"));
            item.setApplicantUserName(userMap.getOrDefault(item.getApplicantUserId(), "-"));
            item.setApplyDeptLeaderName(userMap.getOrDefault(item.getApplyDeptLeaderId(), "-"));
            item.setBranchLeaderName(userMap.getOrDefault(item.getBranchLeaderId(), "-"));
            item.setDispatchApproverName(userMap.getOrDefault(item.getDispatchApproverUserId(), "-"));
            item.setDriverName(userMap.getOrDefault(item.getDriverUserId(), "-"));
            CarVehicle vehicle = vehicleMap.get(item.getVehicleId());
            if (vehicle != null) {
                item.setPlateNo(vehicle.getPlateNo());
                item.setBrandModel(vehicle.getBrandModel());
                item.setVehicleTypeId(vehicle.getVehicleTypeId());
            }
        });
    }

    private Map<Long, String> loadDeptNames(Set<Long> deptIds) {
        if (deptIds == null || deptIds.isEmpty()) {
            return Collections.emptyMap();
        }
        String placeholders = deptIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
            "SELECT dept_id, dept_name FROM sys_dept WHERE dept_id IN (" + placeholders + ")",
            deptIds.toArray()
        );
        Map<Long, String> map = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            Object id = row.get("dept_id");
            if (id instanceof Number number) {
                map.put(number.longValue(), String.valueOf(row.get("dept_name")));
            }
        }
        return map;
    }

    private Map<Long, String> loadUserNames(Set<Long> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return Collections.emptyMap();
        }
        String placeholders = userIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
            "SELECT user_id, nick_name, user_name FROM sys_user WHERE user_id IN (" + placeholders + ")",
            userIds.toArray()
        );
        Map<Long, String> map = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            Object id = row.get("user_id");
            if (id instanceof Number number) {
                String name = row.get("nick_name") == null || StringUtils.isBlank(String.valueOf(row.get("nick_name")))
                    ? String.valueOf(row.get("user_name"))
                    : String.valueOf(row.get("nick_name"));
                map.put(number.longValue(), name);
            }
        }
        return map;
    }

    private String generateApplyNo() {
        return new SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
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
}
