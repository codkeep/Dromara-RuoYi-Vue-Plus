<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="会议ID" prop="meetingId">
              <el-input v-model="queryParams.meetingId" placeholder="请输入会议ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="参会人员ID" prop="userId">
              <el-input v-model="queryParams.userId" placeholder="请输入参会人员ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="回复时间" prop="replyTime">
              <el-date-picker clearable
                v-model="queryParams.replyTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择回复时间"
              />
            </el-form-item>
            <el-form-item label="拒绝原因" prop="rejectReason">
              <el-input v-model="queryParams.rejectReason" placeholder="请输入拒绝原因" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['oa:meetingAttendee:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['oa:meetingAttendee:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['oa:meetingAttendee:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['oa:meetingAttendee:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="meetingAttendeeList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="会议ID" align="center" prop="meetingId" />
        <el-table-column label="参会人员ID" align="center" prop="userId" />
        <el-table-column label="回复状态 1:待回复 2:已同意 3:已拒绝" align="center" prop="replyStatus" />
        <el-table-column label="回复时间" align="center" prop="replyTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.replyTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="拒绝原因" align="center" prop="rejectReason" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['oa:meetingAttendee:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['oa:meetingAttendee:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改会议参会人员对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="meetingAttendeeFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="会议ID" prop="meetingId">
          <el-input v-model="form.meetingId" placeholder="请输入会议ID" />
        </el-form-item>
        <el-form-item label="参会人员ID" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入参会人员ID" />
        </el-form-item>
        <el-form-item label="回复时间" prop="replyTime">
          <el-date-picker clearable
            v-model="form.replyTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择回复时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="拒绝原因" prop="rejectReason">
            <el-input v-model="form.rejectReason" type="textarea" placeholder="请输入内容" />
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

<script setup name="MeetingAttendee" lang="ts">
import { listMeetingAttendee, getMeetingAttendee, delMeetingAttendee, addMeetingAttendee, updateMeetingAttendee } from '@/api/oa/meetingAttendee';
import { MeetingAttendeeVO, MeetingAttendeeQuery, MeetingAttendeeForm } from '@/api/oa/meetingAttendee/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const meetingAttendeeList = ref<MeetingAttendeeVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const meetingAttendeeFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: MeetingAttendeeForm = {
  id: undefined,
  meetingId: undefined,
  userId: undefined,
  replyStatus: undefined,
  replyTime: undefined,
  rejectReason: undefined,
  remark: undefined,
}
const data = reactive<PageData<MeetingAttendeeForm, MeetingAttendeeQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    meetingId: undefined,
    userId: undefined,
    replyStatus: undefined,
    replyTime: undefined,
    rejectReason: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    meetingId: [
      { required: true, message: "会议ID不能为空", trigger: "blur" }
    ],
    userId: [
      { required: true, message: "参会人员ID不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询会议参会人员列表 */
const getList = async () => {
  loading.value = true;
  const res = await listMeetingAttendee(queryParams.value);
  meetingAttendeeList.value = res.rows;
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
  meetingAttendeeFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: MeetingAttendeeVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加会议参会人员";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: MeetingAttendeeVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getMeetingAttendee(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改会议参会人员";
}

/** 提交按钮 */
const submitForm = () => {
  meetingAttendeeFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateMeetingAttendee(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addMeetingAttendee(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: MeetingAttendeeVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除会议参会人员编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delMeetingAttendee(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('oa/meetingAttendee/export', {
    ...queryParams.value
  }, `meetingAttendee_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
