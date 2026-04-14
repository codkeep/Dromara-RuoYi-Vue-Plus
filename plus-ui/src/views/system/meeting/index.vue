<template>
  <div class="p-2">
    <div class="mb-[10px] flex items-center justify-between">
      <div>
        <div class="text-[18px] font-600">会议管理</div>
        <div class="text-[13px] text-[var(--el-text-color-secondary)]">管理和跟踪团队会议安排</div>
      </div>
      <div class="flex gap-2">
        <el-button icon="Refresh" @click="getList">刷新</el-button>
        <el-button v-hasPermi="['system:meeting:add']" type="primary" icon="Plus" @click="handleAdd">新建会议</el-button>
      </div>
    </div>

    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="会议主题" prop="meetingSubject">
              <el-input v-model="queryParams.meetingSubject" placeholder="请输入会议主题" clearable style="width: 260px" @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="hover">
      <template #header>
        <div class="flex items-center justify-between">
          <span>会议列表</span>
          <right-toolbar v-model:show-search="showSearch" @query-table="getList" />
        </div>
      </template>

      <el-table v-loading="loading" border :data="meetingList">
        <el-table-column type="index" label="序号" width="70" align="center" :index="indexMethod" />
        <el-table-column label="会议主题" min-width="240">
          <template #default="scope">
            <div class="font-500">{{ scope.row.meetingSubject }}</div>
            <div class="text-[12px] text-[var(--el-text-color-secondary)]">
              {{ scope.row.meetingIntro || '-' }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="组织者" align="center" prop="organizerUserName" min-width="120" />
        <el-table-column label="地点" align="center" prop="meetingLocation" min-width="160" show-overflow-tooltip />
        <el-table-column label="会议时间" align="center" min-width="170">
          <template #default="scope">
            <div>{{ scope.row.meetingStartTime }}</div>
            <div class="text-[12px] text-[var(--el-text-color-secondary)]">时长: {{ scope.row.estimatedDurationMinutes }}分钟</div>
          </template>
        </el-table-column>
        <el-table-column label="参会响应" align="center" min-width="180">
          <template #default="scope">
            <div class="font-500">共 {{ scope.row.attendeeCount || 0 }} 人</div>
            <div class="text-[12px] text-[var(--el-text-color-secondary)]">
              {{ formatReplySummary(scope.row) }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" width="110">
          <template #default="scope">
            <el-tag :type="meetingStatusTagType(scope.row.meetingStatus)" effect="light">
              {{ meetingStatusLabel(scope.row.meetingStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="180" fixed="right">
          <template #default="scope">
            <el-button v-hasPermi="['system:meeting:query']" link type="primary" @click="handleDetail(scope.row)">详情</el-button>
            <el-button v-hasPermi="['system:meeting:edit']" link type="warning" @click="handleUpdate(scope.row)">编辑</el-button>
            <el-button v-hasPermi="['system:meeting:remove']" link type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>

    <el-dialog v-model="detailDialog.visible" title="会议详情" width="760px" append-to-body>
      <template v-if="detail">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="会议主题">{{ detail.meetingSubject }}</el-descriptions-item>
          <el-descriptions-item label="会议状态">
            <el-tag :type="meetingStatusTagType(detail.meetingStatus)" effect="light">
              {{ meetingStatusLabel(detail.meetingStatus) }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="组织者">{{ detail.organizerUserName || '-' }}</el-descriptions-item>
          <el-descriptions-item label="会议地点">{{ detail.meetingLocation || '-' }}</el-descriptions-item>
          <el-descriptions-item label="会议时间">{{ detail.meetingStartTime || '-' }}</el-descriptions-item>
          <el-descriptions-item label="预计时长">{{ detail.estimatedDurationMinutes || 0 }}分钟</el-descriptions-item>
          <el-descriptions-item label="会前提醒">{{ detail.remindBeforeMinutes || 0 }}分钟前</el-descriptions-item>
          <el-descriptions-item label="参会情况">{{ formatReplySummary(detail) }}</el-descriptions-item>
          <el-descriptions-item label="会议简介" :span="2">{{ detail.meetingIntro || '-' }}</el-descriptions-item>
          <el-descriptions-item label="备注" :span="2">{{ detail.remark || '-' }}</el-descriptions-item>
        </el-descriptions>

        <div class="mt-4">
          <div class="mb-2 font-500">参会人员</div>
          <el-table border :data="detail.attendees || []">
            <el-table-column type="index" label="序号" width="70" align="center" />
            <el-table-column label="姓名" prop="userName" min-width="120" />
            <el-table-column label="回复状态" align="center" width="120">
              <template #default="scope">
                <el-tag :type="replyStatusTagType(scope.row.replyStatus)" effect="light">
                  {{ replyStatusLabel(scope.row.replyStatus) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="回复时间" prop="replyTime" min-width="170" />
            <el-table-column label="拒绝原因" prop="rejectReason" min-width="180" show-overflow-tooltip />
          </el-table>
        </div>
      </template>
    </el-dialog>

    <el-dialog v-model="dialog.visible" :title="dialog.title" width="780px" append-to-body>
      <el-form ref="meetingFormRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="会议主题" prop="meetingSubject">
          <el-input v-model="form.meetingSubject" placeholder="请输入会议主题" maxlength="50" show-word-limit />
        </el-form-item>
        <el-form-item label="会议简介" prop="meetingIntro">
          <el-input v-model="form.meetingIntro" type="textarea" :rows="4" placeholder="请输入会议简介" maxlength="1000" show-word-limit />
        </el-form-item>
        <el-form-item label="会议地点" prop="meetingLocation">
          <el-input v-model="form.meetingLocation" placeholder="如：A座3楼会议室" />
        </el-form-item>
        <el-form-item label="预计时长" prop="estimatedDurationMinutes">
          <el-input-number v-model="form.estimatedDurationMinutes" controls-position="right" :min="5" :step="5" />
          <span class="ml-2 text-[var(--el-text-color-secondary)]">分钟</span>
        </el-form-item>
        <el-form-item label="会议时间" prop="meetingStartTime">
          <el-date-picker
            v-model="form.meetingStartTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择会议开始时间"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="会前提醒" prop="remindBeforeMinutes">
          <el-select v-model="form.remindBeforeMinutes" placeholder="请选择提醒时间" style="width: 100%">
            <el-option v-for="item in remindOptions" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="会议组织者">
          <el-input v-model="form.organizerUserName" disabled />
        </el-form-item>
        <el-form-item label="参会人员" prop="attendeeUserIds">
          <div class="w-full">
            <div class="flex gap-2">
              <el-input :model-value="selectedAttendeeNames" readonly placeholder="请选择参会人员" />
              <el-button type="primary" plain @click="openUserSelect">选择</el-button>
            </div>
            <div v-if="selectedAttendeeList.length" class="mt-2 flex flex-wrap gap-2">
              <el-tag v-for="user in selectedAttendeeList" :key="user.userId" closable @close="removeAttendee(user.userId)">
                {{ user.nickName }}
              </el-tag>
            </div>
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <UserSelect ref="userSelectRef" :multiple="true" :data="form.attendeeUserIds" @confirm-call-back="userSelectCallBack" />
  </div>
</template>

<script setup name="Meeting" lang="ts">
import { addMeeting, delMeeting, getMeeting, listMeeting, updateMeeting } from '@/api/system/meeting';
import { MeetingForm, MeetingQuery, MeetingVO } from '@/api/system/meeting/types';
import { UserVO } from '@/api/system/user/types';
import UserSelect from '@/components/UserSelect/index.vue';
import { useUserStore } from '@/store/modules/user';

interface SelectedUserItem {
  userId: string | number;
  nickName: string;
}

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const userStore = useUserStore();

const loading = ref(true);
const showSearch = ref(true);
const total = ref(0);
const meetingList = ref<MeetingVO[]>([]);
const detail = ref<MeetingVO>();
const selectedAttendeeList = ref<SelectedUserItem[]>([]);

const queryFormRef = ref<ElFormInstance>();
const meetingFormRef = ref<ElFormInstance>();
const userSelectRef = ref<InstanceType<typeof UserSelect>>();

const dialog = reactive({
  visible: false,
  title: ''
});

const detailDialog = reactive({
  visible: false
});

const remindOptions = [
  { label: '5分钟前', value: 5 },
  { label: '10分钟前', value: 10 },
  { label: '15分钟前', value: 15 },
  { label: '30分钟前', value: 30 },
  { label: '60分钟前', value: 60 }
];

const createInitForm = (): MeetingForm => ({
  id: undefined,
  meetingSubject: '',
  meetingIntro: '',
  meetingLocation: '',
  estimatedDurationMinutes: 60,
  meetingStartTime: '',
  remindBeforeMinutes: 5,
  organizerUserId: Number(userStore.userId) || undefined,
  organizerUserName: userStore.nickname || '',
  meetingStatus: 1,
  remark: '',
  attendeeUserIds: []
});

const data = reactive<PageData<MeetingForm, MeetingQuery>>({
  form: createInitForm(),
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    meetingSubject: ''
  },
  rules: {
    meetingSubject: [{ required: true, message: '会议主题不能为空', trigger: 'blur' }],
    meetingLocation: [{ required: true, message: '会议地点不能为空', trigger: 'blur' }],
    estimatedDurationMinutes: [{ required: true, message: '预计时长不能为空', trigger: 'change' }],
    meetingStartTime: [{ required: true, message: '会议时间不能为空', trigger: 'change' }],
    remindBeforeMinutes: [{ required: true, message: '会前提醒不能为空', trigger: 'change' }],
    attendeeUserIds: [
      {
        validator: (_rule, value, callback) => {
          if (value && value.length > 0) {
            callback();
            return;
          }
          callback(new Error('请选择参会人员'));
        },
        trigger: 'change'
      }
    ]
  }
});

const { form, queryParams, rules } = toRefs(data);

const selectedAttendeeNames = computed(() => selectedAttendeeList.value.map((item) => item.nickName).join('、'));

const getList = async () => {
  loading.value = true;
  const res = await listMeeting(queryParams.value);
  meetingList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

const resetForm = () => {
  form.value = createInitForm();
  selectedAttendeeList.value = [];
  meetingFormRef.value?.resetFields();
};

const cancel = () => {
  dialog.visible = false;
  resetForm();
};

const handleAdd = () => {
  resetForm();
  dialog.title = '预约会议';
  dialog.visible = true;
};

const handleUpdate = async (row: MeetingVO) => {
  resetForm();
  const { data: meeting } = await getMeeting(row.id);
  form.value = {
    ...createInitForm(),
    ...meeting,
    attendeeUserIds: meeting.attendeeUserIds || []
  };
  selectedAttendeeList.value = (meeting.attendees || []).map((item) => ({
    userId: item.userId,
    nickName: item.userName
  }));
  dialog.title = '编辑会议';
  dialog.visible = true;
};

const handleDetail = async (row: MeetingVO) => {
  const { data: meeting } = await getMeeting(row.id);
  detail.value = meeting;
  detailDialog.visible = true;
};

const handleDelete = async (row: MeetingVO) => {
  await proxy?.$modal.confirm(`是否确认删除会议“${row.meetingSubject}”？`);
  await delMeeting(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

const submitForm = () => {
  meetingFormRef.value?.validate(async (valid: boolean) => {
    if (!valid) {
      return;
    }
    if (form.value.id) {
      await updateMeeting(form.value);
    } else {
      await addMeeting(form.value);
    }
    proxy?.$modal.msgSuccess('操作成功');
    dialog.visible = false;
    await getList();
    resetForm();
  });
};

const openUserSelect = () => {
  userSelectRef.value?.open();
};

const userSelectCallBack = (users: UserVO[]) => {
  selectedAttendeeList.value = users.map((item) => ({
    userId: item.userId,
    nickName: item.nickName || item.userName
  }));
  form.value.attendeeUserIds = users.map((item) => Number(item.userId));
};

const removeAttendee = (userId: string | number) => {
  selectedAttendeeList.value = selectedAttendeeList.value.filter((item) => item.userId !== userId);
  form.value.attendeeUserIds = selectedAttendeeList.value.map((item) => Number(item.userId));
};

const indexMethod = (index: number) => {
  return (queryParams.value.pageNum - 1) * queryParams.value.pageSize + index + 1;
};

const formatReplySummary = (row: MeetingVO) => {
  return `${row.pendingCount || 0}待回复 / ${row.agreedCount || 0}已同意 / ${row.rejectedCount || 0}已拒绝`;
};

const meetingStatusLabel = (status?: number) => {
  return (
    {
      1: '待开始',
      2: '进行中',
      3: '已结束',
      4: '已取消'
    }[status || 1] || '待开始'
  );
};

const meetingStatusTagType = (status?: number) => {
  return (
    {
      1: 'info',
      2: 'success',
      3: '',
      4: 'danger'
    }[status || 1] || 'info'
  );
};

const replyStatusLabel = (status?: number) => {
  return (
    {
      1: '待回复',
      2: '已同意',
      3: '已拒绝'
    }[status || 1] || '待回复'
  );
};

const replyStatusTagType = (status?: number) => {
  return (
    {
      1: 'info',
      2: 'success',
      3: 'danger'
    }[status || 1] || 'info'
  );
};

onMounted(() => {
  getList();
});
</script>
