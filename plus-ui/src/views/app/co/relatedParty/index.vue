<template>
  <div class="related-party-page p-2">
    <el-card shadow="never" class="mb-3">
      <div class="text-lg font-semibold mb-4">相关方管理</div>
      <el-row :gutter="16">
        <el-col :xs="24" :sm="8">
          <el-card shadow="hover" class="stat-card stat-supplier" @click="setTypeFilter(3)">
            <div class="stat-value">{{ stats.supplierCount ?? 0 }}</div>
            <div class="stat-title">供应商</div>
            <div class="stat-desc text-gray-500 text-sm">材料设备供应</div>
          </el-card>
        </el-col>
        <el-col :xs="24" :sm="8">
          <el-card shadow="hover" class="stat-card stat-service" @click="setTypeFilter(2)">
            <div class="stat-value">{{ stats.serviceCount ?? 0 }}</div>
            <div class="stat-title">服务商</div>
            <div class="stat-desc text-gray-500 text-sm">专业服务提供</div>
          </el-card>
        </el-col>
        <el-col :xs="24" :sm="8">
          <el-card shadow="hover" class="stat-card stat-partner" @click="setTypeFilter(1)">
            <div class="stat-value">{{ stats.partnerCount ?? 0 }}</div>
            <div class="stat-title">合作伙伴</div>
            <div class="stat-desc text-gray-500 text-sm">战略合作关系</div>
          </el-card>
        </el-col>
      </el-row>
    </el-card>

    <el-card shadow="never" class="mb-3">
      <el-form :inline="true" :model="queryParams" class="flex flex-wrap items-end gap-2">
        <el-form-item label="关键字" prop="keyword">
          <el-input v-model="queryParams.keyword" placeholder="相关方名称 / 联系人" clearable style="width: 220px" @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="类型" prop="companyTypeId">
          <el-select v-model="queryParams.companyTypeId" placeholder="全部类型" clearable style="width: 140px">
            <el-option v-for="d in company_type" :key="d.value" :label="d.label" :value="Number(d.value)" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="companyStatus">
          <el-select v-model="queryParams.companyStatus" placeholder="全部状态" clearable style="width: 140px">
            <el-option v-for="d in company_status" :key="d.value" :label="d.label" :value="Number(d.value)" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
        <el-form-item class="ml-auto">
          <el-button type="primary" icon="Plus" @click="openPartyForm()" v-hasPermi="['co:relatedParty:add']">新增相关方</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="never">
      <div class="flex flex-wrap items-center justify-between gap-3 mb-3">
        <span class="font-medium">相关方列表</span>
        <el-button-group>
          <el-button :type="viewMode === 'list' ? 'primary' : 'default'" icon="List" @click="viewMode = 'list'">列表</el-button>
          <el-button :type="viewMode === 'card' ? 'primary' : 'default'" icon="Grid" @click="viewMode = 'card'">卡片</el-button>
        </el-button-group>
      </div>

      <div v-loading="loading">
        <!-- 列表模式：仅列表 -->
        <el-table v-show="viewMode === 'list'" border :data="relatedPartyList">
          <el-table-column label="企业名称" prop="companyName" min-width="200" show-overflow-tooltip />
          <el-table-column label="企业代码" prop="companyCode" width="160" show-overflow-tooltip />
          <el-table-column label="类型" prop="companyTypeName" width="100" />
          <el-table-column label="联系人" prop="contactPerson" width="100" />
          <el-table-column label="电话" prop="contactPhone" width="120" />
          <el-table-column label="合同金额" width="120">
            <template #default="{ row }">¥{{ formatMoney(contractAmountMap[row.id]) }}</template>
          </el-table-column>
          <el-table-column label="状态" prop="companyStatusName" width="100" />
          <el-table-column label="操作" width="200" fixed="right">
            <template #default="{ row }">
              <el-button link type="primary" @click="openDetail(row)" v-hasPermi="['co:relatedParty:query']">查看</el-button>
              <el-button link type="primary" @click="openPartyForm(row)" v-hasPermi="['co:relatedParty:edit']">编辑</el-button>
              <el-button link type="danger" @click="handleDelete(row)" v-hasPermi="['co:relatedParty:remove']">删除</el-button>
            </template>
          </el-table-column>
        </el-table>

        <!-- 仅卡片 -->
        <el-row v-show="viewMode === 'card'" :gutter="16">
          <template v-if="relatedPartyList.length">
            <el-col v-for="row in relatedPartyList" :key="row.id" :xs="24" :sm="12" :md="8" :lg="6" class="mb-4">
              <el-card shadow="hover" class="party-card h-full cursor-pointer" @click="openDetail(row)">
                <div class="font-medium text-base mb-1 line-clamp-2">{{ row.companyName }}</div>
                <div class="text-gray-500 text-xs mb-2">{{ row.companyCode }}</div>
                <div class="mb-2">
                  <el-tag v-if="row.companyTypeName" size="small" type="primary">{{ row.companyTypeName }}</el-tag>
                </div>
                <div class="text-sm text-gray-600 flex items-center gap-1 mb-1">
                  <el-icon><User /></el-icon>{{ row.contactPerson || '—' }}
                </div>
                <div class="text-sm text-gray-600 flex items-center gap-1 mb-1">
                  <el-icon><Phone /></el-icon>{{ row.contactPhone || '—' }}
                </div>
                <div class="text-sm text-gray-600 flex items-center gap-1 mb-2">
                  <el-icon><Location /></el-icon>{{ row.registerAddress || '暂无地址' }}
                </div>
                <div class="text-sm mb-2">合同金额：<span class="text-orange-500">¥{{ formatMoney(contractAmountMap[row.id]) }}</span></div>
                <div class="flex items-center justify-between flex-wrap gap-2">
                  <el-tag v-if="row.companyStatusName" size="small" type="success">{{ row.companyStatusName }}</el-tag>
                  <el-button link type="danger" size="small" @click.stop="handleDelete(row)" v-hasPermi="['co:relatedParty:remove']">删除</el-button>
                </div>
              </el-card>
            </el-col>
          </template>
          <el-empty v-else description="暂无数据" />
        </el-row>
      </div>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <!-- 新增/编辑相关方（分区 + 双列布局，对齐原型） -->
    <el-dialog
      v-model="partyDialog.visible"
      :title="partyDialog.title"
      width="760px"
      class="party-form-dialog"
      append-to-body
      destroy-on-close
      align-center
    >
      <el-form ref="partyFormRef" :model="partyForm" :rules="partyRules" label-width="96px" label-position="right" class="party-form">
        <div class="party-form__section">
          <div class="party-form__section-title">基本信息</div>
          <el-row :gutter="20">
            <el-col :xs="24" :sm="12">
              <el-form-item label="企业名称" prop="companyName">
                <el-input v-model="partyForm.companyName" placeholder="请输入企业名称" show-word-limit clearable />
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12">
              <el-form-item label="企业代码" prop="companyCode">
                <el-input v-model="partyForm.companyCode" placeholder="请输入企业代码" maxlength="100" clearable />
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12">
              <el-form-item label="企业类型" prop="companyTypeId">
                <el-select v-model="partyForm.companyTypeId" placeholder="请选择企业类型" class="w-full" clearable>
                  <el-option v-for="d in company_type" :key="d.value" :label="d.label" :value="Number(d.value)" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12">
              <el-form-item label="企业状态" prop="companyStatus">
                <el-select v-model="partyForm.companyStatus" placeholder="请选择企业状态" class="w-full" clearable>
                  <el-option v-for="d in company_status" :key="d.value" :label="d.label" :value="Number(d.value)" />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <div class="party-form__section">
          <div class="party-form__section-title">联系信息</div>
          <el-row :gutter="20">
            <el-col :xs="24" :sm="12">
              <el-form-item label="联系人" prop="contactPerson">
                <el-input v-model="partyForm.contactPerson" placeholder="请输入联系人姓名" maxlength="100" clearable />
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12">
              <el-form-item label="联系电话" prop="contactPhone">
                <el-input v-model="partyForm.contactPhone" placeholder="请输入手机号" maxlength="11" clearable />
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12">
              <el-form-item label="电子邮箱" prop="email">
                <el-input v-model="partyForm.email" placeholder="请输入电子邮箱" maxlength="100" clearable type="email" autocomplete="email" />
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12">
              <el-form-item label="注册地址" prop="registerAddress">
                <el-input v-model="partyForm.registerAddress" placeholder="请输入注册地址" maxlength="255" clearable />
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <div class="party-form__section party-form__section--last">
          <div class="party-form__section-title">其他信息</div>
          <el-form-item label="业务范围" prop="businessScope" class="party-form__item-block">
            <el-input
              v-model="partyForm.businessScope"
              type="textarea"
              :rows="4"
              resize="none"
              placeholder="请输入主要业务范围"
              maxlength="1000"
              show-word-limit
            />
          </el-form-item>
          <el-form-item label="备注说明" prop="remark" class="party-form__item-block">
            <el-input
              v-model="partyForm.remark"
              type="textarea"
              :rows="3"
              resize="none"
              placeholder="请输入备注说明"
              maxlength="1000"
              show-word-limit
            />
          </el-form-item>
        </div>
      </el-form>
      <template #footer>
          <el-button @click="partyDialog.visible = false">取 消</el-button>
          <el-button type="primary" :loading="partyDialog.loading" @click="submitPartyForm">确 定</el-button>
      </template>
    </el-dialog>

    <!-- 详情弹窗 -->
    <el-dialog
      v-model="detail.visible"
      :title="detailTitle"
      width="86%"
      class="party-detail-dialog"
      append-to-body
      destroy-on-close
      @closed="onDetailClosed"
    >
      <template v-if="detail.row">
        <div class="flex justify-end mb-2">
          <el-button type="primary" plain @click="openPartyForm(detail.row)" v-hasPermi="['co:relatedParty:edit']">编辑</el-button>
        </div>
        <el-tabs v-model="detail.tab">
          <el-tab-pane label="基本信息" name="base">
            <div class="detail-base">
              <div class="detail-section">
                <div class="detail-section__title">企业信息</div>
                <el-row :gutter="20">
                  <el-col :xs="24" :md="12"><div class="detail-item"><span class="detail-item__label">企业名称</span><span class="detail-item__value">{{ detail.row.companyName || '—' }}</span></div></el-col>
                  <el-col :xs="24" :md="12"><div class="detail-item"><span class="detail-item__label">企业代码</span><span class="detail-item__value">{{ detail.row.companyCode || '—' }}</span></div></el-col>
                  <el-col :xs="24" :md="12"><div class="detail-item"><span class="detail-item__label">企业类型</span><span class="detail-item__value">{{ detail.row.companyTypeName || '—' }}</span></div></el-col>
                  <el-col :xs="24" :md="12"><div class="detail-item"><span class="detail-item__label">企业状态</span><span class="detail-item__value">{{ detail.row.companyStatusName || '—' }}</span></div></el-col>
                  <el-col :xs="24"><div class="detail-item"><span class="detail-item__label">注册地址</span><span class="detail-item__value">{{ detail.row.registerAddress || '—' }}</span></div></el-col>
                  <el-col :xs="24"><div class="detail-item"><span class="detail-item__label">业务范围</span><span class="detail-item__value">{{ detail.row.businessScope || '—' }}</span></div></el-col>
                </el-row>
              </div>
              <div class="detail-section">
                <div class="detail-section__title">联系信息</div>
                <el-row :gutter="20">
                  <el-col :xs="24" :md="12"><div class="detail-item"><span class="detail-item__label">联系人</span><span class="detail-item__value">{{ detail.row.contactPerson || '—' }}</span></div></el-col>
                  <el-col :xs="24" :md="12"><div class="detail-item"><span class="detail-item__label">联系电话</span><span class="detail-item__value">{{ detail.row.contactPhone || '—' }}</span></div></el-col>
                  <el-col :xs="24"><div class="detail-item"><span class="detail-item__label">电子邮箱</span><span class="detail-item__value">{{ detail.row.email || '—' }}</span></div></el-col>
                </el-row>
              </div>
              <div class="detail-section detail-section--last">
                <div class="detail-section__title">其他信息</div>
                <el-row :gutter="20">
                  <el-col :xs="24" :md="12"><div class="detail-item"><span class="detail-item__label">创建时间</span><span class="detail-item__value">{{ proxy?.parseTime(detail.row.createTime) || '—' }}</span></div></el-col>
                  <el-col :xs="24" :md="12"><div class="detail-item"><span class="detail-item__label">更新时间</span><span class="detail-item__value">{{ proxy?.parseTime(detail.row.updateTime) || '—' }}</span></div></el-col>
                  <el-col :xs="24"><div class="detail-item"><span class="detail-item__label">备注</span><span class="detail-item__value">{{ detail.row.remark || '—' }}</span></div></el-col>
                </el-row>
              </div>
            </div>
          </el-tab-pane>
          <el-tab-pane label="资质管理" name="qual">
            <div class="mb-2 flex justify-between items-center">
              <span class="font-medium">资质证书管理</span>
              <el-button type="primary" size="small" icon="Plus" @click="openQualForm()" v-hasPermi="['co:relatedParty:add']">新增</el-button>
            </div>
            <el-table v-loading="qualLoading" border :data="qualList" size="small">
              <el-table-column type="index" label="序号" width="60" />
              <el-table-column label="资质名称" prop="qualificationName" min-width="140" />
              <el-table-column label="证书编号" prop="certificateNumber" width="120" />
              <el-table-column label="资质类型" prop="qualificationTypeName" width="110" />
              <el-table-column label="颁发机构" prop="issuingAuthority" min-width="120" />
              <el-table-column label="有效期至" width="170">
                <template #default="{ row }">{{ row.expiryDate ? proxy?.parseTime(row.expiryDate) : '长期有效' }}</template>
              </el-table-column>
              <el-table-column label="状态" width="90">
                <template #default="{ row }">
                  <el-tag v-if="row.certificateStatusName" size="small" type="success">{{ row.certificateStatusName }}</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="操作" width="140" fixed="right">
                <template #default="{ row }">
                  <el-button link type="primary" @click="openQualForm(row)">编辑</el-button>
                  <el-button link type="danger" @click="handleQualDelete(row)" v-hasPermi="['co:relatedParty:remove']">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane label="相关合同" name="contract">
            <el-table v-loading="contractLoading" border :data="contractList" size="small">
              <el-table-column label="合同名称" prop="contractName" min-width="160" show-overflow-tooltip />
              <el-table-column label="合同编号" prop="contractCode" width="120" />
              <el-table-column label="合同金额" width="120">
                <template #default="{ row }">¥{{ formatMoney(row.contractAmount) }}</template>
              </el-table-column>
              <el-table-column label="签订日期" width="120">
                <template #default="{ row }">{{ row.signDate ? proxy?.parseTime(row.signDate, '{y}-{m}-{d}') : '—' }}</template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane label="相关项目" name="project">
            <el-table v-loading="projectLoading" border :data="projectList" size="small">
              <el-table-column label="项目名称" prop="projectName" min-width="180" show-overflow-tooltip />
              <el-table-column label="项目编号" prop="projectCode" width="140" />
              <el-table-column label="负责人" prop="projectDirectorId" width="100" />
            </el-table>
          </el-tab-pane>
          <el-tab-pane label="合作资金" name="fund">
            <el-empty description="合作资金与收付款明细可在合同、财务模块中查看" />
          </el-tab-pane>
        </el-tabs>
      </template>
      <template #footer>
        <el-button @click="detail.visible = false">关 闭</el-button>
      </template>
    </el-dialog>

    <!-- 资质证书表单 -->
    <el-dialog v-model="qualDialog.visible" :title="qualDialog.title" width="560px" append-to-body destroy-on-close>
      <el-form ref="qualFormRef" :model="qualForm" :rules="qualRules" label-width="110px">
        <el-form-item label="资质名称" prop="qualificationName">
          <el-input v-model="qualForm.qualificationName" placeholder="请输入资质名称" />
        </el-form-item>
        <el-form-item label="证书编号" prop="certificateNumber">
          <el-input v-model="qualForm.certificateNumber" placeholder="请输入证书编号" />
        </el-form-item>
        <el-form-item label="资质类型" prop="qualificationTypeId">
          <el-select v-model="qualForm.qualificationTypeId" placeholder="请选择资质类型" class="w-full">
            <el-option v-for="d in qualification_type" :key="d.value" :label="d.label" :value="Number(d.value)" />
          </el-select>
        </el-form-item>
        <el-form-item label="颁发机构" prop="issuingAuthority">
          <el-input v-model="qualForm.issuingAuthority" placeholder="请输入颁发机构" />
        </el-form-item>
        <el-form-item label="颁发日期" prop="issueDate">
          <el-date-picker v-model="qualForm.issueDate" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="选择颁发日期" class="w-full" />
        </el-form-item>
        <el-form-item label="证书有效期" prop="validityMode">
          <el-radio-group v-model="qualForm.validityMode">
            <el-radio :label="1">时间有效</el-radio>
            <el-radio :label="2">长期有效</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-if="qualForm.validityMode === 1" label="有效期至" prop="expiryDate">
          <el-date-picker v-model="qualForm.expiryDate" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="选择有效期" class="w-full" />
        </el-form-item>
        <el-form-item label="证书附件" prop="attachmentOssId">
          <SysFileUpload
            v-model="qualForm.attachmentOssId"
            :limit="3"
            :file-size="50"
            :file-type="['pdf', 'doc', 'docx', 'jpg', 'jpeg', 'png']"
            :business-id="qualForm.id"
            :position="1"
            business-type="co_related_party_qualification"
          />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="qualForm.remark" type="textarea" :rows="2" maxlength="200" show-word-limit placeholder="请输入备注信息" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="qualDialog.visible = false">取 消</el-button>
        <el-button type="primary" :loading="qualDialog.loading" @click="submitQualForm">确 定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="RelatedParty">
import { User, Phone, Location } from '@element-plus/icons-vue';
import SysFileUpload from '@/components/SysFileUpload/index.vue';
import {
  listRelatedParty,
  getRelatedParty,
  addRelatedParty,
  updateRelatedParty,
  delRelatedParty,
  getRelatedPartyStats,
  listRelatedPartyContracts,
  listRelatedPartyProjects
} from '@/api/app/co/relatedParty';
import { listQualification, addQualification, updateQualification, delQualification } from '@/api/app/co/relatedPartyQualification';

const { proxy } = getCurrentInstance();
const { co_related_party_company_type: company_type, co_related_party_company_status: company_status, co_related_party_qualification_type: qualification_type } = toRefs(
  proxy?.useDict('co_related_party_company_type', 'co_related_party_company_status', 'co_related_party_qualification_type')
);

const loading = ref(true);
const relatedPartyList = ref([]);
const total = ref(0);
const viewMode = ref('list');

const stats = ref({});

const queryParams = reactive({
  pageNum: 1,
  pageSize: 12,
  keyword: undefined,
  companyTypeId: undefined,
  companyStatus: undefined
});

const contractAmountMap = ref({});

const partyDialog = reactive({ visible: false, title: '', loading: false });
const partyFormRef = ref();
const partyForm = reactive({
  id: undefined,
  companyName: undefined,
  companyCode: undefined,
  companyTypeId: undefined,
  companyStatus: 1,
  contactPerson: undefined,
  contactPhone: undefined,
  email: undefined,
  registerAddress: undefined,
  businessScope: undefined,
  remark: undefined
});

/** 仅校验11位手机号 */
const contactPhonePattern = /^1[3-9]\d{9}$/;
/** 非空时校验常见邮箱形态（与后端 @Email 语义一致） */
const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

const partyRules = {
  companyName: [{ required: true, message: '请输入企业名称', trigger: 'blur' }],
  companyCode: [{ required: true, message: '请输入企业代码', trigger: 'blur' }],
  companyTypeId: [{ required: true, message: '请选择企业类型', trigger: 'change' }],
  companyStatus: [{ required: true, message: '请选择企业状态', trigger: 'change' }],
  contactPerson: [{ required: true, message: '请输入联系人', trigger: 'blur' }],
  contactPhone: [
    {
      validator: (_rule, value, callback) => {
        const v = value != null ? String(value).trim() : '';
        if (!v) {
          callback(new Error('请输入联系电话'));
          return;
        }
        if (!contactPhonePattern.test(v)) {
          callback(new Error('请输入正确的手机号'));
          return;
        }
        callback();
      },
      trigger: 'blur'
    }
  ],
  email: [
    {
      validator: (_rule, value, callback) => {
        const v = value != null ? String(value).trim() : '';
        if (!v) {
          callback();
          return;
        }
        if (!emailPattern.test(v)) {
          callback(new Error('请输入正确的电子邮箱'));
          return;
        }
        callback();
      },
      trigger: 'blur'
    }
  ]
};

const detail = reactive({ visible: false, row: null, tab: 'base' });
const detailTitle = computed(() => (detail.row ? `${detail.row.companyName} - 详情` : ''));

const qualLoading = ref(false);
const qualList = ref([]);
const qualDialog = reactive({ visible: false, title: '', loading: false });
const qualFormRef = ref();
const qualForm = reactive({
  id: undefined,
  relatedPartyId: undefined,
  qualificationName: undefined,
  certificateNumber: undefined,
  qualificationTypeId: undefined,
  issuingAuthority: undefined,
  issueDate: undefined,
  validityMode: 1,
  expiryDate: undefined,
  attachmentOssId: undefined,
  remark: undefined
});

const qualRules = {
  qualificationName: [{ required: true, message: '请输入资质名称', trigger: 'blur' }],
  certificateNumber: [{ required: true, message: '请输入证书编号', trigger: 'blur' }],
  qualificationTypeId: [{ required: true, message: '请选择资质类型', trigger: 'change' }],
  issuingAuthority: [{ required: true, message: '请输入颁发机构', trigger: 'blur' }],
  issueDate: [{ required: true, message: '请选择颁发日期', trigger: 'change' }],
  validityMode: [{ required: true, message: '请选择有效期方式', trigger: 'change' }],
  expiryDate: [
    {
      validator: (_r, v, cb) => {
        if (qualForm.validityMode === 1 && !v) cb(new Error('请选择有效期'));
        else cb();
      },
      trigger: 'change'
    }
  ]
};

const contractLoading = ref(false);
const contractList = ref([]);
const projectLoading = ref(false);
const projectList = ref([]);

function formatMoney(v) {
  const n = Number(v);
  if (Number.isNaN(n)) return '0.00';
  return n.toFixed(2);
}

async function loadStats() {
  try {
    const res = await getRelatedPartyStats();
    stats.value = res.data || {};
  } catch {
    stats.value = {};
  }
}

async function loadContractAmounts(rows) {
  const map = { ...contractAmountMap.value };
  for (const row of rows || []) {
    try {
      const res = await listRelatedPartyContracts(row.id, { pageNum: 1, pageSize: 500 });
      const sum = (res.rows || []).reduce((s, c) => s + (Number(c.contractAmount) || 0), 0);
      map[row.id] = sum;
    } catch {
      map[row.id] = 0;
    }
  }
  contractAmountMap.value = map;
}

async function getList() {
  loading.value = true;
  try {
    const res = await listRelatedParty(queryParams);
    relatedPartyList.value = res.rows || [];
    total.value = res.total || 0;
    await loadContractAmounts(relatedPartyList.value);
  } finally {
    loading.value = false;
  }
}

function handleQuery() {
  queryParams.pageNum = 1;
  getList();
}

function resetQuery() {
  queryParams.keyword = undefined;
  queryParams.companyTypeId = undefined;
  queryParams.companyStatus = undefined;
  handleQuery();
}

function setTypeFilter(type) {
  queryParams.companyTypeId = type;
  handleQuery();
}

function resetPartyForm() {
  Object.assign(partyForm, {
    id: undefined,
    companyName: undefined,
    companyCode: undefined,
    companyTypeId: undefined,
    companyStatus: 1,
    contactPerson: undefined,
    contactPhone: undefined,
    email: undefined,
    registerAddress: undefined,
    businessScope: undefined,
    remark: undefined
  });
  partyFormRef.value?.resetFields?.();
}

function openPartyForm(row) {
  resetPartyForm();
  if (row?.id) {
    partyDialog.title = '编辑相关方信息';
    Object.assign(partyForm, row);
    partyForm.companyTypeId = row.companyTypeId != null ? Number(row.companyTypeId) : undefined;
    partyForm.companyStatus = row.companyStatus != null ? Number(row.companyStatus) : 1;
  } else {
    partyDialog.title = '新增相关方信息';
  }
  partyDialog.visible = true;
}

async function submitPartyForm() {
  await partyFormRef.value?.validate?.();
  if (partyForm.contactPhone != null) {
    partyForm.contactPhone = String(partyForm.contactPhone).trim();
  }
  if (partyForm.email != null) {
    const e = String(partyForm.email).trim();
    partyForm.email = e.length ? e : undefined;
  }
  partyDialog.loading = true;
  try {
    if (partyForm.id) {
      await updateRelatedParty(partyForm);
      proxy?.$modal?.msgSuccess?.('修改成功');
    } else {
      await addRelatedParty(partyForm);
      proxy?.$modal?.msgSuccess?.('新增成功');
    }
    partyDialog.visible = false;
    await loadStats();
    await getList();
  } finally {
    partyDialog.loading = false;
  }
}

async function handleDelete(row) {
  await proxy?.$modal?.confirm?.('是否确认删除该相关方？');
  await delRelatedParty(row.id);
  proxy?.$modal?.msgSuccess?.('删除成功');
  await loadStats();
  await getList();
}

async function openDetail(row) {
  detail.visible = true;
  detail.tab = 'base';
  const res = await getRelatedParty(row.id);
  detail.row = res.data;
  loadQualList();
  loadContractTab();
  loadProjectTab();
}

function onDetailClosed() {
  detail.row = null;
}

async function loadQualList() {
  if (!detail.row?.id) return;
  qualLoading.value = true;
  try {
    const res = await listQualification({ relatedPartyId: detail.row.id, pageNum: 1, pageSize: 500 });
    qualList.value = res.rows || [];
  } finally {
    qualLoading.value = false;
  }
}

async function loadContractTab() {
  if (!detail.row?.id) return;
  contractLoading.value = true;
  try {
    const res = await listRelatedPartyContracts(detail.row.id, { pageNum: 1, pageSize: 200 });
    contractList.value = res.rows || [];
  } finally {
    contractLoading.value = false;
  }
}

async function loadProjectTab() {
  if (!detail.row?.id) return;
  projectLoading.value = true;
  try {
    const res = await listRelatedPartyProjects(detail.row.id, { pageNum: 1, pageSize: 200 });
    projectList.value = res.rows || [];
  } finally {
    projectLoading.value = false;
  }
}

watch(
  () => detail.tab,
  (t) => {
    if (!detail.visible || !detail.row) return;
    if (t === 'qual') loadQualList();
    if (t === 'contract') loadContractTab();
    if (t === 'project') loadProjectTab();
  }
);

function resetQualForm() {
  Object.assign(qualForm, {
    id: undefined,
    relatedPartyId: detail.row?.id,
    qualificationName: undefined,
    certificateNumber: undefined,
    qualificationTypeId: undefined,
    issuingAuthority: undefined,
    issueDate: undefined,
    validityMode: 1,
    expiryDate: undefined,
    attachmentOssId: undefined,
    remark: undefined
  });
  qualFormRef.value?.resetFields?.();
}

function openQualForm(row) {
  resetQualForm();
  qualForm.relatedPartyId = detail.row?.id;
  if (row?.id) {
    qualDialog.title = '编辑资质证书';
    Object.assign(qualForm, row);
    qualForm.qualificationTypeId = row.qualificationTypeId != null ? Number(row.qualificationTypeId) : undefined;
    qualForm.validityMode = row.validityMode != null ? Number(row.validityMode) : 1;
  } else {
    qualDialog.title = '新增资质证书';
  }
  qualDialog.visible = true;
}

async function submitQualForm() {
  await qualFormRef.value?.validate?.();
  qualDialog.loading = true;
  try {
    if (qualForm.id) {
      await updateQualification(qualForm);
      proxy?.$modal?.msgSuccess?.('保存成功');
    } else {
      await addQualification(qualForm);
      proxy?.$modal?.msgSuccess?.('新增成功');
    }
    qualDialog.visible = false;
    await loadQualList();
  } finally {
    qualDialog.loading = false;
  }
}

async function handleQualDelete(row) {
  await proxy?.$modal?.confirm?.('是否确认删除该资质证书？');
  await delQualification(row.id);
  proxy?.$modal?.msgSuccess?.('删除成功');
  await loadQualList();
}

onMounted(async () => {
  await loadStats();
  await getList();
});
</script>

<style scoped>
.stat-card {
  cursor: pointer;
  transition: transform 0.15s ease;
}
.stat-card:hover {
  transform: translateY(-2px);
}
.stat-value {
  font-size: 28px;
  font-weight: 600;
  color: var(--el-color-primary);
}
.stat-title {
  font-size: 15px;
  margin-top: 4px;
}
.party-card {
  min-height: 220px;
}
.line-clamp-2 {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

/* 新增/编辑相关方弹窗布局 */
.party-form-dialog :deep(.el-dialog__header) {
  margin-right: 0;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--el-border-color-lighter);
}
.party-form-dialog :deep(.el-dialog__body) {
  padding: 16px 20px 8px;
  max-height: min(78vh, 720px);
  overflow-y: auto;
}
.party-form-dialog :deep(.el-dialog__footer) {
  padding-top: 8px;
  border-top: 1px solid var(--el-border-color-lighter);
}
.party-form__section {
  margin-bottom: 18px;
  padding: 4px 0 0;
}
.party-form__section--last {
  margin-bottom: 0;
}
.party-form__section-title {
  margin: 0 0 18px;
  padding-bottom: 12px;
  border-bottom: 1px dashed var(--el-border-color-lighter);
  font-size: 18px;
  font-weight: 600;
  color: var(--el-color-primary);
}
.party-form :deep(.el-form-item) {
  margin-bottom: 18px;
}
.party-form__item-block :deep(.el-form-item__label) {
  align-items: flex-start;
  line-height: 32px;
}
.party-form__item-block :deep(.el-textarea__inner) {
  min-height: auto;
}
.party-detail-dialog :deep(.el-dialog__body) {
  max-height: min(78vh, 760px);
  overflow-y: auto;
  padding-top: 12px;
}
.detail-base {
  padding: 2px 2px 0;
}
.detail-section {
  margin-bottom: 16px;
  border: 1px solid var(--el-border-color-lighter);
  border-radius: 8px;
  padding: 12px 14px;
  background: var(--el-fill-color-blank);
}
.detail-section--last {
  margin-bottom: 0;
}
.detail-section__title {
  font-size: 15px;
  font-weight: 600;
  color: var(--el-color-primary);
  margin-bottom: 12px;
  padding-bottom: 8px;
  border-bottom: 1px dashed var(--el-border-color-lighter);
}
.detail-item {
  display: flex;
  align-items: flex-start;
  gap: 8px;
  line-height: 22px;
  margin-bottom: 8px;
}
.detail-item__label {
  min-width: 68px;
  color: var(--el-text-color-secondary);
}
.detail-item__value {
  flex: 1;
  color: var(--el-text-color-primary);
  word-break: break-word;
}
</style>
