<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="合同ID" prop="contractId">
              <el-input v-model="queryParams.contractId" placeholder="请输入合同ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="实际日期" prop="actualDate">
              <el-date-picker clearable
                v-model="queryParams.actualDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择实际日期"
              />
            </el-form-item>
            <el-form-item label="实际金额(元)" prop="actualAmount">
              <el-input v-model="queryParams.actualAmount" placeholder="请输入实际金额(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="收/付款方式字典项ID" prop="paymentMethodId">
              <el-input v-model="queryParams.paymentMethodId" placeholder="请输入收/付款方式字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="凭证号" prop="voucherNo">
              <el-input v-model="queryParams.voucherNo" placeholder="请输入凭证号" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['co:contractPaymentRecord:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['co:contractPaymentRecord:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['co:contractPaymentRecord:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['co:contractPaymentRecord:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="contractPaymentRecordList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="合同ID" align="center" prop="contractId" />
        <el-table-column label="记录类型 1:收款 2:付款" align="center" prop="recordType" />
        <el-table-column label="实际日期" align="center" prop="actualDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.actualDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="实际金额(元)" align="center" prop="actualAmount" />
        <el-table-column label="收/付款方式字典项ID" align="center" prop="paymentMethodId" />
        <el-table-column label="凭证号" align="center" prop="voucherNo" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['co:contractPaymentRecord:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['co:contractPaymentRecord:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改合同收付款记录对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="contractPaymentRecordFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="合同ID" prop="contractId">
          <el-input v-model="form.contractId" placeholder="请输入合同ID" />
        </el-form-item>
        <el-form-item label="实际日期" prop="actualDate">
          <el-date-picker clearable
            v-model="form.actualDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择实际日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="实际金额(元)" prop="actualAmount">
          <el-input v-model="form.actualAmount" placeholder="请输入实际金额(元)" />
        </el-form-item>
        <el-form-item label="收/付款方式字典项ID" prop="paymentMethodId">
          <el-input v-model="form.paymentMethodId" placeholder="请输入收/付款方式字典项ID" />
        </el-form-item>
        <el-form-item label="凭证号" prop="voucherNo">
          <el-input v-model="form.voucherNo" placeholder="请输入凭证号" />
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

<script setup name="ContractPaymentRecord" lang="ts">
import { listContractPaymentRecord, getContractPaymentRecord, delContractPaymentRecord, addContractPaymentRecord, updateContractPaymentRecord } from '@/api/co/contractPaymentRecord';
import { ContractPaymentRecordVO, ContractPaymentRecordQuery, ContractPaymentRecordForm } from '@/api/co/contractPaymentRecord/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const contractPaymentRecordList = ref<ContractPaymentRecordVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const contractPaymentRecordFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: ContractPaymentRecordForm = {
  id: undefined,
  contractId: undefined,
  recordType: undefined,
  actualDate: undefined,
  actualAmount: undefined,
  paymentMethodId: undefined,
  voucherNo: undefined,
  remark: undefined,
}
const data = reactive<PageData<ContractPaymentRecordForm, ContractPaymentRecordQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    contractId: undefined,
    recordType: undefined,
    actualDate: undefined,
    actualAmount: undefined,
    paymentMethodId: undefined,
    voucherNo: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    contractId: [
      { required: true, message: "合同ID不能为空", trigger: "blur" }
    ],
    recordType: [
      { required: true, message: "记录类型 1:收款 2:付款不能为空", trigger: "change" }
    ],
    actualDate: [
      { required: true, message: "实际日期不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询合同收付款记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listContractPaymentRecord(queryParams.value);
  contractPaymentRecordList.value = res.rows;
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
  contractPaymentRecordFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: ContractPaymentRecordVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加合同收付款记录";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: ContractPaymentRecordVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getContractPaymentRecord(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改合同收付款记录";
}

/** 提交按钮 */
const submitForm = () => {
  contractPaymentRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateContractPaymentRecord(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addContractPaymentRecord(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: ContractPaymentRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除合同收付款记录编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delContractPaymentRecord(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('co/contractPaymentRecord/export', {
    ...queryParams.value
  }, `contractPaymentRecord_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
