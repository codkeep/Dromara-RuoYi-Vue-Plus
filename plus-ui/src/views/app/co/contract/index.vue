<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="合同类型 1:公司合同 2:分包合同" prop="contractCategory">
              <el-input v-model="queryParams.contractCategory" placeholder="请输入合同类型 1:公司合同 2:分包合同" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="合同名称" prop="contractName">
              <el-input v-model="queryParams.contractName" placeholder="请输入合同名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="合同编号" prop="contractCode">
              <el-input v-model="queryParams.contractCode" placeholder="请输入合同编号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="相关项目ID" prop="projectId">
              <el-input v-model="queryParams.projectId" placeholder="请输入相关项目ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="结算id" prop="settlementId">
              <el-input v-model="queryParams.settlementId" placeholder="请输入结算id" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="合同类别字典项ID" prop="contractTypeId">
              <el-input v-model="queryParams.contractTypeId" placeholder="请输入合同类别字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="合同总额(元)" prop="contractAmount">
              <el-input v-model="queryParams.contractAmount" placeholder="请输入合同总额(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="履约保证金(元)" prop="performanceBondAmount">
              <el-input v-model="queryParams.performanceBondAmount" placeholder="请输入履约保证金(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="尾款金额(元)" prop="tailAmount">
              <el-input v-model="queryParams.tailAmount" placeholder="请输入尾款金额(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="尾款比例(%)" prop="tailRatio">
              <el-input v-model="queryParams.tailRatio" placeholder="请输入尾款比例(%)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="业主单位ID" prop="ownerPartyId">
              <el-input v-model="queryParams.ownerPartyId" placeholder="请输入业主单位ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="业主联系人" prop="ownerContactPerson">
              <el-input v-model="queryParams.ownerContactPerson" placeholder="请输入业主联系人" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="业主联系电话" prop="ownerContactPhone">
              <el-input v-model="queryParams.ownerContactPhone" placeholder="请输入业主联系电话" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="乙方单位ID" prop="partyBId">
              <el-input v-model="queryParams.partyBId" placeholder="请输入乙方单位ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="项目资质单位ID" prop="qualificationPartyId">
              <el-input v-model="queryParams.qualificationPartyId" placeholder="请输入项目资质单位ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="项目负责人ID" prop="projectManagerId">
              <el-input v-model="queryParams.projectManagerId" placeholder="请输入项目负责人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="签订日期" prop="signDate">
              <el-date-picker clearable
                v-model="queryParams.signDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择签订日期"
              />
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
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['co:contract:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['co:contract:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['co:contract:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['co:contract:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="contractList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="合同类型 1:公司合同 2:分包合同" align="center" prop="contractCategory" />
        <el-table-column label="合同名称" align="center" prop="contractName" />
        <el-table-column label="合同编号" align="center" prop="contractCode" />
        <el-table-column label="相关项目ID" align="center" prop="projectId" />
        <el-table-column label="结算id" align="center" prop="settlementId" />
        <el-table-column label="合同类别字典项ID" align="center" prop="contractTypeId" />
        <el-table-column label="合同总额(元)" align="center" prop="contractAmount" />
        <el-table-column label="履约保证金(元)" align="center" prop="performanceBondAmount" />
        <el-table-column label="尾款金额(元)" align="center" prop="tailAmount" />
        <el-table-column label="尾款比例(%)" align="center" prop="tailRatio" />
        <el-table-column label="业主单位ID" align="center" prop="ownerPartyId" />
        <el-table-column label="业主联系人" align="center" prop="ownerContactPerson" />
        <el-table-column label="业主联系电话" align="center" prop="ownerContactPhone" />
        <el-table-column label="乙方单位ID" align="center" prop="partyBId" />
        <el-table-column label="项目资质单位ID" align="center" prop="qualificationPartyId" />
        <el-table-column label="项目负责人ID" align="center" prop="projectManagerId" />
        <el-table-column label="签订日期" align="center" prop="signDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.signDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['co:contract:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['co:contract:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改公司合同对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="contractFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="合同类型 1:公司合同 2:分包合同" prop="contractCategory">
          <el-input v-model="form.contractCategory" placeholder="请输入合同类型 1:公司合同 2:分包合同" />
        </el-form-item>
        <el-form-item label="合同名称" prop="contractName">
          <el-input v-model="form.contractName" placeholder="请输入合同名称" />
        </el-form-item>
        <el-form-item label="合同编号" prop="contractCode">
          <el-input v-model="form.contractCode" placeholder="请输入合同编号" />
        </el-form-item>
        <el-form-item label="相关项目ID" prop="projectId">
          <el-input v-model="form.projectId" placeholder="请输入相关项目ID" />
        </el-form-item>
        <el-form-item label="结算id" prop="settlementId">
          <el-input v-model="form.settlementId" placeholder="请输入结算id" />
        </el-form-item>
        <el-form-item label="合同类别字典项ID" prop="contractTypeId">
          <el-input v-model="form.contractTypeId" placeholder="请输入合同类别字典项ID" />
        </el-form-item>
        <el-form-item label="合同总额(元)" prop="contractAmount">
          <el-input v-model="form.contractAmount" placeholder="请输入合同总额(元)" />
        </el-form-item>
        <el-form-item label="履约保证金(元)" prop="performanceBondAmount">
          <el-input v-model="form.performanceBondAmount" placeholder="请输入履约保证金(元)" />
        </el-form-item>
        <el-form-item label="尾款金额(元)" prop="tailAmount">
          <el-input v-model="form.tailAmount" placeholder="请输入尾款金额(元)" />
        </el-form-item>
        <el-form-item label="尾款比例(%)" prop="tailRatio">
          <el-input v-model="form.tailRatio" placeholder="请输入尾款比例(%)" />
        </el-form-item>
        <el-form-item label="业主单位ID" prop="ownerPartyId">
          <el-input v-model="form.ownerPartyId" placeholder="请输入业主单位ID" />
        </el-form-item>
        <el-form-item label="业主联系人" prop="ownerContactPerson">
          <el-input v-model="form.ownerContactPerson" placeholder="请输入业主联系人" />
        </el-form-item>
        <el-form-item label="业主联系电话" prop="ownerContactPhone">
          <el-input v-model="form.ownerContactPhone" placeholder="请输入业主联系电话" />
        </el-form-item>
        <el-form-item label="乙方单位ID" prop="partyBId">
          <el-input v-model="form.partyBId" placeholder="请输入乙方单位ID" />
        </el-form-item>
        <el-form-item label="项目资质单位ID" prop="qualificationPartyId">
          <el-input v-model="form.qualificationPartyId" placeholder="请输入项目资质单位ID" />
        </el-form-item>
        <el-form-item label="项目负责人ID" prop="projectManagerId">
          <el-input v-model="form.projectManagerId" placeholder="请输入项目负责人ID" />
        </el-form-item>
        <el-form-item label="签订日期" prop="signDate">
          <el-date-picker clearable
            v-model="form.signDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择签订日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
            <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Contract" lang="ts">
import { listContract, getContract, delContract, addContract, updateContract } from '@/api/app/co/contract';
import { ContractVO, ContractQuery, ContractForm } from '@/api/app/co/contract/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const contractList = ref<ContractVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const contractFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: ContractForm = {
  id: undefined,
  contractCategory: undefined,
  contractName: undefined,
  contractCode: undefined,
  projectId: undefined,
  settlementId: undefined,
  contractTypeId: undefined,
  contractAmount: undefined,
  performanceBondAmount: undefined,
  tailAmount: undefined,
  tailRatio: undefined,
  ownerPartyId: undefined,
  ownerContactPerson: undefined,
  ownerContactPhone: undefined,
  partyBId: undefined,
  qualificationPartyId: undefined,
  projectManagerId: undefined,
  signDate: undefined,
  remark: undefined,
}
const data = reactive<PageData<ContractForm, ContractQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    contractCategory: undefined,
    contractName: undefined,
    contractCode: undefined,
    projectId: undefined,
    settlementId: undefined,
    contractTypeId: undefined,
    contractAmount: undefined,
    performanceBondAmount: undefined,
    tailAmount: undefined,
    tailRatio: undefined,
    ownerPartyId: undefined,
    ownerContactPerson: undefined,
    ownerContactPhone: undefined,
    partyBId: undefined,
    qualificationPartyId: undefined,
    projectManagerId: undefined,
    signDate: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    contractCategory: [
      { required: true, message: "合同类型 1:公司合同 2:分包合同不能为空", trigger: "blur" }
    ],
    contractName: [
      { required: true, message: "合同名称不能为空", trigger: "blur" }
    ],
    contractCode: [
      { required: true, message: "合同编号不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询公司合同列表 */
const getList = async () => {
  loading.value = true;
  const res = await listContract(queryParams.value);
  contractList.value = res.rows;
  total.value = res.total;
  loading.value = false;
}

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
}

/** 表单重置 */
const reset = () => {
  form.value = {...initFormData};
  contractFormRef.value?.resetFields();
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
}

/** 多选框选中数据 */
const handleSelectionChange = (selection: ContractVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加公司合同";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: ContractVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getContract(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改公司合同";
}

/** 提交按钮 */
const submitForm = () => {
  contractFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateContract(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addContract(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: ContractVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除公司合同编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delContract(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('co/contract/export', {
    ...queryParams.value
  }, `contract_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
