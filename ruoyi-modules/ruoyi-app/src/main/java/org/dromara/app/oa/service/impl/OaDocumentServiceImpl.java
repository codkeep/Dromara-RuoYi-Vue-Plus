package org.dromara.app.oa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.app.oa.domain.OaDocument;
import org.dromara.app.oa.domain.OaDocumentReader;
import org.dromara.app.oa.domain.bo.OaDocumentBo;
import org.dromara.app.oa.domain.vo.OaDocumentVo;
import org.dromara.app.oa.mapper.OaDocumentMapper;
import org.dromara.app.oa.mapper.OaDocumentReaderMapper;
import org.dromara.app.oa.service.IOaDocumentService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
 * 公文主Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-17
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OaDocumentServiceImpl implements IOaDocumentService {

    private static final String DOCUMENT_BUSINESS_TYPE = "oa_document";
    private static final Integer DOCUMENT_FILE_POSITION = 1;
    private static final Long RECALL_NOT_REQUIRED = 0L;
    private static final Long RECALL_PENDING = 1L;
    private static final Long RECALL_COMPLETED = 2L;

    private final OaDocumentMapper baseMapper;
    private final OaDocumentReaderMapper oaDocumentReaderMapper;
    private final JdbcTemplate jdbcTemplate;

    /**
     * 查询公文主
     *
     * @param id 主键
     * @return 公文主
     */
    @Override
    public OaDocumentVo queryById(Long id){
        OaDocumentVo vo = baseMapper.selectVoById(id);
        enrichDocuments(vo == null ? Collections.emptyList() : List.of(vo));
        return vo;
    }

    /**
     * 分页查询公文主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公文主分页列表
     */
    @Override
    public TableDataInfo<OaDocumentVo> queryPageList(OaDocumentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OaDocument> lqw = buildQueryWrapper(bo);
        Page<OaDocumentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        enrichDocuments(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公文主列表
     *
     * @param bo 查询条件
     * @return 公文主列表
     */
    @Override
    public List<OaDocumentVo> queryList(OaDocumentBo bo) {
        LambdaQueryWrapper<OaDocument> lqw = buildQueryWrapper(bo);
        List<OaDocumentVo> list = baseMapper.selectVoList(lqw);
        enrichDocuments(list);
        return list;
    }

    private LambdaQueryWrapper<OaDocument> buildQueryWrapper(OaDocumentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OaDocument> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OaDocument::getId);
        lqw.like(StringUtils.isNotBlank(bo.getDocumentTitle()), OaDocument::getDocumentTitle, bo.getDocumentTitle());
        lqw.eq(bo.getDocumentTypeId() != null, OaDocument::getDocumentTypeId, bo.getDocumentTypeId());
        lqw.eq(bo.getDocumentSourceId() != null, OaDocument::getDocumentSourceId, bo.getDocumentSourceId());
        lqw.eq(bo.getSendDeptId() != null, OaDocument::getSendDeptId, bo.getSendDeptId());
        lqw.eq(bo.getUrgencyLevelId() != null, OaDocument::getUrgencyLevelId, bo.getUrgencyLevelId());
        lqw.eq(bo.getSecretLevelId() != null, OaDocument::getSecretLevelId, bo.getSecretLevelId());
        lqw.eq(bo.getIsRecall() != null, OaDocument::getIsRecall, bo.getIsRecall());
        lqw.eq(bo.getPublishDate() != null, OaDocument::getPublishDate, bo.getPublishDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDocumentNo()), OaDocument::getDocumentNo, bo.getDocumentNo());
        lqw.eq(StringUtils.isNotBlank(bo.getDocumentContent()), OaDocument::getDocumentContent, bo.getDocumentContent());
        return lqw;
    }

    /**
     * 新增公文主
     *
     * @param bo 公文主
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(OaDocumentBo bo) {
        OaDocument add = MapstructUtils.convert(bo, OaDocument.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            bindDocumentFiles(add.getId(), bo.getAttachmentOssIds());
            syncDocumentReaders(add.getId(), bo.getReaderUserIds());
        }
        return flag;
    }

    /**
     * 修改公文主
     *
     * @param bo 公文主
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(OaDocumentBo bo) {
        OaDocument update = MapstructUtils.convert(bo, OaDocument.class);
        validEntityBeforeSave(update);
        boolean success = baseMapper.updateById(update) > 0;
        if (success) {
            bindDocumentFiles(update.getId(), bo.getAttachmentOssIds());
            syncDocumentReaders(update.getId(), bo.getReaderUserIds());
        }
        return success;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OaDocument entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公文主信息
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
        clearDocumentFiles(ids);
        clearDocumentReaders(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    private void enrichDocuments(List<OaDocumentVo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Set<Long> documentIds = list.stream().map(OaDocumentVo::getId).filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Long> deptIds = list.stream().map(OaDocumentVo::getSendDeptId).filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Long> drafterIds = list.stream().map(OaDocumentVo::getCreateBy).filter(Objects::nonNull).collect(Collectors.toSet());

        Map<Long, String> deptNameMap = loadDeptNames(deptIds);
        Map<Long, String> userNameMap = loadUserNames(drafterIds);

        List<OaDocumentReader> readers = documentIds.isEmpty()
            ? List.of()
            : oaDocumentReaderMapper.selectList(Wrappers.<OaDocumentReader>lambdaQuery().in(OaDocumentReader::getDocumentId, documentIds));
        Set<Long> readerUserIds = readers.stream().map(OaDocumentReader::getUserId).filter(Objects::nonNull).collect(Collectors.toSet());
        userNameMap.putAll(loadUserNames(readerUserIds));
        Map<Long, List<OaDocumentReader>> readerMap = readers.stream().collect(Collectors.groupingBy(OaDocumentReader::getDocumentId));

        for (OaDocumentVo document : list) {
            List<OaDocumentReader> rows = readerMap.getOrDefault(document.getId(), List.of());
            List<Long> ids = rows.stream().map(OaDocumentReader::getUserId).filter(Objects::nonNull).distinct().toList();
            document.setReaderUserIds(ids);
            document.setReaderUserNames(ids.stream().map(id -> userNameMap.getOrDefault(id, "用户" + id)).collect(Collectors.joining("、")));
            document.setDrafterName(userNameMap.getOrDefault(document.getCreateBy(), "-"));
            document.setSendDeptName(deptNameMap.getOrDefault(document.getSendDeptId(), "-"));
            Long recallStatus = calculateRecallStatus(document.getIsRecall(), rows);
            document.setRecallStatus(recallStatus);
            document.setRecallStatusName(getRecallStatusName(recallStatus));
        }
    }

    private Long calculateRecallStatus(Long isRecall, List<OaDocumentReader> readers) {
        if (!Objects.equals(isRecall, 1L)) {
            return RECALL_NOT_REQUIRED;
        }
        if (readers == null || readers.isEmpty()) {
            return RECALL_PENDING;
        }
        boolean allRead = readers.stream().allMatch(item -> Objects.equals(item.getStatus(), 1L));
        return allRead ? RECALL_COMPLETED : RECALL_PENDING;
    }

    private String getRecallStatusName(Long recallStatus) {
        if (Objects.equals(recallStatus, RECALL_COMPLETED)) {
            return "已回执";
        }
        if (Objects.equals(recallStatus, RECALL_PENDING)) {
            return "待回执";
        }
        return "无需回执";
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

    private void syncDocumentReaders(Long documentId, List<Long> readerUserIds) {
        if (documentId == null) {
            return;
        }
        oaDocumentReaderMapper.delete(Wrappers.<OaDocumentReader>lambdaQuery().eq(OaDocumentReader::getDocumentId, documentId));
        if (readerUserIds == null || readerUserIds.isEmpty()) {
            return;
        }
        List<Long> distinctIds = readerUserIds.stream().filter(Objects::nonNull).distinct().toList();
        List<OaDocumentReader> rows = new ArrayList<>();
        for (Long userId : distinctIds) {
            OaDocumentReader reader = new OaDocumentReader();
            reader.setDocumentId(documentId);
            reader.setUserId(userId);
            reader.setStatus(0L);
            rows.add(reader);
        }
        oaDocumentReaderMapper.insertBatch(rows);
    }

    private void clearDocumentReaders(Collection<Long> documentIds) {
        if (documentIds == null || documentIds.isEmpty()) {
            return;
        }
        oaDocumentReaderMapper.delete(Wrappers.<OaDocumentReader>lambdaQuery().in(OaDocumentReader::getDocumentId, documentIds));
    }

    private void bindDocumentFiles(Long documentId, String attachmentOssIds) {
        if (documentId == null) {
            return;
        }
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id = ?",
            DOCUMENT_BUSINESS_TYPE, documentId
        );
        for (Long fileId : parseFileIds(attachmentOssIds)) {
            jdbcTemplate.update(
                "UPDATE sys_file SET business_type = ?, business_id = ?, position = ? WHERE id = ?",
                DOCUMENT_BUSINESS_TYPE, documentId, DOCUMENT_FILE_POSITION, fileId
            );
        }
    }

    private void clearDocumentFiles(Collection<Long> documentIds) {
        if (documentIds == null || documentIds.isEmpty()) {
            return;
        }
        String placeholders = documentIds.stream().map(id -> "?").collect(Collectors.joining(","));
        List<Object> params = new ArrayList<>();
        params.add(DOCUMENT_BUSINESS_TYPE);
        params.addAll(documentIds);
        jdbcTemplate.update(
            "UPDATE sys_file SET business_type = NULL, business_id = NULL, position = NULL WHERE business_type = ? AND business_id IN (" + placeholders + ")",
            params.toArray()
        );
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
}
