<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="安全任务ID" prop="taskId">
              <el-input v-model="queryParams.taskId" placeholder="请输入安全任务ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="执行人员ID" prop="executorUserId">
              <el-input v-model="queryParams.executorUserId" placeholder="请输入执行人员ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="执行时间" prop="executeTime">
              <el-date-picker clearable
                v-model="queryParams.executeTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择执行时间"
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['safe:taskExecute:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['safe:taskExecute:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['safe:taskExecute:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['safe:taskExecute:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="taskExecuteList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="安全任务ID" align="center" prop="taskId" />
        <el-table-column label="执行人员ID" align="center" prop="executorUserId" />
        <el-table-column label="执行时间" align="center" prop="executeTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.executeTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="执行内容" align="center" prop="executeContent" />
        <el-table-column label="记录状态 1:已执行 2:已提交 3:已作废" align="center" prop="recordStatus" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['safe:taskExecute:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['safe:taskExecute:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改安全任务执行记录对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="taskExecuteFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="安全任务ID" prop="taskId">
          <el-input v-model="form.taskId" placeholder="请输入安全任务ID" />
        </el-form-item>
        <el-form-item label="执行人员ID" prop="executorUserId">
          <el-input v-model="form.executorUserId" placeholder="请输入执行人员ID" />
        </el-form-item>
        <el-form-item label="执行时间" prop="executeTime">
          <el-date-picker clearable
            v-model="form.executeTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择执行时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="执行内容">
          <editor v-model="form.executeContent" :min-height="192"/>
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

<script setup name="TaskExecute" lang="ts">
import { listTaskExecute, getTaskExecute, delTaskExecute, addTaskExecute, updateTaskExecute } from '@/api/safe/taskExecute';
import { TaskExecuteVO, TaskExecuteQuery, TaskExecuteForm } from '@/api/safe/taskExecute/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const taskExecuteList = ref<TaskExecuteVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const taskExecuteFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: TaskExecuteForm = {
  id: undefined,
  taskId: undefined,
  executorUserId: undefined,
  executeTime: undefined,
  executeContent: undefined,
  recordStatus: undefined,
  remark: undefined,
}
const data = reactive<PageData<TaskExecuteForm, TaskExecuteQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    taskId: undefined,
    executorUserId: undefined,
    executeTime: undefined,
    executeContent: undefined,
    recordStatus: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    taskId: [
      { required: true, message: "安全任务ID不能为空", trigger: "blur" }
    ],
    executeTime: [
      { required: true, message: "执行时间不能为空", trigger: "blur" }
    ],
    recordStatus: [
      { required: true, message: "记录状态 1:已执行 2:已提交 3:已作废不能为空", trigger: "change" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询安全任务执行记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTaskExecute(queryParams.value);
  taskExecuteList.value = res.rows;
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
  taskExecuteFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: TaskExecuteVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加安全任务执行记录";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: TaskExecuteVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getTaskExecute(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改安全任务执行记录";
}

/** 提交按钮 */
const submitForm = () => {
  taskExecuteFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateTaskExecute(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addTaskExecute(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: TaskExecuteVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除安全任务执行记录编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delTaskExecute(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('safe/taskExecute/export', {
    ...queryParams.value
  }, `taskExecute_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
