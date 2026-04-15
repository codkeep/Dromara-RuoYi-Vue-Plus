<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="queryParams.projectName" placeholder="请输入项目名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="项目编号" prop="projectCode">
              <el-input v-model="queryParams.projectCode" placeholder="请输入项目编号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="招标单位" prop="tenderUnit">
              <el-input v-model="queryParams.tenderUnit" placeholder="请输入招标单位" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="招标单位联系人" prop="tenderUnitContactPerson">
              <el-input v-model="queryParams.tenderUnitContactPerson" placeholder="请输入招标单位联系人" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="招标单位联系电话" prop="tenderUnitContactPhone">
              <el-input v-model="queryParams.tenderUnitContactPhone" placeholder="请输入招标单位联系电话" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="招标代理机构" prop="tenderAgency">
              <el-input v-model="queryParams.tenderAgency" placeholder="请输入招标代理机构" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="招标代理联系人" prop="tenderAgencyContactPerson">
              <el-input v-model="queryParams.tenderAgencyContactPerson" placeholder="请输入招标代理联系人" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="招标代理电话" prop="tenderAgencyPhone">
              <el-input v-model="queryParams.tenderAgencyPhone" placeholder="请输入招标代理电话" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="项目负责人ID" prop="projectManagerId">
              <el-input v-model="queryParams.projectManagerId" placeholder="请输入项目负责人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="项目描述" prop="projectDesc">
              <el-input v-model="queryParams.projectDesc" placeholder="请输入项目描述" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="报名截止时间" prop="registrationDeadline">
              <el-date-picker clearable
                v-model="queryParams.registrationDeadline"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择报名截止时间"
              />
            </el-form-item>
            <el-form-item label="开标日期" prop="bidOpenTime">
              <el-date-picker clearable
                v-model="queryParams.bidOpenTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择开标日期"
              />
            </el-form-item>
            <el-form-item label="报价情况" prop="quoteInfo">
              <el-input v-model="queryParams.quoteInfo" placeholder="请输入报价情况" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="投标状态字典项ID" prop="bidStatusId">
              <el-input v-model="queryParams.bidStatusId" placeholder="请输入投标状态字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="保证金金额" prop="bidBondAmount">
              <el-input v-model="queryParams.bidBondAmount" placeholder="请输入保证金金额" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="保证金形式字典项ID" prop="bidBondFormId">
              <el-input v-model="queryParams.bidBondFormId" placeholder="请输入保证金形式字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="保证金状态字典项ID" prop="bidBondStatusId">
              <el-input v-model="queryParams.bidBondStatusId" placeholder="请输入保证金状态字典项ID" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['co:bid:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['co:bid:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['co:bid:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['co:bid:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="bidList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="项目名称" align="center" prop="projectName" />
        <el-table-column label="项目编号" align="center" prop="projectCode" />
        <el-table-column label="招标单位" align="center" prop="tenderUnit" />
        <el-table-column label="招标单位联系人" align="center" prop="tenderUnitContactPerson" />
        <el-table-column label="招标单位联系电话" align="center" prop="tenderUnitContactPhone" />
        <el-table-column label="招标代理机构" align="center" prop="tenderAgency" />
        <el-table-column label="招标代理联系人" align="center" prop="tenderAgencyContactPerson" />
        <el-table-column label="招标代理电话" align="center" prop="tenderAgencyPhone" />
        <el-table-column label="项目负责人ID" align="center" prop="projectManagerId" />
        <el-table-column label="项目描述" align="center" prop="projectDesc" />
        <el-table-column label="报名截止时间" align="center" prop="registrationDeadline" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.registrationDeadline, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="开标日期" align="center" prop="bidOpenTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.bidOpenTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="报价情况" align="center" prop="quoteInfo" />
        <el-table-column label="投标状态字典项ID" align="center" prop="bidStatusId" />
        <el-table-column label="保证金金额" align="center" prop="bidBondAmount" />
        <el-table-column label="保证金形式字典项ID" align="center" prop="bidBondFormId" />
        <el-table-column label="保证金状态字典项ID" align="center" prop="bidBondStatusId" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['co:bid:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['co:bid:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改投标主对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="bidFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="项目名称" prop="projectName">
          <el-input v-model="form.projectName" placeholder="请输入项目名称" />
        </el-form-item>
        <el-form-item label="项目编号" prop="projectCode">
          <el-input v-model="form.projectCode" placeholder="请输入项目编号" />
        </el-form-item>
        <el-form-item label="招标单位" prop="tenderUnit">
          <el-input v-model="form.tenderUnit" placeholder="请输入招标单位" />
        </el-form-item>
        <el-form-item label="招标单位联系人" prop="tenderUnitContactPerson">
          <el-input v-model="form.tenderUnitContactPerson" placeholder="请输入招标单位联系人" />
        </el-form-item>
        <el-form-item label="招标单位联系电话" prop="tenderUnitContactPhone">
          <el-input v-model="form.tenderUnitContactPhone" placeholder="请输入招标单位联系电话" />
        </el-form-item>
        <el-form-item label="招标代理机构" prop="tenderAgency">
          <el-input v-model="form.tenderAgency" placeholder="请输入招标代理机构" />
        </el-form-item>
        <el-form-item label="招标代理联系人" prop="tenderAgencyContactPerson">
          <el-input v-model="form.tenderAgencyContactPerson" placeholder="请输入招标代理联系人" />
        </el-form-item>
        <el-form-item label="招标代理电话" prop="tenderAgencyPhone">
          <el-input v-model="form.tenderAgencyPhone" placeholder="请输入招标代理电话" />
        </el-form-item>
        <el-form-item label="项目负责人ID" prop="projectManagerId">
          <el-input v-model="form.projectManagerId" placeholder="请输入项目负责人ID" />
        </el-form-item>
        <el-form-item label="项目描述" prop="projectDesc">
            <el-input v-model="form.projectDesc" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="报名截止时间" prop="registrationDeadline">
          <el-date-picker clearable
            v-model="form.registrationDeadline"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择报名截止时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="开标日期" prop="bidOpenTime">
          <el-date-picker clearable
            v-model="form.bidOpenTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择开标日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="报价情况" prop="quoteInfo">
          <el-input v-model="form.quoteInfo" placeholder="请输入报价情况" />
        </el-form-item>
        <el-form-item label="投标状态字典项ID" prop="bidStatusId">
          <el-input v-model="form.bidStatusId" placeholder="请输入投标状态字典项ID" />
        </el-form-item>
        <el-form-item label="保证金金额" prop="bidBondAmount">
          <el-input v-model="form.bidBondAmount" placeholder="请输入保证金金额" />
        </el-form-item>
        <el-form-item label="保证金形式字典项ID" prop="bidBondFormId">
          <el-input v-model="form.bidBondFormId" placeholder="请输入保证金形式字典项ID" />
        </el-form-item>
        <el-form-item label="保证金状态字典项ID" prop="bidBondStatusId">
          <el-input v-model="form.bidBondStatusId" placeholder="请输入保证金状态字典项ID" />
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

<script setup name="Bid" lang="ts">
import { listBid, getBid, delBid, addBid, updateBid } from '@/api/app/co/bid';
import { BidVO, BidQuery, BidForm } from '@/api/app/co/bid/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const bidList = ref<BidVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const bidFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: BidForm = {
  id: undefined,
  projectName: undefined,
  projectCode: undefined,
  tenderUnit: undefined,
  tenderUnitContactPerson: undefined,
  tenderUnitContactPhone: undefined,
  tenderAgency: undefined,
  tenderAgencyContactPerson: undefined,
  tenderAgencyPhone: undefined,
  projectManagerId: undefined,
  projectDesc: undefined,
  registrationDeadline: undefined,
  bidOpenTime: undefined,
  quoteInfo: undefined,
  bidStatusId: undefined,
  bidBondAmount: undefined,
  bidBondFormId: undefined,
  bidBondStatusId: undefined,
  remark: undefined,
}
const data = reactive<PageData<BidForm, BidQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    projectName: undefined,
    projectCode: undefined,
    tenderUnit: undefined,
    tenderUnitContactPerson: undefined,
    tenderUnitContactPhone: undefined,
    tenderAgency: undefined,
    tenderAgencyContactPerson: undefined,
    tenderAgencyPhone: undefined,
    projectManagerId: undefined,
    projectDesc: undefined,
    registrationDeadline: undefined,
    bidOpenTime: undefined,
    quoteInfo: undefined,
    bidStatusId: undefined,
    bidBondAmount: undefined,
    bidBondFormId: undefined,
    bidBondStatusId: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    projectName: [
      { required: true, message: "项目名称不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询投标主列表 */
const getList = async () => {
  loading.value = true;
  const res = await listBid(queryParams.value);
  bidList.value = res.rows;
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
  bidFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: BidVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加投标主";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: BidVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getBid(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改投标主";
}

/** 提交按钮 */
const submitForm = () => {
  bidFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateBid(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addBid(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: BidVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除投标主编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delBid(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('co/bid/export', {
    ...queryParams.value
  }, `bid_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
