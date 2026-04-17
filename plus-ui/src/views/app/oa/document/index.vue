<template>
  <div class="p-2 document-page">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="公文标题" prop="documentTitle">
              <el-input v-model="queryParams.documentTitle" placeholder="请输入公文标题" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="公文类型" prop="documentTypeId">
              <el-select v-model="queryParams.documentTypeId" placeholder="请选择公文类型" clearable class="!w-[200px]">
                <el-option v-for="item in oa_document_type" :key="item.value" :label="item.label" :value="Number(item.value)" />
              </el-select>
            </el-form-item>
            <el-form-item label="公文来源" prop="documentSourceId">
              <el-select v-model="queryParams.documentSourceId" placeholder="请选择公文来源" clearable class="!w-[200px]">
                <el-option v-for="item in oa_document_source" :key="item.value" :label="item.label" :value="Number(item.value)" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="never">
      <template #header>
        <div class="document-page__header">
          <div>
            <div class="document-page__title">公文管理</div>
            <div class="document-page__subtitle">公司内部公文流转、审批管理、支持密级设定和归档管理</div>
          </div>
          <div class="document-page__actions">
            <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
            <el-button type="success" icon="Plus" @click="handleAdd" v-hasPermi="['oa:document:add']">新建公文</el-button>
          </div>
        </div>
      </template>

      <el-table v-loading="loading" border :data="documentList">
        <el-table-column label="公文标题" prop="documentTitle" min-width="180" show-overflow-tooltip />
        <el-table-column label="类型" align="center" width="100">
          <template #default="{ row }">
            <dict-tag :options="oa_document_type" :value="row.documentTypeId" :show-value="false" />
          </template>
        </el-table-column>
        <el-table-column label="来源" align="center" width="110">
          <template #default="{ row }">
            <dict-tag :options="oa_document_source" :value="row.documentSourceId" :show-value="false" />
          </template>
        </el-table-column>
        <el-table-column label="密级" align="center" width="90">
          <template #default="{ row }">
            <dict-tag :options="oa_document_secret_level" :value="row.secretLevelId" :show-value="false" />
          </template>
        </el-table-column>
        <el-table-column label="拟稿人" align="center" prop="drafterName" width="100" />
        <el-table-column label="发文部门" align="center" prop="sendDeptName" min-width="120" />
        <el-table-column label="创建日期" align="center" width="120">
          <template #default="{ row }">
            <span>{{ formatDate(row.createTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="发布日期" align="center" width="120">
          <template #default="{ row }">
            <span>{{ formatDate(row.publishDate) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="文档编号" align="center" prop="documentNo" width="100" />
        <el-table-column label="紧急程度" align="center" width="100">
          <template #default="{ row }">
            <dict-tag :options="oa_document_urgency_level" :value="row.urgencyLevelId" :show-value="false" />
          </template>
        </el-table-column>
        <el-table-column label="回执状态" align="center" width="100">
          <template #default="{ row }">
            <el-tag :type="getRecallStatusTagType(row.recallStatus)">{{ row.recallStatusName || getRecallStatusName(row.recallStatus) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" fixed="right" width="150">
          <template #default="{ row }">
            <el-button link type="primary" @click="handleView(row)">查看</el-button>
            <el-button link type="primary" @click="handleUpdate(row)" v-hasPermi="['oa:document:edit']">编辑</el-button>
            <el-button link type="danger" @click="handleDelete(row)" v-hasPermi="['oa:document:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <el-dialog :title="dialog.title" v-model="dialog.visible" width="1080px" append-to-body destroy-on-close>
      <template v-if="isViewMode">
        <div class="document-detail">
          <div class="document-detail__content">
            <div class="document-detail__content-title">{{ form.documentTitle || '-' }}</div>
            <div class="document-detail__html" v-html="form.documentContent || '暂无内容'" />
          </div>
          <div class="document-detail__side">
            <div class="document-detail__card">
              <div class="document-detail__card-header">
                <span>公文信息</span>
                <el-tag type="success">{{ form.publishDate ? '已发布' : '草稿' }}</el-tag>
              </div>
              <div class="document-detail__info-grid">
                <div><span class="label">公文标题</span><div class="value">{{ form.documentTitle || '-' }}</div></div>
                <div><span class="label">文档编号</span><div class="value">{{ form.documentNo || '-' }}</div></div>
                <div><span class="label">公文类型</span><div class="value">{{ getDictLabel(oa_document_type, form.documentTypeId) }}</div></div>
                <div><span class="label">来源</span><div class="value">{{ getDictLabel(oa_document_source, form.documentSourceId) }}</div></div>
                <div><span class="label">密级</span><div class="value">{{ getDictLabel(oa_document_secret_level, form.secretLevelId) }}</div></div>
                <div><span class="label">紧急程度</span><div class="value">{{ getDictLabel(oa_document_urgency_level, form.urgencyLevelId) }}</div></div>
                <div><span class="label">拟稿人</span><div class="value">{{ form.drafterName || '-' }}</div></div>
                <div><span class="label">发文部门</span><div class="value">{{ form.sendDeptName || '-' }}</div></div>
                <div><span class="label">回执要求</span><div class="value">{{ Number(form.isRecall) === 1 ? '需要回执' : '无需回执' }}</div></div>
                <div><span class="label">回执状态</span><div class="value">{{ form.recallStatusName || '-' }}</div></div>
                <div><span class="label">创建时间</span><div class="value">{{ formatDateTime(form.createTime) }}</div></div>
                <div><span class="label">发布时间</span><div class="value">{{ formatDate(form.publishDate) }}</div></div>
              </div>
            </div>
            <div class="document-detail__card">
              <div class="document-detail__card-header"><span>附件信息</span></div>
              <div class="document-detail__card-body">
                <SysFileUpload
                  v-model="form.attachmentOssIds"
                  :business-id="form.id"
                  :position="1"
                  :disabled="true"
                  business-type="oa_document"
                />
              </div>
            </div>
            <div class="document-detail__card">
              <div class="document-detail__card-header"><span>权限信息</span></div>
              <div class="document-detail__card-body">
                <div class="label mb-2">可阅读人员</div>
                <div class="value">{{ form.readerUserNames || '无' }}</div>
              </div>
            </div>
          </div>
        </div>
      </template>

      <el-form v-else ref="documentFormRef" :model="form" :rules="rules" label-width="100px">
        <div class="document-form__grid">
          <el-form-item label="公文标题" prop="documentTitle" class="document-form__grid-full">
            <el-input v-model="form.documentTitle" maxlength="100" placeholder="请输入公文标题" show-word-limit />
          </el-form-item>
          <el-form-item label="公文类型" prop="documentTypeId">
            <el-select v-model="form.documentTypeId" placeholder="请选择公文类型" class="w-full">
              <el-option v-for="item in oa_document_type" :key="item.value" :label="item.label" :value="Number(item.value)" />
            </el-select>
          </el-form-item>
          <el-form-item label="公文来源" prop="documentSourceId">
            <el-select v-model="form.documentSourceId" placeholder="请选择公文来源" class="w-full">
              <el-option v-for="item in oa_document_source" :key="item.value" :label="item.label" :value="Number(item.value)" />
            </el-select>
          </el-form-item>
          <el-form-item label="发文部门" prop="sendDeptId">
            <el-select v-model="form.sendDeptId" placeholder="请选择使用部门" class="w-full" filterable>
              <el-option v-for="item in deptOptions" :key="item.deptId || item.id" :label="item.deptName" :value="Number(item.deptId || item.id)" />
            </el-select>
          </el-form-item>
          <el-form-item label="紧急程度" prop="urgencyLevelId">
            <el-select v-model="form.urgencyLevelId" placeholder="请选择紧急程度" class="w-full">
              <el-option v-for="item in oa_document_urgency_level" :key="item.value" :label="item.label" :value="Number(item.value)" />
            </el-select>
          </el-form-item>
          <el-form-item label="密级" prop="secretLevelId">
            <el-select v-model="form.secretLevelId" placeholder="请选择密级" class="w-full">
              <el-option v-for="item in oa_document_secret_level" :key="item.value" :label="item.label" :value="Number(item.value)" />
            </el-select>
          </el-form-item>
          <el-form-item label="回执" prop="isRecall">
            <el-switch v-model="form.isRecall" :active-value="1" :inactive-value="0" />
          </el-form-item>
          <el-form-item label="可阅读人员" class="document-form__grid-full">
            <div class="document-reader-box">
              <div class="document-reader-box__tags">
                <el-tag v-for="user in readerUsers" :key="user.userId" closable @close="handleRemoveReader(user.userId)">
                  {{ user.nickName || user.userName }}
                </el-tag>
                <span v-if="!readerUsers.length" class="document-reader-box__placeholder">请选择</span>
              </div>
              <el-button link type="primary" @click="openReaderSelector">
                <el-icon><Search /></el-icon>
              </el-button>
            </div>
          </el-form-item>
          <el-form-item label="发布日期" prop="publishDate">
            <el-date-picker v-model="form.publishDate" type="date" value-format="YYYY-MM-DD HH:mm:ss" placeholder="选择日期" class="w-full" />
          </el-form-item>
          <el-form-item label="文档编号" prop="documentNo">
            <el-input v-model="form.documentNo" placeholder="请输入" />
          </el-form-item>
          <el-form-item label="公文内容" prop="documentContent" class="document-form__grid-full">
            <editor v-model="form.documentContent" :min-height="320" />
          </el-form-item>
          <el-form-item label="附件上传" prop="attachmentOssIds" class="document-form__grid-full">
            <SysFileUpload
              v-model="form.attachmentOssIds"
              :limit="10"
              :file-size="100"
              :file-type="['xls', 'xlsx', 'doc', 'docx', 'pdf', 'zip', 'rar', 'jpeg', 'png', 'jpg', 'tiff', 'jfif', 'bmp', 'pjp', 'apng', 'webp', 'svgz', 'heic', 'gif', 'svg', 'heif', 'icn', 'xbm', 'dib', 'tif', 'jpeg', 'avif', 'mp3', 'wav', 'mp4', 'mov']"
              :business-id="form.id"
              :position="1"
              business-type="oa_document"
            />
          </el-form-item>
        </div>
      </el-form>

      <template v-if="!isViewMode" #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <UserSelect ref="readerSelectRef" :multiple="true" :data="form.readerUserIds" @confirm-call-back="handleReaderSelect" />
  </div>
</template>

<script setup name="Document" lang="ts">
import { listDocument, getDocument, delDocument, addDocument, updateDocument } from '@/api/app/oa/document';
import { DocumentVO, DocumentQuery, DocumentForm } from '@/api/app/oa/document/types';
import { optionSelect as deptOptionSelect, listDept } from '@/api/system/dept';
import { optionSelect as userOptionSelect } from '@/api/system/user';
import UserSelect from '@/components/UserSelect/index.vue';
import SysFileUpload from '@/components/SysFileUpload/index.vue';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { oa_document_type, oa_document_source, oa_document_secret_level, oa_document_urgency_level } = toRefs<any>(
  proxy?.useDict('oa_document_type', 'oa_document_source', 'oa_document_secret_level', 'oa_document_urgency_level')
);

const documentList = ref<DocumentVO[]>([]);
const readerUsers = ref<any[]>([]);
const deptOptions = ref<any[]>([]);
const buttonLoading = ref(false);
const loading = ref(false);
const showSearch = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const documentFormRef = ref<ElFormInstance>();
const readerSelectRef = ref();

const dialog = reactive({
  visible: false,
  title: '',
  mode: 'add'
});

const initFormData: DocumentForm = {
  id: undefined,
  documentTitle: '',
  documentTypeId: undefined,
  documentSourceId: undefined,
  sendDeptId: undefined,
  urgencyLevelId: undefined,
  secretLevelId: undefined,
  isRecall: 0,
  publishDate: undefined,
  documentNo: '',
  documentContent: '',
  attachmentOssIds: '',
  readerUserIds: [],
  readerUserNames: '',
  drafterName: '',
  sendDeptName: '',
  recallStatus: 0,
  recallStatusName: '',
  createTime: undefined,
  createBy: undefined,
  remark: ''
};

const data = reactive<PageData<DocumentForm, DocumentQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    documentTitle: undefined,
    documentTypeId: undefined,
    documentSourceId: undefined,
    params: {}
  },
  rules: {
    documentTitle: [{ required: true, message: '公文标题不能为空', trigger: 'blur' }],
    documentTypeId: [{ required: true, message: '请选择公文类型', trigger: 'change' }],
    sendDeptId: [{ required: true, message: '请选择发文部门', trigger: 'change' }],
    urgencyLevelId: [{ required: true, message: '请选择紧急程度', trigger: 'change' }],
    secretLevelId: [{ required: true, message: '请选择密级', trigger: 'change' }],
    documentContent: [{ required: true, message: '请输入公文内容', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

const isViewMode = computed(() => dialog.mode === 'view');

const formatDate = (value?: string) => (value ? proxy?.parseTime(value, '{y}-{m}-{d}') : '-');
const formatDateTime = (value?: string) => (value ? proxy?.parseTime(value, '{y}-{m}-{d} {h}:{i}:{s}') : '-');

const getDictLabel = (options, value) => {
  if (value === undefined || value === null) {
    return '-';
  }
  return options.value?.find((item) => Number(item.value) === Number(value))?.label || '-';
};

const getRecallStatusName = (status?: number) => {
  if (Number(status) === 2) return '已回执';
  if (Number(status) === 1) return '待回执';
  return '无需回执';
};

const getRecallStatusTagType = (status?: number) => {
  if (Number(status) === 2) return 'success';
  if (Number(status) === 1) return 'warning';
  return 'info';
};

const loadDeptOptions = async () => {
  const res = await listDept();
  deptOptions.value = res.data || res.rows || [];
};

const loadReaderUsers = async (userIds: Array<string | number> = []) => {
  if (!userIds.length) {
    readerUsers.value = [];
    return;
  }
  const res = await userOptionSelect(userIds);
  readerUsers.value = res.data || [];
};

const getList = async () => {
  loading.value = true;
  try {
    const res = await listDocument(queryParams.value);
    documentList.value = res.rows || [];
    total.value = res.total || 0;
  } finally {
    loading.value = false;
  }
};

const reset = () => {
  form.value = { ...initFormData };
  readerUsers.value = [];
  documentFormRef.value?.resetFields();
};

const cancel = () => {
  dialog.visible = false;
  reset();
};

const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

const handleAdd = () => {
  reset();
  dialog.mode = 'add';
  dialog.title = '新建公文';
  dialog.visible = true;
};

const handleView = async (row: DocumentVO) => {
  reset();
  const res = await getDocument(row.id);
  Object.assign(form.value, initFormData, res.data || {});
  await loadReaderUsers((res.data?.readerUserIds || []) as Array<string | number>);
  dialog.mode = 'view';
  dialog.title = '公文详情';
  dialog.visible = true;
};

const handleUpdate = async (row?: DocumentVO) => {
  reset();
  const targetId = row?.id;
  if (!targetId) {
    return;
  }
  const res = await getDocument(targetId);
  Object.assign(form.value, initFormData, res.data || {});
  await loadReaderUsers((res.data?.readerUserIds || []) as Array<string | number>);
  dialog.mode = 'edit';
  dialog.title = '编辑公文';
  dialog.visible = true;
};

const openReaderSelector = () => {
  readerSelectRef.value?.open?.();
};

const handleReaderSelect = (users) => {
  readerUsers.value = Array.isArray(users) ? users : [];
  form.value.readerUserIds = readerUsers.value.map((item) => item.userId);
};

const handleRemoveReader = (userId) => {
  readerUsers.value = readerUsers.value.filter((item) => item.userId !== userId);
  form.value.readerUserIds = readerUsers.value.map((item) => item.userId);
};

const submitForm = () => {
  documentFormRef.value?.validate(async (valid: boolean) => {
    if (!valid) {
      return;
    }
    buttonLoading.value = true;
    try {
      const payload = {
        ...form.value,
        readerUserIds: form.value.readerUserIds || [],
        attachmentOssIds: form.value.attachmentOssIds || ''
      };
      if (payload.id) {
        await updateDocument(payload);
      } else {
        await addDocument(payload);
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    } finally {
      buttonLoading.value = false;
    }
  });
};

const handleDelete = async (row: DocumentVO) => {
  await proxy?.$modal.confirm(`是否确认删除公文“${row.documentTitle}”？`);
  await delDocument(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

onMounted(async () => {
  await Promise.all([getList(), loadDeptOptions()]);
});
</script>

<style scoped>
.document-page__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
}

.document-page__title {
  font-size: 16px;
  font-weight: 600;
  color: #1f2937;
}

.document-page__subtitle {
  margin-top: 4px;
  font-size: 12px;
  color: #94a3b8;
}

.document-page__actions {
  display: flex;
  align-items: center;
  gap: 10px;
}

.document-form__grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 0 20px;
}

.document-form__grid-full {
  grid-column: 1 / -1;
}

.document-reader-box {
  width: 100%;
  min-height: 40px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  padding: 6px 12px;
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
  background: #fff;
}

.document-reader-box__tags {
  display: flex;
  align-items: center;
  gap: 6px;
  flex-wrap: wrap;
  min-height: 26px;
}

.document-reader-box__placeholder {
  color: #c0c4cc;
}

.document-detail {
  display: grid;
  grid-template-columns: minmax(0, 1fr) 360px;
  gap: 16px;
  min-height: 640px;
}

.document-detail__content,
.document-detail__card {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  background: #fff;
}

.document-detail__content {
  padding: 16px;
}

.document-detail__content-title {
  font-size: 16px;
  font-weight: 600;
  color: #0f172a;
  margin-bottom: 16px;
}

.document-detail__html {
  min-height: 560px;
  color: #334155;
  line-height: 1.75;
}

.document-detail__side {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.document-detail__card-header {
  padding: 14px 16px;
  border-bottom: 1px solid #e5e7eb;
  font-weight: 600;
  color: #0f172a;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.document-detail__card-body {
  padding: 14px 16px;
}

.document-detail__info-grid {
  padding: 14px 16px;
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 14px 12px;
}

.label {
  display: block;
  font-size: 12px;
  color: #94a3b8;
  margin-bottom: 6px;
}

.value {
  font-size: 14px;
  color: #0f172a;
  line-height: 1.5;
  word-break: break-word;
}

@media (max-width: 1024px) {
  .document-detail {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .document-form__grid {
    grid-template-columns: 1fr;
  }
}
</style>
