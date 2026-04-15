<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="queryParams.projectName" placeholder="请输入项目名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="招标方式字典项ID" prop="tenderMethodId">
              <el-input v-model="queryParams.tenderMethodId" placeholder="请输入招标方式字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="附件数量" prop="attachmentCount">
              <el-input v-model="queryParams.attachmentCount" placeholder="请输入附件数量" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="开标时间" prop="bidOpenTime">
              <el-date-picker clearable
                v-model="queryParams.bidOpenTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择开标时间"
              />
            </el-form-item>
            <el-form-item label="投标开始时间" prop="bidStartTime">
              <el-date-picker clearable
                v-model="queryParams.bidStartTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择投标开始时间"
              />
            </el-form-item>
            <el-form-item label="投标结束时间" prop="bidEndTime">
              <el-date-picker clearable
                v-model="queryParams.bidEndTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择投标结束时间"
              />
            </el-form-item>
            <el-form-item label="招标要求" prop="tenderRequirement">
              <el-input v-model="queryParams.tenderRequirement" placeholder="请输入招标要求" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="中标供应商ID" prop="winningSupplierId">
              <el-input v-model="queryParams.winningSupplierId" placeholder="请输入中标供应商ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="中标价格" prop="winningPrice">
              <el-input v-model="queryParams.winningPrice" placeholder="请输入中标价格" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['co:tender:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['co:tender:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['co:tender:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['co:tender:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="tenderList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="项目名称" align="center" prop="projectName" />
        <el-table-column label="招标方式字典项ID" align="center" prop="tenderMethodId" />
        <el-table-column label="附件数量" align="center" prop="attachmentCount" />
        <el-table-column label="开标时间" align="center" prop="bidOpenTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.bidOpenTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="投标开始时间" align="center" prop="bidStartTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.bidStartTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="投标结束时间" align="center" prop="bidEndTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.bidEndTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="招标要求" align="center" prop="tenderRequirement" />
        <el-table-column label="中标供应商ID" align="center" prop="winningSupplierId" />
        <el-table-column label="中标价格" align="center" prop="winningPrice" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['co:tender:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['co:tender:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改招标主对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="tenderFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="项目名称" prop="projectName">
          <el-input v-model="form.projectName" placeholder="请输入项目名称" />
        </el-form-item>
        <el-form-item label="招标方式字典项ID" prop="tenderMethodId">
          <el-input v-model="form.tenderMethodId" placeholder="请输入招标方式字典项ID" />
        </el-form-item>
        <el-form-item label="附件数量" prop="attachmentCount">
          <el-input v-model="form.attachmentCount" placeholder="请输入附件数量" />
        </el-form-item>
        <el-form-item label="开标时间" prop="bidOpenTime">
          <el-date-picker clearable
            v-model="form.bidOpenTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择开标时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="投标开始时间" prop="bidStartTime">
          <el-date-picker clearable
            v-model="form.bidStartTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择投标开始时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="投标结束时间" prop="bidEndTime">
          <el-date-picker clearable
            v-model="form.bidEndTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择投标结束时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="招标要求" prop="tenderRequirement">
            <el-input v-model="form.tenderRequirement" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="中标供应商ID" prop="winningSupplierId">
          <el-input v-model="form.winningSupplierId" placeholder="请输入中标供应商ID" />
        </el-form-item>
        <el-form-item label="中标价格" prop="winningPrice">
          <el-input v-model="form.winningPrice" placeholder="请输入中标价格" />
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

<script setup name="Tender" lang="ts">
import { listTender, getTender, delTender, addTender, updateTender } from '@/api/app/co/tender';
import { TenderVO, TenderQuery, TenderForm } from '@/api/app/co/tender/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const tenderList = ref<TenderVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const tenderFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: TenderForm = {
  id: undefined,
  projectName: undefined,
  tenderMethodId: undefined,
  attachmentCount: undefined,
  bidOpenTime: undefined,
  bidStartTime: undefined,
  bidEndTime: undefined,
  tenderRequirement: undefined,
  winningSupplierId: undefined,
  winningPrice: undefined,
  remark: undefined,
}
const data = reactive<PageData<TenderForm, TenderQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    projectName: undefined,
    tenderMethodId: undefined,
    attachmentCount: undefined,
    bidOpenTime: undefined,
    bidStartTime: undefined,
    bidEndTime: undefined,
    tenderRequirement: undefined,
    winningSupplierId: undefined,
    winningPrice: undefined,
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

/** 查询招标主列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTender(queryParams.value);
  tenderList.value = res.rows;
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
  tenderFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: TenderVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加招标主";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: TenderVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getTender(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改招标主";
}

/** 提交按钮 */
const submitForm = () => {
  tenderFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateTender(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addTender(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: TenderVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除招标主编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delTender(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('co/tender/export', {
    ...queryParams.value
  }, `tender_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
