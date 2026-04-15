<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
      :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="queryParams.projectName" placeholder="请输入项目名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="中标结果" prop="bidStatusId">
              <el-select v-model="queryParams.bidStatusId" placeholder="请选择中标结果" clearable class="!w-[180px]">
                <el-option v-for="option in co_bid_status" :key="option.value" :label="option.label"
                  :value="Number(option.value)" />
              </el-select>
            </el-form-item>
            <el-form-item label="开标日期">
              <el-date-picker v-model="bidOpenTimeRange" type="datetimerange" value-format="YYYY-MM-DD HH:mm:ss"
                range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" />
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
        <div class="flex flex-wrap items-center justify-between gap-3">
          <div>
            <div class="text-base font-semibold text-slate-800">投标管理</div>
            <div class="mt-1 text-xs text-slate-500">管理项目投标信息、进度跟踪、文档库和保证金等核心数据</div>
          </div>
          <div class="flex items-center gap-2">
            <el-button icon="Refresh" @click="loadPageData">刷新</el-button>
            <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['co:bid:add']">新增投标</el-button>
            <right-toolbar v-model:showSearch="showSearch" @queryTable="loadPageData" />
          </div>
        </div>
      </template>

      <div class="summary-grid">
        <div v-for="card in summaryCards" :key="card.label" class="summary-card">
          <div class="summary-card__icon" :class="card.iconClass">{{ card.iconText }}</div>
          <div class="summary-card__content">
            <div class="summary-card__value">{{ card.value }}</div>
            <div class="summary-card__label">{{ card.label }}</div>
            <div class="summary-card__desc">{{ card.desc }}</div>
          </div>
        </div>
      </div>

      <el-table v-loading="loading" border :data="bidList">
        <el-table-column label="项目名称" align="center" prop="projectName" min-width="180" show-overflow-tooltip />
        <el-table-column label="项目编号" align="center" prop="projectCode" min-width="120" />
        <el-table-column label="招标单位" align="center" prop="tenderUnit" min-width="180" show-overflow-tooltip />
        <el-table-column label="投标负责人" align="center" prop="projectManagerName" min-width="120" />
        <el-table-column label="投标日期" align="center" prop="registrationDeadline" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.registrationDeadline, '{y}-{m}-{d} {h}:{i}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="开标日期" align="center" prop="bidOpenTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.bidOpenTime, '{y}-{m}-{d} {h}:{i}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="投标金额" align="center" prop="quoteInfo" width="140">
          <template #default="scope">
            <span>{{ formatQuoteInfo(scope.row.quoteInfo) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="保证金" align="center" prop="bidBondAmount" width="140">
          <template #default="scope">
            <span>{{ formatMoney(scope.row.bidBondAmount) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="中标结果" align="center" prop="bidStatusId" width="120">
          <template #default="scope">
            <dict-tag :options="co_bid_status" :value="scope.row.bidStatusId" :show-value="false" />
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" fixed="right" width="180">
          <template #default="scope">
            <el-button link type="primary" @click="handleView(scope.row)">详情</el-button>
            <el-button link type="primary" @click="handleUpdate(scope.row)" v-hasPermi="['co:bid:edit']">编辑</el-button>
            <el-button link type="danger" @click="handleDelete(scope.row)" v-hasPermi="['co:bid:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize" @pagination="loadPageData" />
    </el-card>

    <el-dialog :title="dialog.title" v-model="dialog.visible" width="1020px" append-to-body destroy-on-close>
      <template v-if="isViewMode">
        <div class="detail-layout">
          <div class="detail-card">
            <div class="detail-card__header">
              <span class="detail-card__title">项目信息</span>
              <el-button type="primary" @click="switchToEdit">编辑</el-button>
            </div>
            <div class="detail-card__body">
              <div class="detail-grid detail-grid--two">
                <div class="detail-item">
                  <span class="detail-item__label">项目名称:</span>
                  <span class="detail-item__value detail-item__value--primary">{{ displayValue(form.projectName) }}</span>
                </div>
                <div class="detail-item">
                  <span class="detail-item__label">项目编号:</span>
                  <span class="detail-item__value">{{ displayValue(form.projectCode) }}</span>
                </div>
                <div class="detail-item">
                  <span class="detail-item__label">招标单位:</span>
                  <span class="detail-item__value">{{ displayValue(form.tenderUnit) }}</span>
                </div>
                <div class="detail-item">
                  <span class="detail-item__label">投标负责人:</span>
                  <span class="detail-item__value">{{ displayValue(form.projectManagerName) }}</span>
                </div>
                <div class="detail-item">
                  <span class="detail-item__label">报价情况:</span>
                  <span class="detail-item__value">{{ displayValue(form.quoteInfo) }}</span>
                </div>
                <div class="detail-item detail-item--tag">
                  <span class="detail-item__label">中标结果:</span>
                  <dict-tag v-if="form.bidStatusId !== undefined && form.bidStatusId !== null" :options="co_bid_status"
                    :value="form.bidStatusId" :show-value="false" />
                  <span v-else class="detail-item__value">-</span>
                </div>
                <div class="detail-item">
                  <span class="detail-item__label">投标日期:</span>
                  <span class="detail-item__value">{{ formatDateTime(form.registrationDeadline) }}</span>
                </div>
                <div class="detail-item">
                  <span class="detail-item__label">开标日期:</span>
                  <span class="detail-item__value">{{ formatDateTime(form.bidOpenTime) }}</span>
                </div>
              </div>
              <div class="detail-description">
                <div class="detail-item">
                  <span class="detail-item__label">项目描述:</span>
                </div>
                <div class="detail-description__content">
                  {{ displayValue(form.projectDesc) }}
                </div>
              </div>
            </div>
          </div>

          <div class="detail-card">
            <div class="detail-card__header">
              <span class="detail-card__title">保证金信息</span>
            </div>
            <div class="detail-card__body">
              <div class="detail-grid detail-grid--three">
                <div class="detail-item">
                  <span class="detail-item__label">保证金金额:</span>
                  <span class="detail-item__value">{{ formatMoney(form.bidBondAmount) }}</span>
                </div>
                <div class="detail-item">
                  <span class="detail-item__label">保证金形式:</span>
                  <span class="detail-item__value">{{ getDictLabel(co_bid_bond_form, form.bidBondFormId) }}</span>
                </div>
                <div class="detail-item detail-item--tag">
                  <span class="detail-item__label">保证金状态:</span>
                  <dict-tag v-if="form.bidBondStatusId !== undefined && form.bidBondStatusId !== null"
                    :options="co_bid_bond_status" :value="form.bidBondStatusId" :show-value="false" />
                  <span v-else class="detail-item__value">-</span>
                </div>
              </div>
            </div>
          </div>

          <div class="detail-card">
            <div class="detail-card__header">
              <span class="detail-card__title">投标团队</span>
            </div>
            <div class="detail-card__body">
              <div class="detail-grid detail-grid--one">
                <div class="detail-item">
                  <span class="detail-item__label">负责人电话:</span>
                  <span class="detail-item__value">{{ displayValue(form.projectManagerPhone) }}</span>
                </div>
              </div>
            </div>
          </div>

          <div class="detail-card">
            <div class="detail-card__header">
              <span class="detail-card__title">附件信息</span>
              <el-tag type="info">{{ `共 ${attachmentList.length} 个附件` }}</el-tag>
            </div>
            <div class="detail-card__body">
              <el-empty v-if="!attachmentList.length" description="暂无附件" :image-size="70" />
              <div v-else class="attachment-list">
                <div v-for="file in attachmentList" :key="file.ossId" class="attachment-item">
                  <div class="attachment-item__icon">
                    {{ getAttachmentBadgeText(file) }}
                  </div>
                  <div class="attachment-item__content">
                    <div class="attachment-item__name">{{ file.originalName || file.fileName }}</div>
                    <div class="attachment-item__meta">{{ formatAttachmentSize(file.ext1) }}</div>
                  </div>
                  <div class="attachment-item__actions">
                    <el-button link type="primary" @click="handlePreviewAttachment(file)">预览</el-button>
                    <el-button link type="primary" @click="handleDownloadAttachment(file)">下载</el-button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </template>

      <el-form v-else ref="bidFormRef" :model="form" :rules="rules" label-width="125px">
        <div class="form-section">
          <div class="form-section__title">基本信息</div>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="项目名称" prop="projectName">
                <el-input v-model="form.projectName" placeholder="请输入项目名称" maxlength="100" show-word-limit />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="项目编号" prop="projectCode">
                <el-input v-model="form.projectCode" placeholder="请输入项目编号" maxlength="100" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="招标单位" prop="tenderUnit">
                <el-input v-model="form.tenderUnit" placeholder="请输入招标单位" maxlength="200" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="招标单位联系人" prop="tenderUnitContactPerson">
                <el-input v-model="form.tenderUnitContactPerson" placeholder="请输入联系人姓名" maxlength="100" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="招标单位联系电话" prop="tenderUnitContactPhone">
                <el-input v-model="form.tenderUnitContactPhone" placeholder="请输入联系电话" maxlength="50" />
              </el-form-item>
            </el-col>
            <el-col :span="12"></el-col>
            <el-col :span="12">
              <el-form-item label="招标代理机构" prop="tenderAgency">
                <el-input v-model="form.tenderAgency" placeholder="请输入招标代理机构" maxlength="200" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="招标代理联系人" prop="tenderAgencyContactPerson">
                <el-input v-model="form.tenderAgencyContactPerson" placeholder="请输入招标代理联系人" maxlength="100" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="招标代理电话" prop="tenderAgencyPhone">
                <el-input v-model="form.tenderAgencyPhone" placeholder="请输入招标代理电话" maxlength="50" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="项目负责人" prop="projectManagerId">
                <el-input
                  v-model="form.projectManagerName"
                  readonly
                  placeholder="请选择项目负责人"
                  @click="handleManagerFieldClick"
                >
                  <template #suffix>
                    <el-icon><Search /></el-icon>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="24">
              <el-form-item label="项目描述" prop="projectDesc">
                <el-input v-model="form.projectDesc" type="textarea" :rows="4" placeholder="请输入项目描述" maxlength="500"
                  show-word-limit />
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <div class="form-section">
          <div class="form-section__title">重要时间节点</div>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="报名截止时间" prop="registrationDeadline">
                <el-date-picker v-model="form.registrationDeadline" type="datetime" value-format="YYYY-MM-DD HH:mm:ss"
                  placeholder="选择日期时间" class="w-full" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="开标日期" prop="bidOpenTime">
                <el-date-picker v-model="form.bidOpenTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss"
                  placeholder="选择开标日期时间" class="w-full" />
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <div class="form-section">
          <div class="form-section__title">金额信息</div>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="报价情况" prop="quoteInfo">
                <el-input v-model="form.quoteInfo" placeholder="请输入报价情况" maxlength="255" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="投标状态" prop="bidStatusId">
                <el-select v-model="form.bidStatusId" placeholder="请选择投标状态" class="w-full">
                  <el-option v-for="option in co_bid_status" :key="option.value" :label="option.label"
                    :value="Number(option.value)" />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <div class="form-section">
          <div class="form-section__title">保证金信息</div>
          <el-row :gutter="20">
            <el-col :span="8">
              <el-form-item label="保证金金额" prop="bidBondAmount">
                <el-input-number v-model="form.bidBondAmount" :min="0" :precision="2" class="w-full">
                  <template #suffix>
                    <span>元</span>
                  </template>
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="保证金形式" prop="bidBondFormId">
                <el-select v-model="form.bidBondFormId" placeholder="请选择" class="w-full">
                  <el-option v-for="option in co_bid_bond_form" :key="option.value" :label="option.label"
                    :value="Number(option.value)" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="保证金状态" prop="bidBondStatusId">
                <el-select v-model="form.bidBondStatusId" placeholder="请选择" class="w-full">
                  <el-option v-for="option in co_bid_bond_status" :key="option.value" :label="option.label"
                    :value="Number(option.value)" />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <div class="form-section">
          <div class="form-section__title">附件信息</div>
          <el-form-item label="附件上传" prop="attachmentOssIds">
            <file-upload v-model="form.attachmentOssIds" :limit="5" :file-size="100"
              :file-type="['pdf', 'doc', 'docx', 'xls', 'xlsx', 'jpg', 'jpeg', 'png']" />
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

    <UserSelect ref="userSelectRef" :multiple="false" :data="form.projectManagerId"
      @confirm-call-back="handleProjectManagerSelect" />
  </div>
</template>

<script setup name="Bid">
import { addBid, delBid, getBid, getBidSummary, listBid, updateBid } from '@/api/app/co/bid';
import { listByIds } from '@/api/system/oss';
import { getUser } from '@/api/system/user';

const { proxy } = getCurrentInstance();
const { co_bid_status, co_bid_bond_form, co_bid_bond_status } = toRefs(
  proxy?.useDict('co_bid_status', 'co_bid_bond_form', 'co_bid_bond_status')
);

const bidList = ref([]);
const bidOpenTimeRange = ref([]);
const buttonLoading = ref(false);
const loading = ref(false);
const showSearch = ref(true);
const total = ref(0);
const queryFormRef = ref();
const bidFormRef = ref();
const userSelectRef = ref();
const phonePattern = /^(1[3-9]\d{9}|0\d{2,3}-?\d{7,8})$/;
const attachmentList = ref([]);

const dialog = reactive({
  visible: false,
  title: '',
  mode: 'add'
});

const summary = reactive({
  totalCount: 0,
  activeCount: 0,
  progressingCount: 0,
  wonCount: 0,
  wonAmountTotal: 0
});

const initFormData = {
  id: undefined,
  projectName: '',
  projectCode: '',
  tenderUnit: '',
  tenderUnitContactPerson: '',
  tenderUnitContactPhone: '',
  tenderAgency: '',
  tenderAgencyContactPerson: '',
  tenderAgencyPhone: '',
  projectManagerId: undefined,
  projectManagerName: '',
  projectManagerPhone: '',
  projectDesc: '',
  registrationDeadline: undefined,
  bidOpenTime: undefined,
  quoteInfo: '',
  bidStatusId: undefined,
  bidBondAmount: 0,
  bidBondFormId: undefined,
  bidBondStatusId: undefined,
  attachmentOssIds: '',
  remark: ''
};

const data = reactive({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    projectName: undefined,
    bidStatusId: undefined,
    params: {}
  },
  rules: {
    projectName: [{ required: true, message: '项目名称不能为空', trigger: 'blur' }],
    tenderUnit: [{ required: true, message: '招标单位不能为空', trigger: 'blur' }],
    tenderUnitContactPhone: [{ pattern: phonePattern, message: '请输入正确的联系电话', trigger: 'blur' }],
    tenderAgencyPhone: [{ pattern: phonePattern, message: '请输入正确的联系电话', trigger: 'blur' }],
    registrationDeadline: [{ required: true, message: '报名截止时间不能为空', trigger: 'change' }],
    bidOpenTime: [{ required: true, message: '开标日期不能为空', trigger: 'change' }],
    quoteInfo: [{ required: true, message: '报价情况不能为空', trigger: 'blur' }],
    bidStatusId: [{ required: true, message: '投标状态不能为空', trigger: 'change' }],
    bidBondAmount: [{ required: true, message: '保证金金额不能为空', trigger: 'change' }],
    bidBondFormId: [{ required: true, message: '保证金形式不能为空', trigger: 'change' }],
    bidBondStatusId: [{ required: true, message: '保证金状态不能为空', trigger: 'change' }]
  }
});

const { form, queryParams, rules } = toRefs(data);

const isViewMode = computed(() => dialog.mode === 'view');

const summaryCards = computed(() => [
  {
    label: '项目总数',
    value: summary.totalCount,
    desc: '当前筛选范围内项目',
    iconText: '项',
    iconClass: 'blue'
  },
  {
    label: '活跃项目',
    value: summary.activeCount,
    desc: '未中标收尾的项目数',
    iconText: '活',
    iconClass: 'green'
  },
  {
    label: '进行中',
    value: summary.progressingCount,
    desc: '状态为未知的项目数',
    iconText: '进',
    iconClass: 'pink'
  },
  {
    label: '已中标',
    value: summary.wonCount,
    desc: '状态为已中标的项目数',
    iconText: '中',
    iconClass: 'dark'
  },
  {
    label: '中标金额(万)',
    value: formatWan(summary.wonAmountTotal),
    desc: '按报价情况中的数字汇总',
    iconText: '金',
    iconClass: 'purple'
  }
]);

const buildQueryParams = () => {
  return proxy?.addDateRange(
    {
      ...queryParams.value,
      params: {}
    },
    bidOpenTimeRange.value,
    'BidOpenTime'
  );
};

const getList = async () => {
  loading.value = true;
  try {
    const res = await listBid(buildQueryParams());
    bidList.value = res.rows;
    total.value = res.total;
  } finally {
    loading.value = false;
  }
};

const getSummary = async () => {
  const res = await getBidSummary(buildQueryParams());
  Object.assign(summary, res.data || {});
};

const loadPageData = async () => {
  await Promise.all([getList(), getSummary()]);
};

const reset = () => {
  form.value = { ...initFormData };
  attachmentList.value = [];
  bidFormRef.value?.resetFields();
};

const cancel = () => {
  dialog.visible = false;
  reset();
};

const handleQuery = () => {
  queryParams.value.pageNum = 1;
  loadPageData();
};

const resetQuery = () => {
  bidOpenTimeRange.value = [];
  queryFormRef.value?.resetFields();
  queryParams.value.params = {};
  handleQuery();
};

const setupForm = (record) => {
  form.value = {
    ...initFormData,
    ...record,
    bidBondAmount: record.bidBondAmount ?? 0,
    projectManagerName: record.projectManagerName || '',
    projectManagerPhone: record.projectManagerPhone || '',
    attachmentOssIds: record.attachmentOssIds || ''
  };
};

const openDialog = async (row, mode) => {
  reset();
  dialog.mode = mode;
  if (row?.id) {
    const res = await getBid(row.id);
    setupForm(res.data || {});
    await loadProjectManagerPhone();
    await loadAttachments();
  }
  dialog.title = mode === 'view' ? '投标信息详情' : '新建/编辑投标信息';
  dialog.visible = true;
};

const handleAdd = () => {
  openDialog(undefined, 'add');
};

const handleView = (row) => {
  openDialog(row, 'view');
};

const handleUpdate = (row) => {
  openDialog(row, 'edit');
};

const openUserSelect = () => {
  userSelectRef.value?.open();
};

const handleManagerFieldClick = () => {
  if (isViewMode.value) {
    return;
  }
  openUserSelect();
};

const handleProjectManagerSelect = (users) => {
  const user = Array.isArray(users) ? users[0] : users;
  form.value.projectManagerId = user?.userId;
  form.value.projectManagerName = user?.nickName || user?.userName || '';
  form.value.projectManagerPhone = user?.phonenumber || '';
};

const loadProjectManagerPhone = async () => {
  if (!form.value.projectManagerId) {
    form.value.projectManagerPhone = '';
    return;
  }
  try {
    const res = await getUser(form.value.projectManagerId);
    form.value.projectManagerPhone = res.data?.user?.phonenumber || '';
  } catch {
    form.value.projectManagerPhone = '';
  }
};

const switchToEdit = () => {
  dialog.mode = 'edit';
  dialog.title = '新建/编辑投标信息';
};

const loadAttachments = async () => {
  if (!form.value.attachmentOssIds) {
    attachmentList.value = [];
    return;
  }
  try {
    const res = await listByIds(form.value.attachmentOssIds);
    attachmentList.value = res.data || [];
  } catch {
    attachmentList.value = [];
  }
};

const buildSubmitData = () => {
  const submitData = { ...form.value };
  delete submitData.projectManagerName;
  return submitData;
};

const submitForm = () => {
  bidFormRef.value?.validate(async (valid) => {
    if (!valid) {
      return;
    }
    buttonLoading.value = true;
    try {
      const submitData = buildSubmitData();
      if (submitData.id) {
        await updateBid(submitData);
      } else {
        await addBid(submitData);
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await loadPageData();
    } finally {
      buttonLoading.value = false;
    }
  });
};

const handleDelete = async (row) => {
  await proxy?.$modal.confirm(`是否确认删除投标项目"${row.projectName}"？`);
  await delBid(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await loadPageData();
};

const formatMoney = (value) => {
  const amount = Number(value || 0);
  return `${amount.toFixed(2)}元`;
};

const formatQuoteInfo = (value) => {
  if (value === null || value === undefined || value === '') {
    return '--';
  }
  const amount = Number(value);
  return Number.isNaN(amount) ? value : `${amount.toFixed(2)}元`;
};

const formatWan = (value) => {
  const amount = Number(value || 0);
  return (amount / 10000).toFixed(2);
};

const formatDateTime = (value) => {
  return value ? proxy?.parseTime(value, '{y}-{m}-{d} {h}:{i}') : '-';
};

const displayValue = (value) => {
  return value === null || value === undefined || value === '' ? '-' : value;
};

const getDictLabel = (optionsRef, value) => {
  if (value === null || value === undefined || value === '') {
    return '-';
  }
  const match = (optionsRef?.value || []).find((item) => Number(item.value) === Number(value));
  return match?.label || '-';
};

const handlePreviewAttachment = (file) => {
  if (!file?.url) {
    proxy?.$modal.msgWarning('附件地址不存在');
    return;
  }
  window.open(file.url, '_blank');
};

const handleDownloadAttachment = (file) => {
  if (!file?.ossId) {
    proxy?.$modal.msgWarning('附件不存在');
    return;
  }
  proxy?.$download.oss(file.ossId);
};

const getAttachmentBadgeText = (file) => {
  const suffix = (file?.fileSuffix || '').replace('.', '').toUpperCase();
  return suffix ? suffix.slice(0, 3) : 'FILE';
};

const formatAttachmentSize = (ext1) => {
  if (!ext1) {
    return '--';
  }
  try {
    const parsed = JSON.parse(ext1);
    const size = Number(parsed?.fileSize);
    if (!size) {
      return '--';
    }
    if (size < 1024) {
      return `${size} B`;
    }
    if (size < 1024 * 1024) {
      return `${(size / 1024).toFixed(2)} KB`;
    }
    if (size < 1024 * 1024 * 1024) {
      return `${(size / 1024 / 1024).toFixed(2)} MB`;
    }
    return `${(size / 1024 / 1024 / 1024).toFixed(2)} GB`;
  } catch {
    return '--';
  }
};

onMounted(() => {
  loadPageData();
});
</script>

<style scoped>
.summary-grid {
  display: grid;
  grid-template-columns: repeat(5, minmax(0, 1fr));
  gap: 16px;
  margin-bottom: 16px;
}

.summary-card {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 18px 20px;
  border: 1px solid var(--el-border-color-lighter);
  border-radius: 12px;
  background: #fff;
}

.summary-card__icon {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 44px;
  height: 44px;
  border-radius: 12px;
  color: #fff;
  font-size: 16px;
  font-weight: 600;
}

.summary-card__icon.blue {
  background: linear-gradient(135deg, #5b8ff9, #7aa8ff);
}

.summary-card__icon.green {
  background: linear-gradient(135deg, #31c48d, #5cd7aa);
}

.summary-card__icon.pink {
  background: linear-gradient(135deg, #f472b6, #fb8bc5);
}

.summary-card__icon.dark {
  background: linear-gradient(135deg, #334155, #475569);
}

.summary-card__icon.purple {
  background: linear-gradient(135deg, #8b5cf6, #a855f7);
}

.summary-card__value {
  font-size: 28px;
  font-weight: 700;
  line-height: 1;
  color: var(--el-text-color-primary);
}

.summary-card__label {
  margin-top: 6px;
  font-size: 14px;
  font-weight: 600;
  color: var(--el-text-color-regular);
}

.summary-card__desc {
  margin-top: 4px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.form-section {
  margin-bottom: 22px;
}

.form-section__title {
  margin-bottom: 18px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--el-border-color-light);
  font-size: 18px;
  font-weight: 600;
  color: var(--el-color-primary);
}

.form-section :deep(.el-form-item) {
  margin-bottom: 18px;
}

.form-section :deep(.el-input.is-readonly .el-input__wrapper) {
  cursor: pointer;
}

.detail-layout {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.detail-card {
  border: 1px solid var(--el-border-color);
  border-radius: 4px;
  overflow: hidden;
  background: #fff;
}

.detail-card__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  min-height: 60px;
  padding: 0 18px;
  border-bottom: 1px solid var(--el-border-color);
}

.detail-card__title {
  font-size: 16px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.detail-card__body {
  padding: 22px 18px 18px;
}

.detail-grid {
  display: grid;
  gap: 18px 36px;
}

.detail-grid--one {
  grid-template-columns: 1fr;
}

.detail-grid--two {
  grid-template-columns: repeat(2, minmax(0, 1fr));
}

.detail-grid--three {
  grid-template-columns: repeat(3, minmax(0, 1fr));
}

.detail-item {
  display: flex;
  align-items: center;
  min-height: 22px;
  line-height: 22px;
}

.detail-item--tag :deep(.el-tag) {
  height: 26px;
  line-height: 24px;
  padding: 0 10px;
}

.detail-item__label {
  flex-shrink: 0;
  min-width: 100px;
  color: var(--el-text-color-regular);
}

.detail-item__value {
  color: var(--el-text-color-primary);
  word-break: break-all;
}

.detail-item__value--primary {
  color: var(--el-color-primary);
  font-size: 28px;
  font-weight: 700;
  line-height: 1;
}

.detail-description {
  margin-top: 18px;
}

.detail-description__content {
  margin-top: 12px;
  min-height: 48px;
  padding: 14px 16px;
  border-left: 4px solid #4c9dff;
  border-radius: 4px;
  background: var(--el-fill-color-light);
  color: var(--el-text-color-regular);
  white-space: pre-wrap;
  word-break: break-word;
}

.attachment-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.attachment-item {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 12px 14px;
  border: 1px solid var(--el-border-color-light);
  border-radius: 8px;
  background: var(--el-fill-color-extra-light);
}

.attachment-item__icon {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 44px;
  height: 44px;
  border-radius: 10px;
  background: #4c9dff;
  color: #fff;
  font-size: 12px;
  font-weight: 700;
}

.attachment-item__content {
  flex: 1;
  min-width: 0;
}

.attachment-item__name {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  font-size: 16px;
  color: var(--el-text-color-primary);
}

.attachment-item__meta {
  margin-top: 6px;
  font-size: 13px;
  color: var(--el-text-color-secondary);
}

.attachment-item__actions {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-shrink: 0;
}

:deep(.w-full) {
  width: 100%;
}

:deep(.el-dialog__body) {
  max-height: 72vh;
  overflow-y: auto;
  padding-top: 18px;
}

@media (max-width: 1400px) {
  .summary-grid {
    grid-template-columns: repeat(3, minmax(0, 1fr));
  }
}

@media (max-width: 992px) {
  .summary-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 768px) {
  .summary-grid {
    grid-template-columns: 1fr;
  }

  .detail-grid--two,
  .detail-grid--three {
    grid-template-columns: 1fr;
  }

  .attachment-item {
    flex-direction: column;
    align-items: flex-start;
  }

  .attachment-item__actions {
    gap: 8px;
  }
}
</style>
