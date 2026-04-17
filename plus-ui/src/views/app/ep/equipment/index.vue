<template>
  <div class="p-2 asset-page">
    <div class="asset-layout">
      <div class="asset-sidebar">
        <el-card shadow="never" class="asset-sidebar__card">
          <div class="asset-sidebar__title">资产类别</div>
          <el-input v-model="categoryKeyword" placeholder="请输入关键字" clearable class="mb-3" />
          <div class="asset-sidebar__list">
            <div
              v-for="item in filteredCategoryOptions"
              :key="item.value"
              class="asset-sidebar__item"
              :class="{ 'is-active': selectedCategory === item.value }"
              @click="handleCategoryChange(item.value)"
            >
              <span>{{ item.label }}</span>
              <el-badge :value="getCategoryCount(item.value)" />
            </div>
          </div>
        </el-card>
      </div>

      <div class="asset-main">
        <el-card shadow="never">
          <template #header>
            <div class="asset-page__header">
              <div>
                <div class="asset-page__title">资产管理</div>
                <div class="asset-page__subtitle">管理公司固定资产、设备等</div>
              </div>
              <div class="asset-page__actions">
                <el-button icon="Refresh" @click="loadPageData">刷新</el-button>
                <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['ep:equipment:add']">资产入库</el-button>
              </div>
            </div>
          </template>

          <div class="asset-summary">
            <div class="asset-summary__card blue">
              <div class="asset-summary__icon">A</div>
              <div>
                <div class="asset-summary__value">{{ summary.total }}</div>
                <div class="asset-summary__label">总资产数</div>
              </div>
            </div>
            <div class="asset-summary__card green">
              <div class="asset-summary__icon">U</div>
              <div>
                <div class="asset-summary__value">{{ summary.inUse }}</div>
                <div class="asset-summary__label">在用资产</div>
              </div>
            </div>
            <div class="asset-summary__card orange">
              <div class="asset-summary__icon">B</div>
              <div>
                <div class="asset-summary__value">{{ summary.borrowing }}</div>
                <div class="asset-summary__label">借用中</div>
              </div>
            </div>
            <div class="asset-summary__card red">
              <div class="asset-summary__icon">Y</div>
              <div>
                <div class="asset-summary__value">{{ formatTotalValue(summary.totalValue) }}</div>
                <div class="asset-summary__label">总价值</div>
              </div>
            </div>
          </div>

          <div class="asset-toolbar">
            <el-form :inline="true" :model="queryParams">
              <el-form-item label="资产名称">
                <el-input v-model="queryParams.assetName" placeholder="请输入资产名称" clearable @keyup.enter="handleQuery" />
              </el-form-item>
              <el-form-item label="资产状态">
                <el-select v-model="queryParams.assetStatus" placeholder="请选择使用状态" clearable class="!w-[180px]">
                  <el-option v-for="item in ep_asset_status" :key="item.value" :label="item.label" :value="Number(item.value)" />
                </el-select>
              </el-form-item>
            </el-form>
          </div>

          <el-table v-loading="loading" border :data="equipmentList">
            <el-table-column label="资产编号" prop="assetCode" min-width="170" show-overflow-tooltip />
            <el-table-column label="资产名称" prop="assetName" min-width="120" show-overflow-tooltip />
            <el-table-column label="资产类别" align="center" width="110">
              <template #default="{ row }">
                <dict-tag :options="ep_asset_category" :value="row.assetCategoryId" :show-value="false" />
              </template>
            </el-table-column>
            <el-table-column label="规格型号" prop="specModel" min-width="120" show-overflow-tooltip />
            <el-table-column label="购买日期" align="center" width="120">
              <template #default="{ row }">
                <span>{{ formatDate(row.purchaseDate) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="原值（万元）" align="center" width="110" prop="originalValue" />
            <el-table-column label="现值（万元）" align="center" width="110" prop="currentValue" />
            <el-table-column label="使用部门" align="center" min-width="120" prop="custodyDeptName" show-overflow-tooltip />
            <el-table-column label="状态" align="center" width="90">
              <template #default="{ row }">
                <el-tag :type="getAssetStatusType(row.assetStatus)">{{ getDictLabel(ep_asset_status, row.assetStatus) }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" fixed="right" min-width="230">
              <template #default="{ row }">
                <el-button link type="primary" @click="handleView(row)">详情</el-button>
                <el-button link type="primary" @click="handleUpdate(row)">编辑</el-button>
                <el-button link type="info" @click="openBorrowRecords(row)">借用记录</el-button>
                <el-button v-if="canBorrow(row)" link type="warning" @click="openBorrowDialog(row)">借用</el-button>
                <el-button v-if="canReturn(row)" link type="success" @click="openReturnDialog(row)">归还</el-button>
                <el-button v-if="Number(row.assetStatus) !== 4" link type="danger" @click="openScrapDialog(row)">报废</el-button>
              </template>
            </el-table-column>
          </el-table>

          <pagination
            v-show="total > 0"
            :total="total"
            v-model:page="queryParams.pageNum"
            v-model:limit="queryParams.pageSize"
            @pagination="getList"
          />
        </el-card>
      </div>
    </div>

    <el-dialog :title="assetDialog.title" v-model="assetDialog.visible" width="840px" append-to-body destroy-on-close>
      <el-form ref="equipmentFormRef" :model="form" :rules="rules" label-width="92px">
        <div class="asset-form__grid">
          <el-form-item label="资产名称" prop="assetName">
            <el-input v-model="form.assetName" placeholder="请输入资产名称" maxlength="100" />
          </el-form-item>
          <el-form-item label="资产类别" prop="assetCategoryId">
            <el-select v-model="form.assetCategoryId" placeholder="请选择资产类别" class="w-full">
              <el-option v-for="item in ep_asset_category" :key="item.value" :label="item.label" :value="Number(item.value)" />
            </el-select>
          </el-form-item>
          <el-form-item label="规格型号" prop="specModel">
            <el-input v-model="form.specModel" placeholder="请输入规格型号" />
          </el-form-item>
          <el-form-item label="购买日期" prop="purchaseDate">
            <el-date-picker v-model="form.purchaseDate" type="date" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择购买日期" class="w-full" />
          </el-form-item>
          <el-form-item label="购入金额" prop="purchaseAmount">
            <el-input-number v-model="form.purchaseAmount" :min="0" :precision="2" class="w-full" />
          </el-form-item>
          <el-form-item label="保管部门" prop="custodyDeptId">
            <el-select v-model="form.custodyDeptId" placeholder="请选择保管部门" class="w-full" filterable>
              <el-option v-for="item in deptOptions" :key="item.deptId || item.id" :label="item.deptName" :value="Number(item.deptId || item.id)" />
            </el-select>
          </el-form-item>
          <el-form-item label="保管人" prop="custodianUserId">
            <el-input :model-value="form.custodianUserName" readonly placeholder="请选择保管人" @click="openUserSelector('custodian')">
              <template #append>
                <el-button icon="Search" @click="openUserSelector('custodian')" />
              </template>
            </el-input>
          </el-form-item>
          <el-form-item label="备注">
            <el-input v-model="form.remark" placeholder="请输入备注信息" />
          </el-form-item>
        </div>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancelAssetDialog">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="资产详情" v-model="detailDialog.visible" width="920px" append-to-body destroy-on-close>
      <table class="asset-detail-table">
        <tbody>
          <tr>
            <th>资产编号</th>
            <td>{{ detailAsset.assetCode || '-' }}</td>
            <th>资产名称</th>
            <td>{{ detailAsset.assetName || '-' }}</td>
          </tr>
          <tr>
            <th>资产类别</th>
            <td><dict-tag :options="ep_asset_category" :value="detailAsset.assetCategoryId" :show-value="false" /></td>
            <th>规格型号</th>
            <td>{{ detailAsset.specModel || '-' }}</td>
          </tr>
          <tr>
            <th>购买日期</th>
            <td>{{ formatDate(detailAsset.purchaseDate) }}</td>
            <th>原值</th>
            <td>{{ formatWan(detailAsset.originalValue) }}</td>
          </tr>
          <tr>
            <th>现值</th>
            <td>{{ formatWan(detailAsset.currentValue) }}</td>
            <th>保管部门</th>
            <td>{{ detailAsset.custodyDeptName || '-' }}</td>
          </tr>
          <tr>
            <th>保管人</th>
            <td>{{ detailAsset.custodianUserName || '-' }}</td>
            <th>资产状态</th>
            <td><el-tag :type="getAssetStatusType(detailAsset.assetStatus)">{{ getDictLabel(ep_asset_status, detailAsset.assetStatus) }}</el-tag></td>
          </tr>
        </tbody>
      </table>
    </el-dialog>

    <el-dialog :title="`${borrowRecordsTitle}`" v-model="borrowRecordsDialog.visible" width="1080px" append-to-body destroy-on-close>
      <div class="borrow-record__summary" v-if="selectedAsset">
        <div><span>资产编号：</span>{{ selectedAsset.assetCode }}</div>
        <div><span>资产名称：</span>{{ selectedAsset.assetName }}</div>
        <div><span>当前状态：</span><el-tag :type="getAssetStatusType(selectedAsset.assetStatus)">{{ getDictLabel(ep_asset_status, selectedAsset.assetStatus) }}</el-tag></div>
      </div>
      <el-table :data="borrowRecords" border>
        <el-table-column label="借用人" prop="borrowUserName" min-width="100" />
        <el-table-column label="借用日期" min-width="140">
          <template #default="{ row }">
            <span>{{ formatDateTime(row.borrowTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="借用事由" prop="borrowReason" min-width="140" show-overflow-tooltip />
        <el-table-column label="预计归还" min-width="120">
          <template #default="{ row }">
            <span>{{ formatDate(row.expectedReturnDate) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="实际归还" min-width="120">
          <template #default="{ row }">
            <span>{{ formatDate(row.actualReturnTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" width="100">
          <template #default="{ row }">
            <el-tag :type="getBorrowRecordStatusType(row)">{{ getBorrowRecordStatusLabel(row) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="归还状况" align="center" width="100">
          <template #default="{ row }">
            <span>{{ row.returnCondition ? getDictLabel(ep_return_condition, row.returnCondition) : '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="120">
          <template #default="{ row }">
            <el-button link type="primary" @click="viewBorrowRecord(row)">详情</el-button>
            <el-button v-if="canConfirmReturn(row)" link type="warning" @click="confirmReturn(row)">确认</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>

    <el-dialog title="借用申请" v-model="borrowDialog.visible" width="760px" append-to-body destroy-on-close>
      <el-form ref="borrowFormRef" :model="borrowForm" :rules="borrowRules" label-width="92px">
        <el-form-item label="资产信息">
          <div class="asset-dialog__asset-info">{{ selectedAsset?.assetName }} - {{ selectedAsset?.assetCode }}</div>
        </el-form-item>
        <el-form-item label="借用人" prop="borrowUserId">
          <el-input :model-value="borrowForm.borrowUserName" readonly placeholder="请选择" @click="openUserSelector('borrowUser')">
            <template #append>
              <el-button icon="Search" @click="openUserSelector('borrowUser')" />
            </template>
          </el-input>
        </el-form-item>
        <el-form-item label="借用事由" prop="borrowReason">
          <el-input v-model="borrowForm.borrowReason" type="textarea" :rows="4" placeholder="请详细说明借用事由" />
        </el-form-item>
        <el-form-item label="预计归还" prop="expectedReturnDate">
          <el-date-picker v-model="borrowForm.expectedReturnDate" type="date" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择预计归还日期" class="w-full" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="borrowDialog.visible = false">取消</el-button>
          <el-button :loading="borrowSubmitting" type="primary" @click="submitBorrowForm">提交借用</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="归还申请" v-model="returnDialog.visible" width="760px" append-to-body destroy-on-close>
      <el-form ref="returnFormRef" :model="returnForm" :rules="returnRules" label-width="92px">
        <el-form-item label="资产信息">
          <div class="asset-dialog__asset-info">{{ selectedAsset?.assetName }} - {{ selectedAsset?.assetCode }}</div>
        </el-form-item>
        <el-form-item label="归还人" prop="returnUserId">
          <el-input :model-value="returnForm.returnUserName" readonly placeholder="请选择" @click="openUserSelector('returnUser')">
            <template #append>
              <el-button icon="Search" @click="openUserSelector('returnUser')" />
            </template>
          </el-input>
        </el-form-item>
        <el-form-item label="资产状况" prop="returnCondition">
          <el-radio-group v-model="returnForm.returnCondition">
            <el-radio v-for="item in ep_return_condition" :key="item.value" :label="Number(item.value)">{{ item.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="归还说明" prop="returnDesc">
          <el-input v-model="returnForm.returnDesc" type="textarea" :rows="4" placeholder="请说明资产使用情况" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="returnDialog.visible = false">取消</el-button>
          <el-button :loading="returnSubmitting" type="primary" @click="submitReturnForm">提交归还</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="资产报废" v-model="scrapDialog.visible" width="760px" append-to-body destroy-on-close>
      <el-form ref="scrapFormRef" :model="scrapForm" :rules="scrapRules" label-width="92px">
        <el-form-item label="资产信息">
          <div class="asset-dialog__asset-info">{{ selectedAsset?.assetName }} - {{ selectedAsset?.assetCode }}</div>
        </el-form-item>
        <el-form-item label="操作人" prop="scrapOperatorUserId">
          <el-input :model-value="scrapForm.scrapOperatorUserName" readonly placeholder="请选择" @click="openUserSelector('scrapOperator')">
            <template #append>
              <el-button icon="Search" @click="openUserSelector('scrapOperator')" />
            </template>
          </el-input>
        </el-form-item>
        <el-form-item label="报废原因" prop="scrapReasonId">
          <el-select v-model="scrapForm.scrapReasonId" placeholder="请选择报废原因" class="w-full">
            <el-option v-for="item in ep_scrap_reason" :key="item.value" :label="item.label" :value="Number(item.value)" />
          </el-select>
        </el-form-item>
        <el-form-item label="报废说明" prop="scrapDesc">
          <el-input v-model="scrapForm.scrapDesc" type="textarea" :rows="4" placeholder="请详细说明报废原因和资产现状" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="scrapDialog.visible = false">取消</el-button>
          <el-button :loading="scrapSubmitting" type="primary" @click="submitScrapForm">确认报废</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="借用记录详情" v-model="recordDetailDialog.visible" width="700px" append-to-body destroy-on-close>
      <table class="asset-detail-table" v-if="recordDetail">
        <tbody>
          <tr>
            <th>借用人</th>
            <td>{{ recordDetail.borrowUserName || '-' }}</td>
            <th>借用日期</th>
            <td>{{ formatDateTime(recordDetail.borrowTime) }}</td>
          </tr>
          <tr>
            <th>借用事由</th>
            <td colspan="3">{{ recordDetail.borrowReason || '-' }}</td>
          </tr>
          <tr>
            <th>预计归还</th>
            <td>{{ formatDate(recordDetail.expectedReturnDate) }}</td>
            <th>实际归还</th>
            <td>{{ formatDate(recordDetail.actualReturnTime) }}</td>
          </tr>
          <tr>
            <th>归还人</th>
            <td>{{ recordDetail.returnUserName || '-' }}</td>
            <th>归还状况</th>
            <td>{{ recordDetail.returnCondition ? getDictLabel(ep_return_condition, recordDetail.returnCondition) : '-' }}</td>
          </tr>
          <tr>
            <th>归还说明</th>
            <td colspan="3">{{ recordDetail.returnDesc || '-' }}</td>
          </tr>
        </tbody>
      </table>
    </el-dialog>

    <UserSelect ref="userSelectRef" :multiple="false" :data="currentUserValue" @confirm-call-back="handleUserSelect" />
  </div>
</template>

<script setup name="Equipment">
import { listEquipment, getEquipment, delEquipment, addEquipment, updateEquipment } from '@/api/app/ep/equipment';
import { listEquipmentBorrowRecord, addEquipmentBorrowRecord, updateEquipmentBorrowRecord } from '@/api/app/ep/equipmentBorrowRecord';
import { listDept } from '@/api/system/dept';
import UserSelect from '@/components/UserSelect/index.vue';

const { proxy } = getCurrentInstance();
const { ep_asset_category, ep_asset_status, ep_scrap_reason, ep_return_condition, ep_borrow_status } = toRefs(
  proxy?.useDict('ep_asset_category', 'ep_asset_status', 'ep_scrap_reason', 'ep_return_condition', 'ep_borrow_status')
);

const equipmentList = ref([]);
const summaryAssets = ref([]);
const summaryBorrowRecords = ref([]);
const borrowRecords = ref([]);
const deptOptions = ref([]);
const loading = ref(false);
const buttonLoading = ref(false);
const borrowSubmitting = ref(false);
const returnSubmitting = ref(false);
const scrapSubmitting = ref(false);
const total = ref(0);
const categoryKeyword = ref('');
const selectedCategory = ref(1);
const currentUserScene = ref('');
const currentUserValue = ref(undefined);
const selectedAsset = ref();
const recordDetail = ref();

const queryFormRef = ref();
const equipmentFormRef = ref();
const borrowFormRef = ref();
const returnFormRef = ref();
const scrapFormRef = ref();
const userSelectRef = ref();

const assetDialog = reactive({
  visible: false,
  title: ''
});

const detailDialog = reactive({ visible: false });
const borrowRecordsDialog = reactive({ visible: false });
const borrowDialog = reactive({ visible: false });
const returnDialog = reactive({ visible: false });
const scrapDialog = reactive({ visible: false });
const recordDetailDialog = reactive({ visible: false });

const initFormData = {
  id: undefined,
  assetCode: '',
  assetName: '',
  assetCategoryId: 1,
  specModel: '',
  purchaseDate: undefined,
  purchaseAmount: undefined,
  originalValue: undefined,
  currentValue: undefined,
  assetStatus: 1,
  custodyDeptId: undefined,
  custodyDeptName: '',
  custodianUserId: undefined,
  custodianUserName: '',
  scrapOperatorUserId: undefined,
  scrapOperatorUserName: '',
  scrapReasonId: undefined,
  scrapDesc: '',
  scrapTime: undefined,
  remark: ''
};

const form = reactive({ ...initFormData });
const detailAsset = reactive({ ...initFormData });

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  assetName: undefined,
  assetStatus: undefined
});

const borrowForm = reactive({
  id: undefined,
  assetId: undefined,
  borrowUserId: undefined,
  borrowUserName: '',
  borrowReason: '',
  expectedReturnDate: undefined
});

const returnForm = reactive({
  id: undefined,
  returnUserId: undefined,
  returnUserName: '',
  returnCondition: 1,
  returnDesc: ''
});

const scrapForm = reactive({
  scrapOperatorUserId: undefined,
  scrapOperatorUserName: '',
  scrapReasonId: undefined,
  scrapDesc: ''
});

const rules = {
  assetName: [{ required: true, message: '资产名称不能为空', trigger: 'blur' }],
  assetCategoryId: [{ required: true, message: '请选择资产类别', trigger: 'change' }],
  specModel: [{ required: true, message: '规格型号不能为空', trigger: 'blur' }],
  purchaseDate: [{ required: true, message: '请选择购买日期', trigger: 'change' }],
  purchaseAmount: [{ required: true, message: '请输入购入金额', trigger: 'change' }],
  custodyDeptId: [{ required: true, message: '请选择保管部门', trigger: 'change' }],
  custodianUserId: [{ required: true, message: '请选择保管人', trigger: 'change' }]
};

const borrowRules = {
  borrowUserId: [{ required: true, message: '请选择借用人', trigger: 'change' }],
  borrowReason: [{ required: true, message: '请输入借用事由', trigger: 'blur' }],
  expectedReturnDate: [{ required: true, message: '请选择预计归还日期', trigger: 'change' }]
};

const returnRules = {
  returnUserId: [{ required: true, message: '请选择归还人', trigger: 'change' }],
  returnCondition: [{ required: true, message: '请选择资产状况', trigger: 'change' }],
  returnDesc: [{ required: true, message: '请输入归还说明', trigger: 'blur' }]
};

const scrapRules = {
  scrapOperatorUserId: [{ required: true, message: '请选择操作人', trigger: 'change' }],
  scrapReasonId: [{ required: true, message: '请选择报废原因', trigger: 'change' }],
  scrapDesc: [{ required: true, message: '请输入报废说明', trigger: 'blur' }]
};

const filteredCategoryOptions = computed(() =>
  (ep_asset_category.value || []).filter((item) => !categoryKeyword.value || item.label.includes(categoryKeyword.value))
);

const summary = computed(() => ({
  total: summaryAssets.value.length,
  inUse: summaryAssets.value.filter((item) => Number(item.assetStatus) === 2).length,
  borrowing: summaryBorrowRecords.value.filter((item) => Number(item.borrowStatus) === 1).length,
  totalValue: summaryAssets.value.reduce((sum, item) => sum + Number(item.currentValue || 0), 0)
}));

const borrowRecordsTitle = computed(() => {
  if (!selectedAsset.value) {
    return '借用归还记录';
  }
  return `${selectedAsset.value.assetName} - 借用归还记录`;
});

const buildQuery = (all = false) => ({
  pageNum: 1,
  pageSize: all ? 1000 : queryParams.pageSize,
  assetName: queryParams.assetName,
  assetStatus: queryParams.assetStatus,
  assetCategoryId: selectedCategory.value
});

const formatDate = (value) => (value ? proxy?.parseTime(value, '{y}-{m}-{d}') : '-');
const formatDateTime = (value) => (value ? proxy?.parseTime(value, '{y}-{m}-{d} {h}:{i}') : '-');
const formatWan = (value) => (value == null || value === '' ? '-' : `¥${value}万`);
const formatTotalValue = (value) => `¥${Number(value || 0).toFixed(2)}万`;

const getDictLabel = (options, value) => options.value?.find((item) => Number(item.value) === Number(value))?.label || '-';
const getAssetStatusType = (status) => {
  const map = { 1: 'info', 2: 'success', 3: 'warning', 4: 'danger' };
  return map[Number(status)] || 'info';
};

const getCategoryCount = (categoryValue) => summaryAssets.value.filter((item) => Number(item.assetCategoryId) === Number(categoryValue)).length;
const getActiveBorrowRecord = (assetId) => borrowRecords.value.find((item) => Number(item.assetId) === Number(assetId) && Number(item.borrowStatus) === 1);
const canBorrow = (row) => Number(row.assetStatus) !== 4 && !summaryBorrowRecords.value.some((item) => Number(item.assetId) === Number(row.id) && Number(item.borrowStatus) === 1);
const canReturn = (row) => summaryBorrowRecords.value.some((item) => Number(item.assetId) === Number(row.id) && Number(item.borrowStatus) === 1);
const canConfirmReturn = (row) => Number(row.borrowStatus) === 1 && !!row.actualReturnTime;
const getBorrowRecordStatusLabel = (row) => {
  if (Number(row.borrowStatus) === 2) return '已归还';
  if (row.actualReturnTime) return '待确认';
  return '借用中';
};
const getBorrowRecordStatusType = (row) => {
  if (Number(row.borrowStatus) === 2) return 'success';
  if (row.actualReturnTime) return 'warning';
  return 'info';
};

const loadDeptOptions = async () => {
  const res = await listDept();
  deptOptions.value = res.data || res.rows || [];
};

const getList = async () => {
  loading.value = true;
  try {
    const res = await listEquipment({
      ...buildQuery(),
      pageNum: queryParams.pageNum
    });
    equipmentList.value = res.rows || [];
    total.value = res.total || 0;
  } finally {
    loading.value = false;
  }
};

const loadSummaryData = async () => {
  const [assetRes, borrowRes] = await Promise.all([
    listEquipment(buildQuery(true)),
    listEquipmentBorrowRecord({ pageNum: 1, pageSize: 1000 })
  ]);
  summaryAssets.value = assetRes.rows || [];
  summaryBorrowRecords.value = borrowRes.rows || [];
};

const loadPageData = async () => {
  await Promise.all([getList(), loadSummaryData()]);
};

const resetAssetForm = () => {
  Object.assign(form, initFormData);
  equipmentFormRef.value?.resetFields();
};

const cancelAssetDialog = () => {
  assetDialog.visible = false;
  resetAssetForm();
};

const handleQuery = () => {
  queryParams.pageNum = 1;
  loadPageData();
};

const resetQuery = () => {
  queryFormRef.value?.resetFields?.();
  queryParams.assetName = undefined;
  queryParams.assetStatus = undefined;
  handleQuery();
};

const handleCategoryChange = (value) => {
  selectedCategory.value = Number(value);
  handleQuery();
};

const handleAdd = () => {
  resetAssetForm();
  form.assetCategoryId = selectedCategory.value;
  assetDialog.title = '资产入库';
  assetDialog.visible = true;
};

const handleView = async (row) => {
  const res = await getEquipment(row.id);
  Object.assign(detailAsset, initFormData, res.data || {});
  detailDialog.visible = true;
};

const handleUpdate = async (row) => {
  resetAssetForm();
  const res = await getEquipment(row.id);
  Object.assign(form, initFormData, res.data || {});
  assetDialog.title = '编辑资产';
  assetDialog.visible = true;
};

const handleDelete = async (row) => {
  await proxy?.$modal.confirm(`是否确认删除资产“${row.assetName}”？`);
  await delEquipment(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await loadPageData();
};

const submitForm = () => {
  equipmentFormRef.value?.validate(async (valid) => {
    if (!valid) return;
    buttonLoading.value = true;
    try {
      const payload = {
        ...form,
        originalValue: form.purchaseAmount,
        currentValue: form.currentValue ?? form.purchaseAmount,
        assetStatus: form.assetStatus || 1
      };
      if (payload.id) {
        await updateEquipment(payload);
      } else {
        await addEquipment(payload);
      }
      proxy?.$modal.msgSuccess('操作成功');
      cancelAssetDialog();
      await loadPageData();
    } finally {
      buttonLoading.value = false;
    }
  });
};

const openUserSelector = (scene) => {
  currentUserScene.value = scene;
  if (scene === 'custodian') currentUserValue.value = form.custodianUserId;
  if (scene === 'borrowUser') currentUserValue.value = borrowForm.borrowUserId;
  if (scene === 'returnUser') currentUserValue.value = returnForm.returnUserId;
  if (scene === 'scrapOperator') currentUserValue.value = scrapForm.scrapOperatorUserId;
  userSelectRef.value?.open?.();
};

const handleUserSelect = (users) => {
  const user = Array.isArray(users) ? users[0] : undefined;
  if (!user) return;
  if (currentUserScene.value === 'custodian') {
    form.custodianUserId = user.userId;
    form.custodianUserName = user.nickName || user.userName;
  }
  if (currentUserScene.value === 'borrowUser') {
    borrowForm.borrowUserId = user.userId;
    borrowForm.borrowUserName = user.nickName || user.userName;
  }
  if (currentUserScene.value === 'returnUser') {
    returnForm.returnUserId = user.userId;
    returnForm.returnUserName = user.nickName || user.userName;
  }
  if (currentUserScene.value === 'scrapOperator') {
    scrapForm.scrapOperatorUserId = user.userId;
    scrapForm.scrapOperatorUserName = user.nickName || user.userName;
  }
};

const openBorrowRecords = async (row) => {
  selectedAsset.value = row;
  const res = await listEquipmentBorrowRecord({ pageNum: 1, pageSize: 200, assetId: row.id });
  borrowRecords.value = res.rows || [];
  borrowRecordsDialog.visible = true;
};

const openBorrowDialog = (row) => {
  selectedAsset.value = row;
  Object.assign(borrowForm, {
    id: undefined,
    assetId: row.id,
    borrowUserId: undefined,
    borrowUserName: '',
    borrowReason: '',
    expectedReturnDate: undefined
  });
  borrowDialog.visible = true;
};

const submitBorrowForm = () => {
  borrowFormRef.value?.validate(async (valid) => {
    if (!valid) return;
    borrowSubmitting.value = true;
    try {
      await addEquipmentBorrowRecord({
        assetId: borrowForm.assetId,
        borrowUserId: borrowForm.borrowUserId,
        borrowReason: borrowForm.borrowReason,
        expectedReturnDate: borrowForm.expectedReturnDate,
        borrowStatus: 1
      });
      proxy?.$modal.msgSuccess('借用申请已提交');
      borrowDialog.visible = false;
      await loadPageData();
    } finally {
      borrowSubmitting.value = false;
    }
  });
};

const openReturnDialog = async (row) => {
  selectedAsset.value = row;
  const res = await listEquipmentBorrowRecord({ pageNum: 1, pageSize: 20, assetId: row.id });
  const active = (res.rows || []).find((item) => Number(item.borrowStatus) === 1);
  if (!active) {
    proxy?.$modal.msgWarning('当前资产没有借用中的记录');
    return;
  }
  returnForm.id = active.id;
  returnForm.returnUserId = undefined;
  returnForm.returnUserName = '';
  returnForm.returnCondition = 1;
  returnForm.returnDesc = '';
  returnDialog.visible = true;
};

const submitReturnForm = () => {
  returnFormRef.value?.validate(async (valid) => {
    if (!valid) return;
    returnSubmitting.value = true;
    try {
      const record = summaryBorrowRecords.value.find((item) => Number(item.id) === Number(returnForm.id));
      await updateEquipmentBorrowRecord({
        ...(record || {}),
        id: returnForm.id,
        returnUserId: returnForm.returnUserId,
        returnCondition: returnForm.returnCondition,
        returnDesc: returnForm.returnDesc,
        actualReturnTime: new Date().toISOString().slice(0, 19).replace('T', ' '),
        borrowStatus: 1
      });
      proxy?.$modal.msgSuccess('归还申请已提交');
      returnDialog.visible = false;
      await loadPageData();
      if (selectedAsset.value) {
        await openBorrowRecords(selectedAsset.value);
      }
    } finally {
      returnSubmitting.value = false;
    }
  });
};

const confirmReturn = async (row) => {
  await proxy?.$modal.confirm('确认完成归还并更新资产状态吗？');
  await updateEquipmentBorrowRecord({
    ...row,
    borrowStatus: 2
  });
  proxy?.$modal.msgSuccess('归还已确认');
  await loadPageData();
  if (selectedAsset.value) {
    await openBorrowRecords(selectedAsset.value);
  }
};

const openScrapDialog = (row) => {
  selectedAsset.value = row;
  Object.assign(scrapForm, {
    scrapOperatorUserId: undefined,
    scrapOperatorUserName: '',
    scrapReasonId: undefined,
    scrapDesc: ''
  });
  scrapDialog.visible = true;
};

const submitScrapForm = () => {
  scrapFormRef.value?.validate(async (valid) => {
    if (!valid) return;
    scrapSubmitting.value = true;
    try {
      await updateEquipment({
        ...selectedAsset.value,
        assetStatus: 4,
        scrapOperatorUserId: scrapForm.scrapOperatorUserId,
        scrapReasonId: scrapForm.scrapReasonId,
        scrapDesc: scrapForm.scrapDesc,
        scrapTime: new Date().toISOString().slice(0, 19).replace('T', ' ')
      });
      proxy?.$modal.msgSuccess('资产已报废');
      scrapDialog.visible = false;
      await loadPageData();
    } finally {
      scrapSubmitting.value = false;
    }
  });
};

const viewBorrowRecord = (row) => {
  recordDetail.value = row;
  recordDetailDialog.visible = true;
};

onMounted(async () => {
  await Promise.all([loadDeptOptions(), loadPageData()]);
});
</script>

<style scoped>
.asset-layout {
  display: grid;
  grid-template-columns: 220px minmax(0, 1fr);
  gap: 16px;
}

.asset-sidebar__card {
  min-height: 100%;
}

.asset-sidebar__title {
  font-size: 14px;
  font-weight: 600;
  color: #0f172a;
  margin-bottom: 12px;
}

.asset-sidebar__list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.asset-sidebar__item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 10px 12px;
  border-radius: 6px;
  cursor: pointer;
  background: #f8fafc;
  color: #334155;
}

.asset-sidebar__item.is-active {
  background: #eff6ff;
  color: #2563eb;
}

.asset-page__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
}

.asset-page__title {
  font-size: 16px;
  font-weight: 600;
  color: #0f172a;
}

.asset-page__subtitle {
  margin-top: 4px;
  font-size: 12px;
  color: #94a3b8;
}

.asset-page__actions {
  display: flex;
  align-items: center;
  gap: 10px;
}

.asset-summary {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 16px;
  margin-bottom: 16px;
}

.asset-summary__card {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 18px 20px;
  border-radius: 10px;
  background: #fff;
  box-shadow: 0 4px 12px rgba(15, 23, 42, 0.06);
  border-left: 4px solid transparent;
}

.asset-summary__card.blue { border-left-color: #3b82f6; }
.asset-summary__card.green { border-left-color: #10b981; }
.asset-summary__card.orange { border-left-color: #f59e0b; }
.asset-summary__card.red { border-left-color: #ef4444; }

.asset-summary__icon {
  width: 46px;
  height: 46px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-weight: 700;
  background: linear-gradient(135deg, #60a5fa, #2563eb);
}

.asset-summary__card.green .asset-summary__icon { background: linear-gradient(135deg, #34d399, #10b981); }
.asset-summary__card.orange .asset-summary__icon { background: linear-gradient(135deg, #fbbf24, #f59e0b); }
.asset-summary__card.red .asset-summary__icon { background: linear-gradient(135deg, #fb7185, #ef4444); }

.asset-summary__value {
  font-size: 18px;
  font-weight: 700;
  color: #0f172a;
}

.asset-summary__label {
  margin-top: 4px;
  font-size: 13px;
  color: #64748b;
}

.asset-toolbar {
  margin-bottom: 12px;
}

.asset-form__grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 0 20px;
}

.asset-detail-table {
  width: 100%;
  border-collapse: collapse;
}

.asset-detail-table th,
.asset-detail-table td {
  border: 1px solid #e5e7eb;
  padding: 12px 14px;
  text-align: left;
}

.asset-detail-table th {
  width: 120px;
  background: #f8fafc;
  color: #0f172a;
  font-weight: 600;
}

.borrow-record__summary {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 18px 20px;
  margin-bottom: 16px;
  border-radius: 10px;
  background: linear-gradient(90deg, #3b82f6, #7c3aed);
  color: #fff;
  font-weight: 600;
}

.asset-dialog__asset-info {
  width: 100%;
  padding: 12px 14px;
  border-radius: 6px;
  background: #f1f5f9;
  color: #0f172a;
  font-weight: 600;
}

@media (max-width: 1200px) {
  .asset-summary {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 900px) {
  .asset-layout {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .asset-form__grid,
  .asset-summary {
    grid-template-columns: 1fr;
  }
}
</style>
