<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
      :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="会议主题" prop="meetingSubject">
              <el-input v-model="queryParams.meetingSubject" placeholder="请输入会议主题" clearable
                @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="会议地点" prop="meetingLocation">
              <el-input v-model="queryParams.meetingLocation" placeholder="请输入会议地点" clearable
                @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd"
              v-hasPermi="['demo:meeting:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              v-hasPermi="['demo:meeting:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              v-hasPermi="['demo:meeting:remove']">删除</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="meetingList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="会议主题" align="center" prop="meetingSubject">
          <template #default="scope">
            <div>{{ scope.row.meetingSubject }}</div>
            <div class="table-expand">{{ scope.row.meetingIntro }}</div>
          </template>
        </el-table-column>
        <el-table-column label="组织者" align="center" prop="createByName" />
        <el-table-column label="会议地点" align="center" prop="meetingLocation" />
        <el-table-column label="会议时间" align="center" prop="meetingStartTime" width="180">
          <template #default="scope">
            <div>{{ parseTime(scope.row.meetingStartTime, '{y}-{m}-{d} {h}:{i}') }}</div>
            <div class="table-expand">时长：{{ duration(scope.row.estimatedDurationMinutes) }}</div>
          </template>
        </el-table-column>
        <el-table-column label="参会响应" align="center" prop="meetingStartTime" width="180">
          <template #default="scope">
            <div>{{ parseTime(scope.row.meetingStartTime, '{y}-{m}-{d} {h}:{i}') }}</div>
            <div class="table-expand">时长：{{ duration(scope.row.estimatedDurationMinutes) }}</div>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-button link type="primary" @click="handleUpdate(scope.row)"
              v-hasPermi="['demo:meeting:edit']">修改</el-button>
            <el-button link type="danger" @click="handleDelete(scope.row)"
              v-hasPermi="['demo:meeting:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改会议预约对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="750px" append-to-body>
      <el-form ref="meetingFormRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="会议主题" prop="meetingSubject">
          <el-input v-model="form.meetingSubject" placeholder="请输入会议主题" />
        </el-form-item>
        <el-form-item label="会议简介" prop="meetingIntro">
          <el-input v-model="form.meetingIntro" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="会议地点" prop="meetingLocation">
          <el-input v-model="form.meetingLocation" placeholder="请输入会议地点" />
        </el-form-item>
        <el-form-item label="预计时长(分钟)" prop="estimatedDurationMinutes">
          <el-input-number style="width: 100%;" v-model="form.estimatedDurationMinutes" placeholder="请输入预计时长(分钟)" />
        </el-form-item>
        <el-form-item label="会议时间" prop="meetingStartTime">
          <el-date-picker clearable v-model="form.meetingStartTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择会议时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="会前提醒" prop="remindBeforeMinutes">
          <el-input v-model="form.remindBeforeMinutes" placeholder="请输入会前提醒" />
        </el-form-item>
        <el-form-item label="会议组织者" prop="organizerUserName">
          <el-input disabled v-model="form.organizerUserName" placeholder="请输入会议组织者" />
        </el-form-item>
        <el-form-item label="参会人员" prop="organizerUserId">
          <el-input v-model="form.organizerUserId" placeholder="请输入参会人员" />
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

<script setup name="Meeting">
import { useUserStore } from '@/store/modules/user';
import { listMeeting, getMeeting, delMeeting, addMeeting, updateMeeting } from '@/api/app/oa/meeting';

const { proxy } = getCurrentInstance();

const meetingList = ref([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref();
const meetingFormRef = ref();

const dialog = reactive({
  visible: false,
  title: ''
});

const duration = (min) => {
  const hour = Math.floor(min / 60);
  const minutes = min % 60;
  if (hour == 0) {
    return `${minutes}分钟`;
  }
  if (minutes == 0) {
    return `${hour}小时`;
  }
  return `${hour}小时${minutes}分钟`;
}

const initFormData = {
  id: undefined,
  meetingSubject: undefined,
  meetingIntro: undefined,
  meetingLocation: undefined,
  estimatedDurationMinutes: undefined,
  meetingStartTime: undefined,
  remindBeforeMinutes: undefined,
  organizerUserId: undefined,
  organizerUserName: useUserStore().userName,
  meetingStatus: undefined,
  remark: undefined,
};
const data = reactive({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    meetingSubject: undefined,
    meetingIntro: undefined,
    meetingLocation: undefined,
    estimatedDurationMinutes: undefined,
    meetingStartTime: undefined,
    remindBeforeMinutes: undefined,
    organizerUserId: undefined,
    meetingStatus: undefined,
    params: {
    }
  },
  rules: {
    meetingSubject: [
      { required: true, message: "请输入会议主题", trigger: "blur" }
    ],
    meetingLocation: [
      { required: true, message: "请输入会议地点", trigger: "blur" }
    ],
    estimatedDurationMinutes: [
      { required: true, message: "请输入预计时长(分钟)", trigger: "blur" }
    ],
    meetingStartTime: [
      { required: true, message: "请输入会议时间", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询会议预约列表 */
const getList = async () => {
  loading.value = true;
  const res = await listMeeting(queryParams.value);
  meetingList.value = res.rows;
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
  form.value = { ...initFormData };
  meetingFormRef.value?.resetFields();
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
const handleSelectionChange = (selection) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加会议预约";
}

/** 修改按钮操作 */
const handleUpdate = async (row) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getMeeting(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改会议预约";
};

/** 提交按钮 */
const submitForm = () => {
  meetingFormRef.value?.validate(async (valid) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateMeeting(form.value).finally(() => buttonLoading.value = false);
      } else {
        await addMeeting(form.value).finally(() => buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除该会议？').finally(() => loading.value = false);
  await delMeeting(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('demo/meeting/export', {
    ...queryParams.value
  }, `meeting_${new Date().getTime()}.xlsx`);
};

onMounted(() => {
  getList();
});
</script>
<style scoped>
.table-expand {
  font-size: 12px;
}
</style>