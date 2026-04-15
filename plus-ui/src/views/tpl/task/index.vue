<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="文件夹ID" prop="folderId">
              <el-input v-model="queryParams.folderId" placeholder="请输入文件夹ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="任务名称" prop="taskName">
              <el-input v-model="queryParams.taskName" placeholder="请输入任务名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="任务描述" prop="taskDesc">
              <el-input v-model="queryParams.taskDesc" placeholder="请输入任务描述" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="循环周期字典项ID" prop="cycleFrequencyId">
              <el-input v-model="queryParams.cycleFrequencyId" placeholder="请输入循环周期字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="任务优先级字典项ID" prop="taskPriorityId">
              <el-input v-model="queryParams.taskPriorityId" placeholder="请输入任务优先级字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="排序" prop="sortNo">
              <el-input v-model="queryParams.sortNo" placeholder="请输入排序" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['tpl:task:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['tpl:task:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['tpl:task:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['tpl:task:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="taskList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="文件夹ID" align="center" prop="folderId" />
        <el-table-column label="任务名称" align="center" prop="taskName" />
        <el-table-column label="任务描述" align="center" prop="taskDesc" />
        <el-table-column label="任务类型" align="center" prop="taskType" />
        <el-table-column label="循环周期字典项ID" align="center" prop="cycleFrequencyId" />
        <el-table-column label="任务优先级字典项ID" align="center" prop="taskPriorityId" />
        <el-table-column label="排序" align="center" prop="sortNo" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['tpl:task:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['tpl:task:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改模板任务对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="taskFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="文件夹ID" prop="folderId">
          <el-input v-model="form.folderId" placeholder="请输入文件夹ID" />
        </el-form-item>
        <el-form-item label="任务名称" prop="taskName">
          <el-input v-model="form.taskName" placeholder="请输入任务名称" />
        </el-form-item>
        <el-form-item label="任务描述" prop="taskDesc">
            <el-input v-model="form.taskDesc" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="循环周期字典项ID" prop="cycleFrequencyId">
          <el-input v-model="form.cycleFrequencyId" placeholder="请输入循环周期字典项ID" />
        </el-form-item>
        <el-form-item label="任务优先级字典项ID" prop="taskPriorityId">
          <el-input v-model="form.taskPriorityId" placeholder="请输入任务优先级字典项ID" />
        </el-form-item>
        <el-form-item label="排序" prop="sortNo">
          <el-input v-model="form.sortNo" placeholder="请输入排序" />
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

<script setup name="Task" lang="ts">
import { listTask, getTask, delTask, addTask, updateTask } from '@/api/tpl/task';
import { TaskVO, TaskQuery, TaskForm } from '@/api/tpl/task/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const taskList = ref<TaskVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const taskFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: TaskForm = {
  id: undefined,
  folderId: undefined,
  taskName: undefined,
  taskDesc: undefined,
  taskType: undefined,
  cycleFrequencyId: undefined,
  taskPriorityId: undefined,
  sortNo: undefined,
  remark: undefined,
}
const data = reactive<PageData<TaskForm, TaskQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    folderId: undefined,
    taskName: undefined,
    taskDesc: undefined,
    taskType: undefined,
    cycleFrequencyId: undefined,
    taskPriorityId: undefined,
    sortNo: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    folderId: [
      { required: true, message: "文件夹ID不能为空", trigger: "blur" }
    ],
    taskName: [
      { required: true, message: "任务名称不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询模板任务列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTask(queryParams.value);
  taskList.value = res.rows;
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
  taskFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: TaskVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加模板任务";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: TaskVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getTask(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改模板任务";
}

/** 提交按钮 */
const submitForm = () => {
  taskFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateTask(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addTask(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: TaskVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除模板任务编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delTask(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('tpl/task/export', {
    ...queryParams.value
  }, `task_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
