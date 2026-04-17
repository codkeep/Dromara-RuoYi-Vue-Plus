<template>
  <div class="p-2 safe-task-page">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="任务名称" prop="taskName">
              <el-input v-model="queryParams.taskName" placeholder="请输入任务名称" clearable @keyup.enter="handleQuery" />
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
        <div class="safe-task-page__header">
          <div class="safe-task-page__title-wrap">
            <div class="safe-task-page__title">安全管理</div>
          </div>
          <div class="safe-task-page__header-actions">
            <el-button type="success" icon="FolderChecked" @click="handleArchiveFinished">归档本年任务</el-button>
            <el-button :type="archivedMode ? 'primary' : 'default'" icon="RefreshLeft" @click="toggleArchivedMode">
              历史归档
            </el-button>
            <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['safe:task:add']">新增任务</el-button>
          </div>
        </div>
      </template>

      <el-tabs v-model="activeCategory" class="safe-task-page__tabs" @tab-change="handleTabChange">
        <el-tab-pane v-for="item in taskTypeOptions" :key="item.value" :label="item.label" :name="String(item.value)" />
      </el-tabs>

      <div class="safe-task-page__toolbar">
        <div class="safe-task-page__mode-text">{{ archivedMode ? '历史归档列表' : '当前任务列表' }}</div>
        <right-toolbar v-model:showSearch="showSearch" @queryTable="getList" />
      </div>

      <el-table v-loading="loading" border :data="taskList">
        <el-table-column label="序号" type="index" width="70" align="center" />
        <el-table-column label="任务名称" prop="taskName" min-width="220" show-overflow-tooltip />
        <el-table-column label="执行频次" align="center" width="120">
          <template #default="{ row }">
            <span>{{ getFrequencyLabel(row.executeFrequencyId) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" width="110">
          <template #default="{ row }">
            <el-tag :type="getStatusTagType(row.taskStatus)" effect="light">{{ getStatusLabel(row.taskStatus) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="最后执行时间" align="center" width="180">
          <template #default="{ row }">
            <span>{{ formatDateTime(row.lastExecuteTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="下次执行时间" align="center" width="180">
          <template #default="{ row }">
            <span>{{ calcNextExecuteTime(row) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" fixed="right" min-width="220">
          <template #default="{ row }">
            <el-button
              v-if="!archivedMode && ![3, 4].includes(Number(row.taskStatus || 0))"
              link
              type="primary"
              @click="handleExecute(row)"
            >
              执行
            </el-button>
            <el-button link type="primary" @click="handleDownloadTemplate(row)">下载模板</el-button>
            <el-button link type="primary" @click="handleView(row)">查看</el-button>
            <el-button
              v-if="!archivedMode && ![3, 4].includes(Number(row.taskStatus || 0))"
              link
              type="danger"
              @click="handleStop(row)"
            >
              截止
            </el-button>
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

    <el-dialog :title="taskDialog.title" v-model="taskDialog.visible" width="820px" append-to-body destroy-on-close>
      <el-form ref="taskFormRef" :model="taskForm" :rules="taskRules" label-width="92px">
        <div class="safe-task-form__grid">
          <el-form-item label="任务名称" prop="taskName">
            <el-input v-model="taskForm.taskName" maxlength="100" placeholder="请输入任务名称" show-word-limit />
          </el-form-item>
          <el-form-item label="任务类别" prop="taskType">
            <el-select v-model="taskForm.taskType" placeholder="请选择任务类别" class="w-full">
              <el-option v-for="item in taskTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </el-form-item>
          <el-form-item label="执行频次" prop="executeFrequencyId">
            <el-select v-model="taskForm.executeFrequencyId" placeholder="请选择执行频次" class="w-full">
              <el-option v-for="item in frequencyOptions" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </el-form-item>
          <el-form-item label="任务状态" prop="taskStatus">
            <el-select v-model="taskForm.taskStatus" placeholder="请选择任务状态" class="w-full">
              <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </el-form-item>
        </div>
        <el-form-item label="任务描述" prop="taskDesc">
          <el-input
            v-model="taskForm.taskDesc"
            type="textarea"
            :rows="4"
            maxlength="200"
            placeholder="请输入任务描述..."
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="模版文件">
          <div class="safe-upload-panel">
            <div class="safe-upload-panel__placeholder">点击按钮上传任务模板文件</div>
            <SysFileUpload
              v-model="taskForm.templateFileIds"
              :business-id="taskForm.id"
              :limit="5"
              :file-size="20"
              :position="1"
              business-type="safe_task"
            />
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="taskSubmitting" type="primary" @click="submitTaskForm">确 定</el-button>
          <el-button @click="closeTaskDialog">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog :title="executeDialog.title" v-model="executeDialog.visible" width="820px" append-to-body destroy-on-close>
      <el-form ref="executeFormRef" :model="executeForm" :rules="executeRules" label-width="92px">
        <div class="safe-task-form__grid">
          <el-form-item label="任务名称">
            <el-input :model-value="executeForm.taskName" disabled />
          </el-form-item>
          <el-form-item label="执行频次">
            <el-input :model-value="getFrequencyLabel(executeForm.executeFrequencyId)" disabled />
          </el-form-item>
          <el-form-item label="执行时间" prop="executeTime">
            <el-date-picker
              v-model="executeForm.executeTime"
              type="datetime"
              value-format="YYYY-MM-DD HH:mm:ss"
              placeholder="请选择执行时间"
              class="w-full"
            />
          </el-form-item>
          <el-form-item label="执行人员">
            <el-input :model-value="executeForm.executorName" disabled />
          </el-form-item>
        </div>
        <el-form-item label="执行内容" prop="executeContent">
          <el-input
            v-model="executeForm.executeContent"
            type="textarea"
            :rows="5"
            maxlength="500"
            placeholder="请描述任务执行情况..."
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="相关文件">
          <div class="safe-upload-panel safe-upload-panel--large">
            <div class="safe-upload-panel__placeholder">点击按钮上传执行相关文件</div>
            <SysFileUpload
              v-model="executeForm.attachmentFileIds"
              :business-id="executeForm.id"
              :limit="10"
              :file-size="20"
              :position="1"
              business-type="safe_task_execute"
            />
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="executeSubmitting" type="primary" @click="submitExecuteForm">确 定</el-button>
          <el-button @click="closeExecuteDialog">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog title="任务执行预览" v-model="detailDialog.visible" width="1100px" append-to-body destroy-on-close>
      <div class="safe-task-detail">
        <div class="safe-task-detail__preview">
          <div class="safe-task-detail__preview-header">
            <span>文件预览</span>
            <span v-if="selectedExecutionRecord">{{ selectedExecutionRecord.executorName || '-' }}</span>
          </div>
          <div v-if="selectedExecutionFiles.length" class="safe-task-detail__file-list">
            <el-link
              v-for="file in selectedExecutionFiles"
              :key="file.ossId"
              :href="file.url"
              :underline="false"
              target="_blank"
              class="safe-task-detail__file-link"
            >
              {{ file.originalFileName || file.fileName }}
            </el-link>
          </div>
          <div v-else class="safe-task-detail__empty">
            <div class="safe-task-detail__empty-icon">FILE</div>
            <div>暂无预览</div>
          </div>
        </div>
        <div class="safe-task-detail__side">
          <div class="safe-task-detail__info-card">
            <div class="safe-task-detail__card-title">任务执行信息</div>
            <div class="safe-task-detail__info-grid">
              <div>
                <span class="safe-task-detail__label">任务名称</span>
                <div class="safe-task-detail__value">{{ detailTask.taskName || '-' }}</div>
              </div>
              <div>
                <span class="safe-task-detail__label">任务类别</span>
                <div class="safe-task-detail__value">{{ getTaskTypeLabel(detailTask.taskType) }}</div>
              </div>
              <div>
                <span class="safe-task-detail__label">执行频次</span>
                <div class="safe-task-detail__value">{{ getFrequencyLabel(detailTask.executeFrequencyId) }}</div>
              </div>
              <div>
                <span class="safe-task-detail__label">任务状态</span>
                <div class="safe-task-detail__value">
                  <el-tag :type="getStatusTagType(detailTask.taskStatus)" effect="light">{{ getStatusLabel(detailTask.taskStatus) }}</el-tag>
                </div>
              </div>
              <div>
                <span class="safe-task-detail__label">最后执行时间</span>
                <div class="safe-task-detail__value">{{ formatDateTime(detailTask.lastExecuteTime) }}</div>
              </div>
              <div>
                <span class="safe-task-detail__label">下次执行时间</span>
                <div class="safe-task-detail__value">{{ calcNextExecuteTime(detailTask) }}</div>
              </div>
            </div>
            <div class="safe-task-detail__template" v-if="detailTemplateFiles.length">
              <span class="safe-task-detail__label">模板文件</span>
              <el-link
                v-for="file in detailTemplateFiles"
                :key="file.ossId"
                :href="file.url"
                :underline="false"
                target="_blank"
                class="safe-task-detail__file-link"
              >
                {{ file.originalFileName || file.fileName }}
              </el-link>
            </div>
          </div>

          <div class="safe-task-detail__record-card">
            <div class="safe-task-detail__card-title">执行记录</div>
            <div class="safe-task-detail__summary">
              <span>{{ detailRecords.length }}次执行</span>
              <span>总文件 {{ detailFileCount }} 个</span>
              <span>最新执行 {{ formatDateTime(detailLatestTime) }}</span>
            </div>
            <div v-if="detailRecords.length" class="safe-task-detail__record-list">
              <div
                v-for="record in detailRecords"
                :key="record.id"
                class="safe-task-detail__record-item"
                :class="{ 'is-active': selectedExecutionRecord?.id === record.id }"
                @click="selectExecutionRecord(record)"
              >
                <div class="safe-task-detail__record-header">
                  <span>{{ formatDateTime(record.executeTime) }}</span>
                  <span>执行人: {{ record.executorName || '-' }}</span>
                </div>
                <div class="safe-task-detail__record-content">{{ record.executeContent || '-' }}</div>
                <div class="safe-task-detail__record-footer">
                  <span>{{ record.fileCount }}个文件</span>
                  <span>{{ getRecordStatusLabel(record.recordStatus) }}</span>
                </div>
              </div>
            </div>
            <div v-else class="safe-task-detail__empty safe-task-detail__empty--side">暂无执行记录</div>
          </div>
        </div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="detailDialog.visible = false">关 闭</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Task">
import { listTask, listTaskHistory, getTask, getTaskHistory, addTask, updateTask, archiveTask } from '@/api/app/safe/task';
import { listTaskExecute, listTaskExecuteHistory, addTaskExecute } from '@/api/app/safe/taskExecute';
import { optionSelect } from '@/api/system/user/index';
import { listFileByIds } from '@/api/system/file/index';
import { useUserStore } from '@/store/modules/user';
import SysFileUpload from '@/components/SysFileUpload/index.vue';

const { proxy } = getCurrentInstance();
const userStore = useUserStore();
const { safe_task_type, safe_execute_frequency, safe_task_status, safe_task_record_status } = toRefs(
  proxy?.useDict('safe_task_type', 'safe_execute_frequency', 'safe_task_status', 'safe_task_record_status')
);

const taskTypeOptions = computed(() =>
  (safe_task_type.value || []).map((item) => ({
    label: item.label,
    value: Number(item.value)
  }))
);

const frequencyOptions = computed(() =>
  (safe_execute_frequency.value || []).map((item) => ({
    label: item.label,
    value: Number(item.value)
  }))
);

const statusOptions = computed(() =>
  (safe_task_status.value || []).map((item) => ({
    label: item.label,
    value: Number(item.value)
  }))
);

const recordStatusOptions = computed(() =>
  (safe_task_record_status.value || []).map((item) => ({
    label: item.label,
    value: Number(item.value)
  }))
);

const createTaskForm = () => ({
  id: undefined,
  projectId: undefined,
  taskName: '',
  taskType: undefined,
  executeFrequencyId: undefined,
  taskStatus: 1,
  taskDesc: '',
  lastExecuteTime: undefined,
  templateFileIds: '',
  remark: undefined
});

const createExecuteForm = () => ({
  id: undefined,
  taskId: undefined,
  taskName: '',
  executeFrequencyId: undefined,
  executorUserId: userStore.userId || undefined,
  executorName: userStore.nickname || userStore.userName || '',
  executeTime: getCurrentDateTime(),
  executeContent: '',
  attachmentFileIds: ''
});

const loading = ref(false);
const showSearch = ref(true);
const total = ref(0);
const taskList = ref([]);
const archivedMode = ref(false);
const activeCategory = ref('1');
const taskSubmitting = ref(false);
const executeSubmitting = ref(false);
const detailRecords = ref([]);
const detailTemplateFiles = ref([]);
const selectedExecutionFiles = ref([]);
const selectedExecutionRecord = ref();
const currentExecuteTask = ref();

const queryFormRef = ref();
const taskFormRef = ref();
const executeFormRef = ref();

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  taskName: ''
});

const taskDialog = reactive({
  visible: false,
  title: ''
});

const executeDialog = reactive({
  visible: false,
  title: '执行任务'
});

const detailDialog = reactive({
  visible: false
});

const taskForm = reactive(createTaskForm());
const executeForm = reactive(createExecuteForm());
const detailTask = reactive(createTaskForm());

const taskRules = {
  taskName: [{ required: true, message: '请输入任务名称', trigger: 'blur' }],
  taskType: [{ required: true, message: '请选择任务类别', trigger: 'change' }],
  executeFrequencyId: [{ required: true, message: '请选择执行频次', trigger: 'change' }],
  taskStatus: [{ required: true, message: '请选择任务状态', trigger: 'change' }]
};

const executeRules = {
  executeTime: [{ required: true, message: '请选择执行时间', trigger: 'change' }],
  executeContent: [{ required: true, message: '请输入执行内容', trigger: 'blur' }]
};

const detailFileCount = computed(() => detailRecords.value.reduce((sum, item) => sum + Number(item.fileCount || 0), 0));
const detailLatestTime = computed(() => (detailRecords.value.length ? detailRecords.value[0].executeTime : undefined));

function getCurrentDateTime() {
  const date = new Date();
  const pad = (value) => String(value).padStart(2, '0');
  return `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(date.getDate())} ${pad(date.getHours())}:${pad(date.getMinutes())}:${pad(date.getSeconds())}`;
}

function formatDateTime(value) {
  return value ? proxy?.parseTime(value, '{y}-{m}-{d} {h}:{i}:{s}') : '暂无';
}

function getTaskTypeLabel(value) {
  return taskTypeOptions.value.find((item) => item.value === Number(value))?.label || '-';
}

function getFrequencyLabel(value) {
  return frequencyOptions.value.find((item) => item.value === Number(value))?.label || '-';
}

function getStatusLabel(value) {
  return statusOptions.value.find((item) => item.value === Number(value))?.label || '-';
}

function getRecordStatusLabel(value) {
  return recordStatusOptions.value.find((item) => item.value === Number(value))?.label || '-';
}

function getStatusTagType(value) {
  const map = {
    1: 'warning',
    2: 'primary',
    3: 'success',
    4: 'info'
  };
  return map[Number(value)] || 'info';
}

function calcNextExecuteTime(row) {
  const frequency = Number(row?.executeFrequencyId || 0);
  if (!row?.lastExecuteTime || [1, 7, 4].includes(Number(row?.taskStatus || 0))) {
    return '暂无';
  }
  const base = new Date(String(row.lastExecuteTime).replace(/-/g, '/'));
  if (Number.isNaN(base.getTime())) {
    return '暂无';
  }
  const next = new Date(base);
  if (frequency === 2) {
    next.setDate(next.getDate() + 1);
  } else if (frequency === 3) {
    next.setDate(next.getDate() + 7);
  } else if (frequency === 4) {
    next.setMonth(next.getMonth() + 1);
  } else if (frequency === 5) {
    next.setMonth(next.getMonth() + 3);
  } else if (frequency === 6) {
    next.setFullYear(next.getFullYear() + 1);
  } else {
    return '暂无';
  }
  return formatDateTime(next);
}

async function getFileListByIds(ids) {
  if (!ids) {
    return [];
  }
  const res = await listFileByIds(ids);
  return res.data || [];
}

async function getList() {
  loading.value = true;
  try {
    const api = archivedMode.value ? listTaskHistory : listTask;
    const res = await api({
      ...queryParams,
      taskType: Number(activeCategory.value),
      params: archivedMode.value ? { year: new Date().getFullYear() } : undefined
    });
    const rows = res.rows || [];
    taskList.value = rows;
    total.value = res.total || rows.length;
  } finally {
    loading.value = false;
  }
}

function handleQuery() {
  queryParams.pageNum = 1;
  getList();
}

function resetQuery() {
  queryFormRef.value?.resetFields();
  handleQuery();
}

function handleTabChange() {
  queryParams.pageNum = 1;
  getList();
}

function toggleArchivedMode() {
  archivedMode.value = !archivedMode.value;
  queryParams.pageNum = 1;
  getList();
}

function resetTaskForm() {
  Object.assign(taskForm, createTaskForm());
  taskForm.taskType = Number(activeCategory.value);
  taskFormRef.value?.resetFields();
}

function resetExecuteForm() {
  Object.assign(executeForm, createExecuteForm());
  executeFormRef.value?.resetFields();
}

function closeTaskDialog() {
  taskDialog.visible = false;
  resetTaskForm();
}

function closeExecuteDialog() {
  executeDialog.visible = false;
  resetExecuteForm();
  currentExecuteTask.value = undefined;
}

function handleAdd() {
  resetTaskForm();
  taskForm.taskType = Number(activeCategory.value);
  taskDialog.title = '新增安全任务';
  taskDialog.visible = true;
}

async function handleView(row) {
  const res = await (archivedMode.value ? getTaskHistory(row.id) : getTask(row.id));
  Object.assign(detailTask, createTaskForm(), res.data || {});
  detailTemplateFiles.value = await getFileListByIds(detailTask.templateFileIds);
  await loadTaskRecords(row.id);
  detailDialog.visible = true;
}

async function handleExecute(row) {
  const res = await getTask(row.id);
  currentExecuteTask.value = res.data || row;
  resetExecuteForm();
  executeDialog.title = `执行任务 - ${currentExecuteTask.value?.taskName || ''}`;
  Object.assign(executeForm, {
    taskId: currentExecuteTask.value.id,
    taskName: currentExecuteTask.value.taskName,
    executeFrequencyId: currentExecuteTask.value.executeFrequencyId,
    executorUserId: userStore.userId || undefined,
    executorName: userStore.nickname || userStore.userName || '',
    executeTime: getCurrentDateTime()
  });
  executeDialog.visible = true;
}

async function handleStop(row) {
  await proxy?.$modal.confirm('确定要截止该任务吗？');
  await updateTask({
    ...row,
    taskStatus: 3
  });
  proxy?.$modal.msgSuccess('任务已标记为已完成');
  await getList();
}

async function handleArchiveFinished() {
  const year = new Date().getFullYear();
  await proxy?.$modal.confirm(`确认将 ${year} 年的所有任务归档吗？`);
  await archiveTask({ year });
  proxy?.$modal.msgSuccess('归档成功');
  await getList();
}

async function handleDownloadTemplate(row) {
  const files = await getFileListByIds(row.templateFileIds);
  if (!files.length) {
    proxy?.$modal.msgWarning('未找到可下载的模板文件');
    return;
  }
  proxy?.$download.file(files[0].id);
}

async function submitTaskForm() {
  taskFormRef.value?.validate(async (valid) => {
    if (!valid) {
      return;
    }
    taskSubmitting.value = true;
    try {
      const payload = {
        ...taskForm,
        taskType: Number(taskForm.taskType),
        executeFrequencyId: Number(taskForm.executeFrequencyId),
        taskStatus: Number(taskForm.taskStatus)
      };
      if (payload.id) {
        await updateTask(payload);
      } else {
        await addTask(payload);
      }
      proxy?.$modal.msgSuccess('操作成功');
      closeTaskDialog();
      await getList();
    } finally {
      taskSubmitting.value = false;
    }
  });
}

async function submitExecuteForm() {
  executeFormRef.value?.validate(async (valid) => {
    if (!valid) {
      return;
    }
    executeSubmitting.value = true;
    try {
      await addTaskExecute({
        taskId: executeForm.taskId,
        executorUserId: executeForm.executorUserId,
        executeTime: executeForm.executeTime,
        executeContent: executeForm.executeContent,
        attachmentFileIds: executeForm.attachmentFileIds,
        recordStatus: 1
      });
      if (currentExecuteTask.value?.id) {
        await updateTask({
          ...currentExecuteTask.value,
          lastExecuteTime: executeForm.executeTime,
          taskStatus: 2
        });
      }
      proxy?.$modal.msgSuccess('执行记录已保存');
      closeExecuteDialog();
      await getList();
    } finally {
      executeSubmitting.value = false;
    }
  });
}

async function loadTaskRecords(taskId) {
  selectedExecutionRecord.value = undefined;
  selectedExecutionFiles.value = [];
  const res = await (archivedMode.value ? listTaskExecuteHistory : listTaskExecute)({
    pageNum: 1,
    pageSize: 100,
    taskId
  });
  let rows = (res.rows || []).sort((a, b) => new Date(String(b.executeTime).replace(/-/g, '/')).getTime() - new Date(String(a.executeTime).replace(/-/g, '/')).getTime());
  const userIds = [...new Set(rows.map((item) => item.executorUserId).filter(Boolean))];
  const userNameMap = {};
  if (userIds.length) {
    const userRes = await optionSelect(userIds);
    (userRes.data || []).forEach((item) => {
      userNameMap[item.userId] = item.nickName || item.userName || '';
    });
  }
  rows = rows.map((item) => ({
    ...item,
    executorName: userNameMap[item.executorUserId] || (item.executorUserId ? `用户${item.executorUserId}` : '-'),
    fileCount: item.attachmentFileIds ? String(item.attachmentFileIds).split(',').filter(Boolean).length : 0
  }));
  detailRecords.value = rows;
  if (rows.length) {
    await selectExecutionRecord(rows[0]);
  }
}

async function selectExecutionRecord(record) {
  selectedExecutionRecord.value = record;
  selectedExecutionFiles.value = await getFileListByIds(record?.attachmentFileIds);
}

onMounted(() => {
  activeCategory.value = String(taskTypeOptions.value?.[0]?.value || 1);
  taskForm.taskType = Number(activeCategory.value);
  getList();
});
</script>

<style scoped>
.safe-task-page__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  flex-wrap: wrap;
}

.safe-task-page__title {
  font-size: 18px;
  font-weight: 600;
  color: #0f172a;
}

.safe-task-page__header-actions {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}

.safe-task-page__tabs {
  margin-top: -6px;
}

.safe-task-page__toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
}

.safe-task-page__mode-text {
  font-size: 13px;
  color: #64748b;
}

.safe-task-form__grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 0 20px;
}

.safe-upload-panel {
  width: 100%;
  padding: 18px 18px 8px;
  border: 1px dashed #d0d7e2;
  border-radius: 6px;
  background: #fafcff;
}

.safe-upload-panel--large {
  min-height: 160px;
}

.safe-upload-panel__placeholder {
  margin-bottom: 12px;
  font-size: 13px;
  color: #94a3b8;
}

.safe-task-detail {
  display: grid;
  grid-template-columns: minmax(0, 1fr) 360px;
  gap: 16px;
  min-height: 620px;
}

.safe-task-detail__preview {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  background: #fff;
  display: flex;
  flex-direction: column;
}

.safe-task-detail__preview-header,
.safe-task-detail__card-title {
  padding: 14px 16px;
  border-bottom: 1px solid #e5e7eb;
  font-weight: 600;
  color: #0f172a;
}

.safe-task-detail__preview-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.safe-task-detail__file-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
  padding: 18px;
}

.safe-task-detail__file-link {
  justify-content: flex-start;
}

.safe-task-detail__empty {
  min-height: 420px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-direction: column;
  gap: 10px;
  color: #94a3b8;
  font-size: 14px;
}

.safe-task-detail__empty-icon {
  font-size: 22px;
  letter-spacing: 2px;
}

.safe-task-detail__side {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.safe-task-detail__info-card,
.safe-task-detail__record-card {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  overflow: hidden;
  background: #fff;
}

.safe-task-detail__info-grid {
  padding: 16px;
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 14px 12px;
}

.safe-task-detail__label {
  display: block;
  font-size: 12px;
  color: #94a3b8;
  margin-bottom: 6px;
}

.safe-task-detail__value {
  font-size: 14px;
  color: #0f172a;
  line-height: 1.5;
}

.safe-task-detail__template {
  padding: 0 16px 16px;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.safe-task-detail__summary {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
  padding: 12px 16px;
  color: #64748b;
  font-size: 12px;
  border-bottom: 1px solid #e5e7eb;
}

.safe-task-detail__record-list {
  max-height: 360px;
  overflow-y: auto;
  padding: 12px;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.safe-task-detail__record-item {
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  padding: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.safe-task-detail__record-item.is-active {
  border-color: #409eff;
  background: #f5f9ff;
}

.safe-task-detail__record-header,
.safe-task-detail__record-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  font-size: 12px;
  color: #64748b;
}

.safe-task-detail__record-content {
  margin: 10px 0;
  font-size: 14px;
  color: #334155;
  line-height: 1.6;
  word-break: break-word;
}

.safe-task-detail__empty--side {
  min-height: 160px;
}

@media (max-width: 1024px) {
  .safe-task-detail {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .safe-task-form__grid {
    grid-template-columns: 1fr;
  }
}
</style>
