<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
      :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="招标标题" prop="projectName">
              <el-input v-model="queryParams.projectName" placeholder="请输入招标标题" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="招标方式" prop="tenderMethodId">
              <el-select v-model="queryParams.tenderMethodId" placeholder="请选择招标方式" clearable>
                <el-option v-for="option in co_tender_method" :key="option.value" :label="option.label"
                  :value="Number(option.value)" />
              </el-select>
            </el-form-item>
            <el-form-item label="招标状态" prop="bidStatus">
              <el-select v-model="queryParams.bidStatus" placeholder="请选择招标状态" clearable>
                <el-option v-for="option in bidStatusOptions" :key="option.value" :label="option.label"
                  :value="option.value" />
              </el-select>
            </el-form-item>
            <el-form-item label="招标时间段" label-width="82px">
              <el-date-picker v-model="bidTimeRange" type="daterange" value-format="YYYY-MM-DD HH:mm:ss"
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
            <div class="text-base font-semibold text-slate-800">招标管理</div>
            <div class="mt-1 text-xs text-slate-500">发起并管理公司的公开/邀请招标，收集供应商投标信息并自动计算报价情况</div>
          </div>
          <div class="flex items-center gap-2">
            <el-button icon="Refresh" @click="getList">刷新</el-button>
            <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['co:tender:add']">新增招标</el-button>
            <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
          </div>
        </div>
      </template>

      <el-table v-loading="loading" border :data="tenderList">
        <el-table-column label="序号" align="center" width="70">
          <template #default="scope">
            {{ (queryParams.pageNum - 1) * queryParams.pageSize + scope.$index + 1 }}
          </template>
        </el-table-column>
        <el-table-column label="招标标题" align="center" prop="projectName" min-width="220" show-overflow-tooltip />
        <el-table-column label="方式" align="center" min-width="120">
          <template #default="scope">
            <dict-tag :options="co_tender_method" :value="scope.row.tenderMethodId" :show-value="false" />
          </template>
        </el-table-column>
        <el-table-column label="开标时间" align="center" prop="bidOpenTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.bidOpenTime, '{y}-{m}-{d} {h}:{i}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="供应商数" align="center" prop="supplierCount" width="100" />
        <el-table-column label="中标供应商" align="center" prop="winningSupplierName" min-width="180"
          show-overflow-tooltip />
        <el-table-column label="招标状态" align="center" width="120">
          <template #default="scope">
            <el-tag :type="getBidStatusTagType(scope.row.bidStatus)">
              {{ getBidStatusLabel(scope.row.bidStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" fixed="right" width="180">
          <template #default="scope">
            <el-button link type="primary" class="table-action-button" @click="handleView(scope.row)">详情</el-button>
            <el-button link type="primary" class="table-action-button" @click="handleUpdate(scope.row)"
              v-hasPermi="['co:tender:edit']">编辑</el-button>
            <el-button link type="danger" class="table-action-button" @click="handleDelete(scope.row)"
              v-hasPermi="['co:tender:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <el-dialog :title="dialog.title" v-model="dialog.visible" width="1020px" append-to-body destroy-on-close>
      <template v-if="isViewMode">
        <div class="detail-layout">
          <div class="detail-card">
            <div class="detail-card__header">
              <span class="detail-card__title">基本信息</span>
              <div class="detail-card__actions">
                <el-tag :type="getBidStatusTagType(form.bidStatus)">
                  {{ getBidStatusLabel(form.bidStatus) }}
                </el-tag>
                <el-button type="primary" @click="switchToEdit" v-hasPermi="['co:tender:edit']">编辑</el-button>
              </div>
            </div>
            <div class="detail-card__body detail-card__body--compact">
              <table class="detail-table">
                <tbody>
                  <tr>
                    <th>项目名称</th>
                    <td colspan="5">{{ displayValue(form.projectName) }}</td>
                  </tr>
                  <tr>
                    <th>招标方式</th>
                    <td>{{ getDictLabel(co_tender_method, form.tenderMethodId) }}</td>
                    <th>招标时间</th>
                    <td>{{ formatDateTime(form.bidOpenTime) }}</td>
                    <th>投标时间</th>
                    <td>{{ formatBidPeriod(form.bidStartTime, form.bidEndTime) }}</td>
                  </tr>
                  <tr>
                    <th>供应商数量</th>
                    <td>{{ formatCount(form.supplierCount ?? form.supplierList?.length, '家') }}</td>
                    <th>附件数量</th>
                    <td>{{ formatCount(form.attachmentCount, '个') }}</td>
                    <th>创建时间</th>
                    <td>{{ formatDateTime(form.createTime) }}</td>
                  </tr>
                </tbody>
              </table>
              <div class="detail-requirement">
                <div class="detail-requirement__title">招标要求</div>
                <div class="detail-requirement__content">{{ displayValue(form.tenderRequirement) }}</div>
              </div>
            </div>
          </div>

          <div class="detail-card">
            <div class="detail-card__header">
              <span class="detail-card__title">供应商投标</span>
            </div>
            <div class="detail-card__body">
              <el-table :data="form.supplierList || []" border class="detail-supplier-table">
                <el-table-column label="供应商名称" align="center" prop="supplierName" min-width="140" show-overflow-tooltip />
                <el-table-column label="联系人" align="center" prop="contactPerson" min-width="100" show-overflow-tooltip />
                <el-table-column label="联系电话" align="center" prop="contactPhone" min-width="130" show-overflow-tooltip />
                <el-table-column label="公司地址" align="center" prop="companyAddress" min-width="180" show-overflow-tooltip />
                <el-table-column label="资质文件" align="center" min-width="130">
                  <template #default="scope">
                    <div v-if="scope.row.qualificationFiles?.length" class="detail-file-list">
                      <div v-for="(fileName, index) in scope.row.qualificationFiles" :key="`qualification_${scope.row.id || scope.$index}_${index}`">
                        {{ fileName }}
                      </div>
                    </div>
                    <span v-else class="detail-empty-text">暂无文件</span>
                  </template>
                </el-table-column>
                <el-table-column label="投标文件" align="center" min-width="130">
                  <template #default="scope">
                    <div v-if="scope.row.bidFiles?.length" class="detail-file-list">
                      <div v-for="(fileName, index) in scope.row.bidFiles" :key="`bid_${scope.row.id || scope.$index}_${index}`">
                        {{ fileName }}
                      </div>
                    </div>
                    <span v-else class="detail-empty-text">暂无文件</span>
                  </template>
                </el-table-column>
                <el-table-column label="投标价格" align="center" prop="quoteInfo" min-width="120" show-overflow-tooltip>
                  <template #default="scope">
                    {{ displayValue(scope.row.quoteInfo) }}
                  </template>
                </el-table-column>
                <el-table-column label="状态" align="center" width="100">
                  <template #default="scope">
                    <el-tag :type="scope.row.winningSupplier ? 'success' : 'info'">
                      {{ scope.row.winningSupplier ? '已中标' : '未中标' }}
                    </el-tag>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
      </template>

      <el-form v-else ref="tenderFormRef" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="form.projectName" placeholder="请输入项目名称" maxlength="100" show-word-limit />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="招标方式" prop="tenderMethodId">
              <el-select v-model="form.tenderMethodId" placeholder="请选择招标方式" class="w-full">
                <el-option v-for="option in co_tender_method" :key="option.value" :label="option.label"
                  :value="Number(option.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="附件数量" prop="attachmentCount">
              <el-input-number v-model="form.attachmentCount" :min="0" :precision="0" controls-position="right"
                class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开标时间" prop="bidOpenTime">
              <el-date-picker v-model="form.bidOpenTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择开标时间" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="投标时间" required>
              <el-date-picker v-model="bidPeriodRange" type="daterange" value-format="YYYY-MM-DD HH:mm:ss"
                range-separator="至" start-placeholder="投标开始日期" end-placeholder="投标结束日期" class="w-full" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="招标要求" prop="tenderRequirement">
              <el-input v-model="form.tenderRequirement" type="textarea" :rows="4" placeholder="请输入招标要求和说明"
                maxlength="500" show-word-limit />
            </el-form-item>
          </el-col>
        </el-row>

        <div class="tender-section">
          <div class="tender-section__title">供应商招标信息</div>
          <div class="mb-3 flex items-center justify-between">
            <span class="text-sm text-slate-600">招标供应商</span>
            <el-button v-if="!isViewMode" type="primary" link @click="handleAddSupplier">添加供应商</el-button>
          </div>
          <el-empty v-if="!form.supplierList.length" description="暂无供应商，请先添加供应商信息" :image-size="80" />
          <div v-for="(supplier, index) in form.supplierList" :key="supplier.localKey" class="supplier-card">
            <div class="supplier-card__header">
              <span>供应商 {{ index + 1 }}</span>
              <el-button v-if="!isViewMode" type="danger" link @click="handleRemoveSupplier(index)">删除</el-button>
            </div>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item :label="'供应商名称'" :prop="`supplierList.${index}.supplierName`" class="is-required">
                  <el-input v-model="supplier.supplierName" placeholder="请输入供应商名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联系人">
                  <el-input v-model="supplier.contactPerson" placeholder="请输入联系人" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联系电话">
                  <el-input v-model="supplier.contactPhone" placeholder="请输入联系电话" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="报价情况">
                  <el-input v-model="supplier.quoteInfo" placeholder="请输入报价情况" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="公司地址">
                  <el-input v-model="supplier.companyAddress" placeholder="请输入公司地址" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="资质文件">
                  <el-upload :auto-upload="false" :show-file-list="false" :limit="5" :disabled="isViewMode"
                    accept=".pdf,.doc,.docx,.jpg,.jpeg,.png" :on-exceed="handleSupplierFileExceed"
                    :on-change="(_, files) => handleSupplierFilesChange(index, 'qualificationFiles', files)">
                    <el-button type="primary" :disabled="isViewMode">选择资质文件</el-button>
                  </el-upload>
                  <div class="supplier-card__hint">支持PDF、DOC、JPG等格式，最多5个文件</div>
                  <div v-if="supplier.qualificationFiles?.length" class="supplier-card__files">
                    <el-tag v-for="(fileName, fileIndex) in supplier.qualificationFiles"
                      :key="`${supplier.localKey}_q_${fileIndex}`" :closable="!isViewMode" class="mr-2 mb-2"
                      @close="removeSupplierFile(index, 'qualificationFiles', fileIndex)">
                      {{ fileName }}
                    </el-tag>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="投标文件">
                  <el-upload :auto-upload="false" :show-file-list="false" :limit="5" :disabled="isViewMode"
                    accept=".pdf,.doc,.docx,.jpg,.jpeg,.png" :on-exceed="handleSupplierFileExceed"
                    :on-change="(_, files) => handleSupplierFilesChange(index, 'bidFiles', files)">
                    <el-button type="primary" :disabled="isViewMode">选择投标文件</el-button>
                  </el-upload>
                  <div class="supplier-card__hint">支持PDF、DOC、JPG等格式，最多5个文件</div>
                  <div v-if="supplier.bidFiles?.length" class="supplier-card__files">
                    <el-tag v-for="(fileName, fileIndex) in supplier.bidFiles"
                      :key="`${supplier.localKey}_b_${fileIndex}`" :closable="!isViewMode" class="mr-2 mb-2"
                      @close="removeSupplierFile(index, 'bidFiles', fileIndex)">
                      {{ fileName }}
                    </el-tag>
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
          </div>
        </div>

        <div class="tender-section">
          <div class="tender-section__title">中标信息</div>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="中标供应商">
                <el-select v-model="form.winningSupplierKey" placeholder="请选择中标供应商" clearable class="w-full">
                  <el-option v-for="supplier in supplierOptions" :key="supplier.value" :label="supplier.label"
                    :value="supplier.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="中标价格(元)" prop="winningPrice">
                <el-input-number v-model="form.winningPrice" :min="0" :precision="2" controls-position="right"
                  class="w-full" />
              </el-form-item>
            </el-col>
          </el-row>
        </div>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button v-if="!isViewMode" :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">{{ isViewMode ? '关 闭' : '取 消' }}</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Tender">
import { listTender, getTender, delTender, addTender, updateTender } from '@/api/app/co/tender';

const { proxy } = getCurrentInstance();
const { co_tender_method } = toRefs(proxy?.useDict('co_tender_method'));

const bidStatusOptions = [
  { label: '已发布', value: 'published' },
  { label: '已结束', value: 'ended' }
];

const supplierKeySeed = ref(0);
const bidTimeRange = ref([]);
const bidPeriodRange = ref([]);
const tenderList = ref([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const total = ref(0);

const queryFormRef = ref();
const tenderFormRef = ref();

const dialog = reactive({
  visible: false,
  title: '',
  mode: 'add'
});

const createSupplier = (supplier = {}) => ({
  id: supplier.id,
  tenderId: supplier.tenderId,
  supplierName: supplier.supplierName || '',
  contactPerson: supplier.contactPerson || '',
  contactPhone: supplier.contactPhone || '',
  companyAddress: supplier.companyAddress || '',
  quoteInfo: supplier.quoteInfo || '',
  qualificationFiles: Array.isArray(supplier.qualificationFiles) ? [...supplier.qualificationFiles] : [],
  bidFiles: Array.isArray(supplier.bidFiles) ? [...supplier.bidFiles] : [],
  winningSupplier: !!supplier.winningSupplier,
  localKey: supplier.localKey || `supplier_${Date.now()}_${supplierKeySeed.value++}`
});

const initFormData = {
  id: undefined,
  projectName: '',
  tenderMethodId: undefined,
  attachmentCount: 0,
  bidOpenTime: undefined,
  bidStartTime: undefined,
  bidEndTime: undefined,
  tenderRequirement: '',
  winningSupplierId: undefined,
  winningSupplierKey: '',
  winningPrice: 0,
  supplierList: []
};

const data = reactive({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    projectName: undefined,
    tenderMethodId: undefined,
    bidStatus: undefined,
    params: {}
  },
  rules: {
    projectName: [
      { required: true, message: '招标标题不能为空', trigger: 'blur' }
    ],
    tenderMethodId: [
      { required: true, message: '招标方式不能为空', trigger: 'change' }
    ],
    bidOpenTime: [
      { required: true, message: '开标时间不能为空', trigger: 'change' }
    ]
  }
});

const { queryParams, form, rules } = toRefs(data);
const isViewMode = computed(() => dialog.mode === 'view');

const supplierOptions = computed(() => {
  return (form.value.supplierList || []).map((supplier, index) => ({
    label: supplier.supplierName || `供应商 ${index + 1}`,
    value: supplier.localKey
  }));
});

const getBidStatusLabel = (value) => {
  return bidStatusOptions.find((item) => item.value === value)?.label || '已发布';
};

const getBidStatusTagType = (value) => {
  const typeMap = {
    published: 'success',
    ended: 'info'
  };
  return typeMap[value] || 'success';
};

const padNumber = (value) => String(value).padStart(2, '0');

const formatDateTime = (value) => {
  if (!value) {
    return '-';
  }
  const date = value instanceof Date ? value : new Date(String(value).replace(/-/g, '/'));
  if (Number.isNaN(date.getTime())) {
    return String(value);
  }
  return `${date.getFullYear()}-${padNumber(date.getMonth() + 1)}-${padNumber(date.getDate())} ${padNumber(date.getHours())}:${padNumber(date.getMinutes())}:${padNumber(date.getSeconds())}`;
};

const formatDate = (value) => {
  if (!value) {
    return '-';
  }
  const date = value instanceof Date ? value : new Date(String(value).replace(/-/g, '/'));
  if (Number.isNaN(date.getTime())) {
    return String(value).slice(0, 10);
  }
  return `${date.getFullYear()}-${padNumber(date.getMonth() + 1)}-${padNumber(date.getDate())}`;
};

const formatBidPeriod = (startTime, endTime) => {
  if (!startTime && !endTime) {
    return '-';
  }
  if (startTime && endTime) {
    return `${formatDate(startTime)} 至 ${formatDate(endTime)}`;
  }
  return formatDate(startTime || endTime);
};

const displayValue = (value) => {
  if (value === 0 || value === '0') {
    return String(value);
  }
  if (value === null || value === undefined) {
    return '-';
  }
  const text = String(value).trim();
  return text ? text : '-';
};

const formatCount = (value, unit) => {
  if (value === 0 || value === '0') {
    return `0${unit}`;
  }
  if (value === null || value === undefined || value === '') {
    return '-';
  }
  return `${value}${unit}`;
};

const getDictLabel = (optionsRef, value) => {
  if (value === null || value === undefined || value === '') {
    return '-';
  }
  const options = unref(optionsRef) || [];
  return options.find((item) => Number(item.value) === Number(value))?.label || displayValue(value);
};

const buildQueryParams = () => {
  return proxy?.addDateRange(
    {
      ...queryParams.value,
      params: {}
    },
    bidTimeRange.value,
    'BidTime'
  );
};

const getList = async () => {
  loading.value = true;
  try {
    const res = await listTender(buildQueryParams());
    tenderList.value = res.rows;
    total.value = res.total;
  } finally {
    loading.value = false;
  }
};

const reset = () => {
  form.value = {
    ...initFormData,
    supplierList: []
  };
  bidPeriodRange.value = [];
  tenderFormRef.value?.resetFields();
};

const cancel = () => {
  reset();
  dialog.visible = false;
};

const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

const resetQuery = () => {
  bidTimeRange.value = [];
  queryFormRef.value?.resetFields();
  queryParams.value.params = {};
  handleQuery();
};

const handleAddSupplier = () => {
  form.value.supplierList.push(createSupplier());
};

const handleRemoveSupplier = (index) => {
  const removedSupplier = form.value.supplierList[index];
  form.value.supplierList.splice(index, 1);
  if (removedSupplier?.localKey === form.value.winningSupplierKey) {
    form.value.winningSupplierKey = '';
  }
};

const handleSupplierFileExceed = () => {
  proxy?.$modal.msgWarning('最多只能选择 5 个文件');
};

const handleSupplierFilesChange = (supplierIndex, field, fileList) => {
  const fileNames = fileList.slice(0, 5).map((file) => file.name);
  form.value.supplierList[supplierIndex][field] = fileNames;
};

const removeSupplierFile = (supplierIndex, field, fileIndex) => {
  form.value.supplierList[supplierIndex][field].splice(fileIndex, 1);
};

const setupForm = (record = {}) => {
  const supplierList = Array.isArray(record.supplierList) && record.supplierList.length
    ? record.supplierList.map((supplier) => createSupplier(supplier))
    : [];
  const winner = supplierList.find((supplier) => supplier.winningSupplier || supplier.id === record.winningSupplierId);
  form.value = {
    ...initFormData,
    ...record,
    attachmentCount: record.attachmentCount ?? 0,
    winningPrice: record.winningPrice ?? 0,
    supplierList,
    winningSupplierKey: winner?.localKey || ''
  };
  bidPeriodRange.value = record.bidStartTime && record.bidEndTime ? [record.bidStartTime, record.bidEndTime] : [];
};

const handleAdd = () => {
  reset();
  dialog.mode = 'add';
  dialog.visible = true;
  dialog.title = '新增招标';
};

const handleView = async (row) => {
  reset();
  const res = await getTender(row.id);
  setupForm(res.data || {});
  dialog.mode = 'view';
  dialog.visible = true;
  dialog.title = '招标详情';
};

const switchToEdit = () => {
  dialog.mode = 'edit';
  dialog.title = '编辑招标';
};

const handleUpdate = async (row) => {
  reset();
  const res = await getTender(row.id);
  setupForm(res.data || {});
  dialog.mode = 'edit';
  dialog.visible = true;
  dialog.title = '编辑招标';
};

const validateSupplierList = () => {
  if (!form.value.supplierList.length) {
    proxy?.$modal.msgError('请至少添加一个供应商');
    return false;
  }
  const invalidSupplier = form.value.supplierList.find((supplier) => !supplier.supplierName);
  if (invalidSupplier) {
    proxy?.$modal.msgError('供应商名称不能为空');
    return false;
  }
  if (!bidPeriodRange.value.length || !bidPeriodRange.value[0] || !bidPeriodRange.value[1]) {
    proxy?.$modal.msgError('请选择完整的投标时间');
    return false;
  }
  return true;
};

const buildSubmitData = () => {
  const supplierList = form.value.supplierList.map((supplier) => ({
    id: supplier.id,
    tenderId: supplier.tenderId,
    supplierName: supplier.supplierName,
    contactPerson: supplier.contactPerson,
    contactPhone: supplier.contactPhone,
    companyAddress: supplier.companyAddress,
    quoteInfo: supplier.quoteInfo,
    qualificationFiles: supplier.qualificationFiles || [],
    bidFiles: supplier.bidFiles || [],
    winningSupplier: supplier.localKey === form.value.winningSupplierKey
  }));
  const submitData = {
    ...form.value,
    bidStartTime: bidPeriodRange.value[0],
    bidEndTime: bidPeriodRange.value[1],
    winningSupplierId: undefined,
    supplierList
  };
  delete submitData.winningSupplierKey;
  return submitData;
};

const submitForm = () => {
  tenderFormRef.value?.validate(async (valid) => {
    if (!valid || !validateSupplierList()) {
      return;
    }
    buttonLoading.value = true;
    try {
      const submitData = buildSubmitData();
      if (submitData.id) {
        await updateTender(submitData);
      } else {
        await addTender(submitData);
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    } finally {
      buttonLoading.value = false;
    }
  });
};

const handleDelete = async (row) => {
  await proxy?.$modal.confirm(`是否确认删除招标"${row.projectName}"？`);
  await delTender(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

onMounted(() => {
  getList();
});
</script>

<style scoped>
.tender-section {
  margin-top: 8px;
  padding-top: 18px;
  border-top: 1px solid var(--el-border-color-light);
}

.tender-section__title {
  margin-bottom: 16px;
  font-size: 16px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.supplier-card {
  margin-bottom: 16px;
  padding: 20px 20px 4px;
  border: 1px solid var(--el-border-color-light);
  border-radius: 8px;
  background: var(--el-bg-color);
}

.supplier-card__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
  font-weight: 600;
}

.supplier-card__hint {
  margin-top: 8px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.supplier-card__files {
  margin-top: 10px;
}

.table-action-button + .table-action-button {
  margin-left: 12px;
}

.detail-layout {
  display: flex;
  flex-direction: column;
  gap: 16px;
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
  min-height: 54px;
  padding: 0 16px;
  border-bottom: 1px solid var(--el-border-color);
}

.detail-card__title {
  font-size: 15px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.detail-card__actions {
  display: flex;
  align-items: center;
  gap: 12px;
}

.detail-card__body {
  padding: 16px;
}

.detail-card__body--compact {
  padding: 0;
}

.detail-table {
  width: 100%;
  border-collapse: collapse;
  table-layout: fixed;
}

.detail-table th,
.detail-table td {
  padding: 14px 12px;
  border: 1px solid var(--el-border-color-lighter);
  font-size: 14px;
  color: var(--el-text-color-primary);
  word-break: break-word;
}

.detail-table th {
  width: 116px;
  background: var(--el-fill-color-lighter);
  font-weight: 600;
  color: var(--el-text-color-regular);
  text-align: left;
}

.detail-file-list {
  line-height: 1.8;
  word-break: break-all;
}

.detail-requirement {
  padding: 16px;
}

.detail-requirement__title {
  margin-bottom: 12px;
  font-size: 14px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.detail-requirement__content {
  min-height: 84px;
  padding: 14px 16px;
  border: 1px solid var(--el-border-color-lighter);
  background: var(--el-fill-color-lighter);
  color: var(--el-text-color-regular);
  white-space: pre-wrap;
  word-break: break-word;
}

.detail-empty-text {
  color: var(--el-text-color-disabled);
}

:deep(.el-dialog__body) {
  max-height: 72vh;
  overflow-y: auto;
  padding-top: 18px;
}

:deep(.el-input-number.w-full),
:deep(.el-date-editor.w-full),
:deep(.el-select.w-full) {
  width: 100%;
}

:deep(.supplier-card .el-form-item) {
  margin-bottom: 18px;
}

@media (max-width: 768px) {
  .detail-card__header {
    align-items: flex-start;
    flex-direction: column;
    gap: 12px;
    padding: 14px 16px;
  }

  .detail-card__actions {
    width: 100%;
    justify-content: flex-start;
  }

  .detail-table {
    table-layout: auto;
  }
}
</style>
