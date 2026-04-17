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
        <div class="meeting-page__header">
          <div>
            <div class="meeting-page__title">会议管理</div>
            <div class="meeting-page__subtitle">管理和跟踪团队会议安排、会议文档</div>
          </div>
          <div class="meeting-page__actions">
            <el-button icon="Refresh" @click="getList">刷新</el-button>
            <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['oa:meeting:add']">新建会议</el-button>
          </div>
        </div>
      </template>

      <el-table v-loading="loading" border :data="meetingList" @selection-change="handleSelectionChange">
        <el-table-column label="序号" type="index" width="70" align="center" />
        <el-table-column label="会议主题" min-width="180" show-overflow-tooltip>
          <template #default="{ row }">
            <div>{{ row.meetingSubject || '-' }}</div>
            <div class="meeting-table__sub">{{ row.meetingIntro || '-' }}</div>
          </template>
        </el-table-column>
        <el-table-column label="组织者" align="center" prop="organizerUserName" min-width="110" />
        <el-table-column label="地点" align="center" prop="meetingLocation" min-width="130" show-overflow-tooltip />
        <el-table-column label="会议时间" align="center" min-width="150">
          <template #default="{ row }">
            <div>{{ formatMeetingTime(row.meetingStartTime) }}</div>
            <div class="meeting-table__sub">时长: {{ formatDuration(row.estimatedDurationMinutes) }}</div>
          </template>
        </el-table-column>
        <el-table-column label="参会响应" align="center" min-width="160">
          <template #default="{ row }">
            <div class="meeting-response__count">共 {{ row.attendeeCount || 0 }} 人</div>
            <div class="meeting-table__sub">已回复 {{ row.repliedCount || 0 }} / 待回复 {{ row.pendingCount || 0 }}</div>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" fixed="right" width="160">
          <template #default="{ row }">
            <el-button link type="primary" @click="handleView(row)" v-hasPermi="['oa:meeting:query']">详情</el-button>
            <el-button link type="primary" @click="handleUpdate(row)" v-hasPermi="['oa:meeting:edit']">编辑</el-button>
            <el-button link type="danger" @click="handleDelete(row)" v-hasPermi="['oa:meeting:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <el-dialog :title="dialog.title" v-model="dialog.visible" width="760px" append-to-body destroy-on-close>
      <div v-if="isViewMode" class="meeting-detail">
        <div class="meeting-detail__block">
          <div class="meeting-detail__title">基本信息</div>
          <div class="meeting-detail__divider"></div>
          <div class="meeting-detail__grid">
            <div class="meeting-detail__cell">
              <span class="meeting-detail__label">会议主题：</span>
              <span class="meeting-detail__value">{{ form.meetingSubject || '-' }}</span>
            </div>
            <div class="meeting-detail__cell">
              <span class="meeting-detail__label">组织者：</span>
              <span class="meeting-detail__value">{{ form.organizerUserName || '-' }}</span>
            </div>
            <div class="meeting-detail__cell">
              <span class="meeting-detail__label">会议地点：</span>
              <span class="meeting-detail__value">{{ form.meetingLocation || '-' }}</span>
            </div>
            <div class="meeting-detail__cell">
              <span class="meeting-detail__label">会议时间：</span>
              <span class="meeting-detail__value">{{ formatDetailMeetingRange(form.meetingStartTime, form.estimatedDurationMinutes) }}</span>
            </div>
            <div class="meeting-detail__cell">
              <span class="meeting-detail__label">会议时长：</span>
              <span class="meeting-detail__value">{{ formatDuration(form.estimatedDurationMinutes) }}</span>
            </div>
            <div class="meeting-detail__cell">
              <span class="meeting-detail__label">提醒设置：</span>
              <span class="meeting-detail__value">{{ remindLabel(form.remindBeforeMinutes) }}</span>
            </div>
          </div>
          <div class="meeting-detail__intro-wrap">
            <div class="meeting-detail__label">会议简介：</div>
            <div class="meeting-detail__intro-box">{{ form.meetingIntro || '—' }}</div>
          </div>
        </div>

        <div class="meeting-detail__block meeting-detail__block--mt">
          <div class="meeting-detail__title">参与人员状态</div>
          <div class="meeting-detail__divider"></div>
          <div class="meeting-detail__summary">
            已回复 {{ viewAttendeeStats.agreed }} 人，已拒绝 {{ viewAttendeeStats.declined }} 人，待回复 {{ viewAttendeeStats.pending }} 人
          </div>
          <div class="meeting-detail__participants">
            <template v-if="viewAttendeeRows.length">
              <div
                v-for="(row, idx) in viewAttendeeRows"
                :key="row.id || row.userId || idx"
                class="meeting-detail__participant"
              >
                <span class="meeting-detail__participant-name">{{ row.displayName }}</span>
                <span
                  class="meeting-detail__badge"
                  :class="{
                    'is-pending': row.replyStatus === 1 || row.replyStatus == null,
                    'is-agreed': row.replyStatus === 2,
                    'is-rejected': row.replyStatus === 3
                  }"
                >{{ row.statusLabel }}</span>
              </div>
            </template>
            <div v-else class="meeting-detail__empty">暂无参会人员</div>
          </div>
        </div>
      </div>

      <el-form v-else ref="meetingFormRef" :model="form" :rules="rules" label-width="110px">
        <el-form-item label="会议主题" prop="meetingSubject">
          <el-input v-model="form.meetingSubject" placeholder="请输入会议主题" maxlength="50" show-word-limit />
        </el-form-item>
        <el-form-item label="会议简介" prop="meetingIntro">
          <el-input v-model="form.meetingIntro" type="textarea" :rows="4" placeholder="会议简介"
            maxlength="500" show-word-limit />
        </el-form-item>
        <el-form-item label="会议地点" prop="meetingLocation">
          <el-input v-model="form.meetingLocation" placeholder="请输入会议地点" maxlength="100" show-word-limit />
        </el-form-item>
        <el-form-item label="预计时长(分钟)" prop="estimatedDurationMinutes">
          <el-input-number v-model="form.estimatedDurationMinutes" :min="1" :step="1" class="meeting-duration-input" />
        </el-form-item>
        <el-form-item label="会议时间" prop="meetingStartTime">
          <el-date-picker v-model="form.meetingStartTime" type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择会议时间" class="w-full" />
        </el-form-item>
        <el-form-item label="会前提醒" prop="remindBeforeMinutes">
          <el-select v-model="form.remindBeforeMinutes" placeholder="请选择会前提醒" class="w-full">
            <el-option v-for="item in remindOptions" :key="String(item.value)" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="会议组织者" prop="organizerUserName">
          <el-input v-model="form.organizerUserName" disabled />
        </el-form-item>
        <el-form-item label="参会人员" prop="attendeeUserIds">
          <div class="meeting-attendee-box">
            <div class="meeting-attendee-box__tags">
              <el-tag v-for="user in attendeeUsers" :key="user.userId" closable class="meeting-attendee-tag"
                @close="handleRemoveAttendee(user.userId)">
                {{ user.nickName || user.userName }}
              </el-tag>
              <span v-if="!attendeeUsers.length" class="meeting-attendee-box__placeholder">请选择参会人员</span>
            </div>
            <el-button link type="primary" @click="openAttendeeSelector">选择</el-button>
          </div>
        </el-form-item>
      </el-form>

      <template #footer>
        <div class="dialog-footer">
          <template v-if="isViewMode">
            <el-button type="primary" @click="cancel">关 闭</el-button>
          </template>
          <template v-else>
            <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
            <el-button @click="cancel">取 消</el-button>
          </template>
        </div>
      </template>
    </el-dialog>

    <UserSelect ref="attendeeSelectRef" :multiple="true" :data="form.attendeeUserIds" @confirm-call-back="handleAttendeeSelect" />
  </div>
</template>

<script setup name="Meeting">
import { optionSelect } from '@/api/system/user';
import { listMeeting, getMeeting, delMeeting, addMeeting, updateMeeting } from '@/api/app/oa/meeting';
import { listMeetingAttendee } from '@/api/app/oa/meetingAttendee';
import UserSelect from '@/components/UserSelect';
import { useUserStore } from '@/store/modules/user';

const { proxy } = getCurrentInstance();
const userStore = useUserStore();

const remindOptions = [
  { label: '无', value: null },
  { label: '5分钟前', value: 5 },
  { label: '10分钟前', value: 10 },
  { label: '15分钟前', value: 15 },
  { label: '30分钟前', value: 30 },
  { label: '60分钟前', value: 60 }
];

const createInitFormData = () => ({
  id: undefined,
  meetingSubject: '',
  meetingIntro: '',
  meetingLocation: '',
  estimatedDurationMinutes: 1,
  meetingStartTime: undefined,
  remindBeforeMinutes: 5,
  organizerUserId: userStore.userId || undefined,
  organizerUserName: userStore.nickname || userStore.userName || '',
  attendeeUserIds: [],
  meetingStatus: undefined,
  remark: ''
});

const meetingList = ref([]);
const attendeeUsers = ref([]);
/** 详情弹窗：参会人员行（含展示名与状态文案） */
const viewAttendeeRows = ref([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref([]);
const total = ref(0);

const queryFormRef = ref();
const meetingFormRef = ref();
const attendeeSelectRef = ref();

const dialog = reactive({
  visible: false,
  title: '',
  mode: 'add'
});

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  meetingSubject: ''
});

const form = reactive(createInitFormData());

const rules = {
  meetingSubject: [{ required: true, message: '请输入会议主题', trigger: 'blur' }],
  meetingLocation: [{ required: true, message: '请输入会议地点', trigger: 'blur' }],
  estimatedDurationMinutes: [{ required: true, message: '请输入预计时长(分钟)', trigger: 'change' }],
  meetingStartTime: [{ required: true, message: '请选择会议时间', trigger: 'change' }],
  attendeeUserIds: [{ required: true, message: '请选择参会人员', trigger: 'change' }]
};

const isViewMode = computed(() => dialog.mode === 'view');

const viewAttendeeStats = computed(() => {
  const rows = viewAttendeeRows.value;
  let agreed = 0;
  let declined = 0;
  let pending = 0;
  for (const r of rows) {
    const s = r.replyStatus;
    if (s === 3) {
      declined += 1;
    } else if (s === 2) {
      agreed += 1;
    } else {
      pending += 1;
    }
  }
  return { agreed, declined, pending };
});

const remindLabel = (val) => {
  const hit = remindOptions.find((o) => (o.value === null || o.value === undefined ? val == null : o.value === val));
  return hit?.label ?? '无';
};

const mapReplyStatusLabel = (status) => {
  if (status === 2) {
    return '已回复';
  }
  if (status === 3) {
    return '已拒绝';
  }
  return '待回复';
};

const formatDetailMeetingRange = (start, durationMin) => {
  if (!start) {
    return '-';
  }
  const raw = typeof start === 'string' ? start.replace(/-/g, '/') : start;
  const d = new Date(raw);
  if (Number.isNaN(d.getTime())) {
    return '-';
  }
  const mins = Number(durationMin || 0);
  const end = new Date(d.getTime() + mins * 60000);
  const datePart = proxy?.parseTime(d, '{y}/{m}/{d}周{a}');
  const startPart = proxy?.parseTime(d, '{h}:{i}');
  const endPart = proxy?.parseTime(end, '{h}:{i}');
  return `${datePart}-${startPart} - ${endPart}`;
};

const loadViewAttendees = async (meetingId) => {
  viewAttendeeRows.value = [];
  if (!meetingId) {
    return;
  }
  const res = await listMeetingAttendee({
    meetingId,
    pageNum: 1,
    pageSize: 999
  });
  const rows = res.rows || [];
  const userIds = rows.map((r) => r.userId).filter(Boolean);
  let nameById = {};
  if (userIds.length) {
    const userRes = await optionSelect(userIds);
    (userRes.data || []).forEach((u) => {
      nameById[u.userId] = u.nickName || u.userName || '';
    });
  }
  viewAttendeeRows.value = rows.map((r) => ({
    ...r,
    displayName: nameById[r.userId] || (r.userId != null ? `用户${r.userId}` : '-'),
    statusLabel: mapReplyStatusLabel(r.replyStatus)
  }));
};

const formatDuration = (min) => {
  const value = Number(min || 0);
  const hour = Math.floor(value / 60);
  const minutes = value % 60;
  if (hour === 0) {
    return `${minutes}分钟`;
  }
  if (minutes === 0) {
    return `${hour}小时`;
  }
  return `${hour}小时${minutes}分钟`;
};

const formatMeetingTime = (value) => (value ? proxy?.parseTime(value, '{y}/{m}/{d} {h}:{i}') : '-');

const reset = () => {
  Object.assign(form, createInitFormData());
  attendeeUsers.value = [];
  viewAttendeeRows.value = [];
  meetingFormRef.value?.resetFields();
};

const loadAttendeeUsers = async (userIds = []) => {
  if (!userIds.length) {
    attendeeUsers.value = [];
    return;
  }
  const res = await optionSelect(userIds);
  attendeeUsers.value = res.data || [];
};

const loadMeetingDetail = async (id) => {
  const res = await getMeeting(id);
  Object.assign(form, createInitFormData(), res.data, {
    attendeeUserIds: res.data?.attendeeUserIds || []
  });
  await loadAttendeeUsers(form.attendeeUserIds);
};

const getList = async () => {
  loading.value = true;
  try {
    const res = await listMeeting(queryParams);
    meetingList.value = res.rows || [];
    total.value = res.total || 0;
  } finally {
    loading.value = false;
  }
};

const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};

const resetQuery = () => {
  queryFormRef.value?.resetFields();
  queryParams.pageNum = 1;
  getList();
};

const handleSelectionChange = (selection) => {
  ids.value = selection.map((item) => item.id);
};

const handleAdd = () => {
  reset();
  dialog.mode = 'add';
  dialog.title = '新增会议';
  dialog.visible = true;
};

const handleView = async (row) => {
  reset();
  await loadMeetingDetail(row.id);
  await loadViewAttendees(row.id);
  dialog.mode = 'view';
  dialog.title = '会议详情';
  dialog.visible = true;
};

const handleUpdate = async (row) => {
  reset();
  const id = row?.id || ids.value[0];
  await loadMeetingDetail(id);
  dialog.mode = 'edit';
  dialog.title = '编辑会议';
  dialog.visible = true;
};

const openAttendeeSelector = () => {
  attendeeSelectRef.value?.open?.();
};

const handleAttendeeSelect = (users) => {
  attendeeUsers.value = Array.isArray(users) ? users : [];
  form.attendeeUserIds = attendeeUsers.value.map((item) => item.userId);
};

const handleRemoveAttendee = (userId) => {
  attendeeUsers.value = attendeeUsers.value.filter((item) => item.userId !== userId);
  form.attendeeUserIds = attendeeUsers.value.map((item) => item.userId);
};

const cancel = () => {
  dialog.visible = false;
  reset();
};

const submitForm = () => {
  form.organizerUserId = userStore.userId || form.organizerUserId;
  form.organizerUserName = userStore.nickname || userStore.userName || form.organizerUserName;
  meetingFormRef.value?.validate(async (valid) => {
    if (!valid) {
      return;
    }
    buttonLoading.value = true;
    try {
      const submitData = {
        ...form,
        attendeeUserIds: form.attendeeUserIds || []
      };
      if (submitData.id) {
        await updateMeeting(submitData);
      } else {
        await addMeeting(submitData);
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    } finally {
      buttonLoading.value = false;
    }
  });
};

const handleDelete = async (row) => {
  const targetIds = row?.id || ids.value;
  if (!targetIds || (Array.isArray(targetIds) && !targetIds.length)) {
    return;
  }
  await proxy?.$modal.confirm('是否确认删除该会议？');
  await delMeeting(targetIds);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

onMounted(() => {
  getList();
});
</script>

<style scoped>
.meeting-page__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
}

.meeting-page__title {
  font-size: 16px;
  font-weight: 600;
  color: #1f2937;
}

.meeting-page__subtitle {
  margin-top: 4px;
  font-size: 12px;
  color: #94a3b8;
}

.meeting-page__actions {
  display: flex;
  gap: 12px;
}

.meeting-table__sub {
  margin-top: 6px;
  font-size: 12px;
  color: #94a3b8;
}

.meeting-response__count {
  font-weight: 600;
  color: #0f172a;
}

.meeting-duration-input {
  width: 100%;
}

.meeting-attendee-box {
  min-height: 40px;
  width: 100%;
  padding: 6px 12px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
  background: #fff;
}

.meeting-attendee-box__tags {
  display: flex;
  align-items: center;
  gap: 6px;
  flex-wrap: wrap;
  min-height: 26px;
}

.meeting-attendee-box__placeholder {
  color: #c0c4cc;
  font-size: 14px;
}

.meeting-attendee-tag {
  margin: 2px 0;
}

.meeting-detail__block--mt {
  margin-top: 24px;
}

.meeting-detail__title {
  font-size: 15px;
  font-weight: 600;
  color: #1f2937;
}

.meeting-detail__divider {
  height: 1px;
  background: #e5e7eb;
  margin: 12px 0 16px;
}

.meeting-detail__grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 14px 24px;
}

.meeting-detail__cell {
  font-size: 14px;
  color: #334155;
  line-height: 1.5;
}

.meeting-detail__label {
  color: #64748b;
}

.meeting-detail__value {
  color: #0f172a;
}

.meeting-detail__intro-wrap {
  margin-top: 16px;
}

.meeting-detail__intro-wrap .meeting-detail__label {
  display: block;
  margin-bottom: 8px;
  font-size: 14px;
  color: #64748b;
}

.meeting-detail__intro-box {
  min-height: 72px;
  padding: 10px 12px;
  background: #f3f4f6;
  border-radius: 4px;
  font-size: 14px;
  color: #334155;
  line-height: 1.6;
  white-space: pre-wrap;
  word-break: break-word;
}

.meeting-detail__summary {
  padding: 10px 12px 10px 14px;
  margin-bottom: 16px;
  background: #e6f7ff;
  border-left: 4px solid #1890ff;
  border-radius: 2px;
  font-size: 14px;
  color: #0958d9;
  line-height: 1.5;
}

.meeting-detail__participants {
  border: 1px solid #e5e7eb;
  border-radius: 4px;
  overflow: hidden;
}

.meeting-detail__participant {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 12px 14px;
  border-bottom: 1px solid #e5e7eb;
  font-size: 14px;
}

.meeting-detail__participant:last-child {
  border-bottom: none;
}

.meeting-detail__participant-name {
  color: #0f172a;
}

.meeting-detail__badge {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 4px;
  font-size: 12px;
  background: #f1f5f9;
  color: #64748b;
}

.meeting-detail__badge.is-agreed {
  background: #ecfdf5;
  color: #047857;
}

.meeting-detail__badge.is-rejected {
  background: #fef2f2;
  color: #b91c1c;
}

.meeting-detail__empty {
  padding: 16px;
  text-align: center;
  color: #94a3b8;
  font-size: 14px;
}
</style>