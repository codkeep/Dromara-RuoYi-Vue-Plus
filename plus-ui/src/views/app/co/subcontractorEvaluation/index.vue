<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="分包商名称" prop="subcontractorName">
              <el-input v-model="queryParams.subcontractorName" placeholder="请输入分包商名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="合同ID" prop="contractId">
              <el-input v-model="queryParams.contractId" placeholder="请输入合同ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="质量评分" prop="qualityScore">
              <el-input v-model="queryParams.qualityScore" placeholder="请输入质量评分" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="安全评分" prop="safetyScore">
              <el-input v-model="queryParams.safetyScore" placeholder="请输入安全评分" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="工期评分" prop="scheduleScore">
              <el-input v-model="queryParams.scheduleScore" placeholder="请输入工期评分" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="综合评分" prop="totalScore">
              <el-input v-model="queryParams.totalScore" placeholder="请输入综合评分" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="评价等级，如优、良、中、差" prop="evaluationLevel">
              <el-input v-model="queryParams.evaluationLevel" placeholder="请输入评价等级，如优、良、中、差" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="评价人ID" prop="evaluatorUserId">
              <el-input v-model="queryParams.evaluatorUserId" placeholder="请输入评价人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="评价时间" prop="evaluationTime">
              <el-date-picker clearable
                v-model="queryParams.evaluationTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择评价时间"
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['co:subcontractorEvaluation:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['co:subcontractorEvaluation:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['co:subcontractorEvaluation:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['co:subcontractorEvaluation:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="subcontractorEvaluationList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="分包商名称" align="center" prop="subcontractorName" />
        <el-table-column label="合同ID" align="center" prop="contractId" />
        <el-table-column label="质量评分" align="center" prop="qualityScore" />
        <el-table-column label="安全评分" align="center" prop="safetyScore" />
        <el-table-column label="工期评分" align="center" prop="scheduleScore" />
        <el-table-column label="综合评分" align="center" prop="totalScore" />
        <el-table-column label="评价等级，如优、良、中、差" align="center" prop="evaluationLevel" />
        <el-table-column label="评价内容" align="center" prop="evaluationContent" />
        <el-table-column label="评价人ID" align="center" prop="evaluatorUserId" />
        <el-table-column label="评价时间" align="center" prop="evaluationTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.evaluationTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['co:subcontractorEvaluation:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['co:subcontractorEvaluation:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改分包商综合评价对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="subcontractorEvaluationFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="分包商名称" prop="subcontractorName">
          <el-input v-model="form.subcontractorName" placeholder="请输入分包商名称" />
        </el-form-item>
        <el-form-item label="合同ID" prop="contractId">
          <el-input v-model="form.contractId" placeholder="请输入合同ID" />
        </el-form-item>
        <el-form-item label="质量评分" prop="qualityScore">
          <el-input v-model="form.qualityScore" placeholder="请输入质量评分" />
        </el-form-item>
        <el-form-item label="安全评分" prop="safetyScore">
          <el-input v-model="form.safetyScore" placeholder="请输入安全评分" />
        </el-form-item>
        <el-form-item label="工期评分" prop="scheduleScore">
          <el-input v-model="form.scheduleScore" placeholder="请输入工期评分" />
        </el-form-item>
        <el-form-item label="综合评分" prop="totalScore">
          <el-input v-model="form.totalScore" placeholder="请输入综合评分" />
        </el-form-item>
        <el-form-item label="评价等级，如优、良、中、差" prop="evaluationLevel">
          <el-input v-model="form.evaluationLevel" placeholder="请输入评价等级，如优、良、中、差" />
        </el-form-item>
        <el-form-item label="评价内容">
          <editor v-model="form.evaluationContent" :min-height="192"/>
        </el-form-item>
        <el-form-item label="评价人ID" prop="evaluatorUserId">
          <el-input v-model="form.evaluatorUserId" placeholder="请输入评价人ID" />
        </el-form-item>
        <el-form-item label="评价时间" prop="evaluationTime">
          <el-date-picker clearable
            v-model="form.evaluationTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择评价时间">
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

<script setup name="SubcontractorEvaluation" lang="ts">
import { listSubcontractorEvaluation, getSubcontractorEvaluation, delSubcontractorEvaluation, addSubcontractorEvaluation, updateSubcontractorEvaluation } from '@/api/co/subcontractorEvaluation';
import { SubcontractorEvaluationVO, SubcontractorEvaluationQuery, SubcontractorEvaluationForm } from '@/api/co/subcontractorEvaluation/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const subcontractorEvaluationList = ref<SubcontractorEvaluationVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const subcontractorEvaluationFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: SubcontractorEvaluationForm = {
  id: undefined,
  subcontractorName: undefined,
  contractId: undefined,
  qualityScore: undefined,
  safetyScore: undefined,
  scheduleScore: undefined,
  totalScore: undefined,
  evaluationLevel: undefined,
  evaluationContent: undefined,
  evaluatorUserId: undefined,
  evaluationTime: undefined,
  remark: undefined,
}
const data = reactive<PageData<SubcontractorEvaluationForm, SubcontractorEvaluationQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    subcontractorName: undefined,
    contractId: undefined,
    qualityScore: undefined,
    safetyScore: undefined,
    scheduleScore: undefined,
    totalScore: undefined,
    evaluationLevel: undefined,
    evaluationContent: undefined,
    evaluatorUserId: undefined,
    evaluationTime: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    subcontractorName: [
      { required: true, message: "分包商名称不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询分包商综合评价列表 */
const getList = async () => {
  loading.value = true;
  const res = await listSubcontractorEvaluation(queryParams.value);
  subcontractorEvaluationList.value = res.rows;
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
  subcontractorEvaluationFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: SubcontractorEvaluationVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加分包商综合评价";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: SubcontractorEvaluationVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getSubcontractorEvaluation(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改分包商综合评价";
}

/** 提交按钮 */
const submitForm = () => {
  subcontractorEvaluationFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateSubcontractorEvaluation(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addSubcontractorEvaluation(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: SubcontractorEvaluationVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除分包商综合评价编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delSubcontractorEvaluation(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('co/subcontractorEvaluation/export', {
    ...queryParams.value
  }, `subcontractorEvaluation_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
