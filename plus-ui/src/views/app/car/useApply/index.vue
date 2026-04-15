<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="申请编号" prop="applyNo">
              <el-input v-model="queryParams.applyNo" placeholder="请输入申请编号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="申请用车单位ID" prop="applyVehicleDeptId">
              <el-input v-model="queryParams.applyVehicleDeptId" placeholder="请输入申请用车单位ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="申请日期" prop="applyDate">
              <el-date-picker clearable
                v-model="queryParams.applyDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择申请日期"
              />
            </el-form-item>
            <el-form-item label="用车开始时间" prop="useStartTime">
              <el-date-picker clearable
                v-model="queryParams.useStartTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择用车开始时间"
              />
            </el-form-item>
            <el-form-item label="用车结束时间" prop="useEndTime">
              <el-date-picker clearable
                v-model="queryParams.useEndTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择用车结束时间"
              />
            </el-form-item>
            <el-form-item label="申请人ID" prop="applicantUserId">
              <el-input v-model="queryParams.applicantUserId" placeholder="请输入申请人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="申请单位负责人ID" prop="applyDeptLeaderId">
              <el-input v-model="queryParams.applyDeptLeaderId" placeholder="请输入申请单位负责人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="分管队领导ID" prop="branchLeaderId">
              <el-input v-model="queryParams.branchLeaderId" placeholder="请输入分管队领导ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="用车事由" prop="useReason">
              <el-input v-model="queryParams.useReason" placeholder="请输入用车事由" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="派车部门ID" prop="dispatchDeptId">
              <el-input v-model="queryParams.dispatchDeptId" placeholder="请输入派车部门ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="派车部门负责人审批人ID" prop="dispatchApproverUserId">
              <el-input v-model="queryParams.dispatchApproverUserId" placeholder="请输入派车部门负责人审批人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="起止及途经地点" prop="routeDesc">
              <el-input v-model="queryParams.routeDesc" placeholder="请输入起止及途经地点" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="行驶公里数" prop="plannedMileage">
              <el-input v-model="queryParams.plannedMileage" placeholder="请输入行驶公里数" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="车辆ID" prop="vehicleId">
              <el-input v-model="queryParams.vehicleId" placeholder="请输入车辆ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="驾驶员ID" prop="driverUserId">
              <el-input v-model="queryParams.driverUserId" placeholder="请输入驾驶员ID" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['car:useApply:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['car:useApply:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['car:useApply:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['car:useApply:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="useApplyList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="申请编号" align="center" prop="applyNo" />
        <el-table-column label="申请用车单位ID" align="center" prop="applyVehicleDeptId" />
        <el-table-column label="申请日期" align="center" prop="applyDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.applyDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="用车开始时间" align="center" prop="useStartTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.useStartTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="用车结束时间" align="center" prop="useEndTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.useEndTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="申请人ID" align="center" prop="applicantUserId" />
        <el-table-column label="申请单位负责人ID" align="center" prop="applyDeptLeaderId" />
        <el-table-column label="分管队领导ID" align="center" prop="branchLeaderId" />
        <el-table-column label="用车事由" align="center" prop="useReason" />
        <el-table-column label="派车部门ID" align="center" prop="dispatchDeptId" />
        <el-table-column label="派车部门负责人审批人ID" align="center" prop="dispatchApproverUserId" />
        <el-table-column label="起止及途经地点" align="center" prop="routeDesc" />
        <el-table-column label="行驶公里数" align="center" prop="plannedMileage" />
        <el-table-column label="车辆ID" align="center" prop="vehicleId" />
        <el-table-column label="驾驶员ID" align="center" prop="driverUserId" />
        <el-table-column label="申请状态 1:待审批 2:已审批 3:已派车 4:已完成 5:已取消" align="center" prop="applyStatus" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['car:useApply:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['car:useApply:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改出车申请对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="useApplyFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="申请编号" prop="applyNo">
          <el-input v-model="form.applyNo" placeholder="请输入申请编号" />
        </el-form-item>
        <el-form-item label="申请用车单位ID" prop="applyVehicleDeptId">
          <el-input v-model="form.applyVehicleDeptId" placeholder="请输入申请用车单位ID" />
        </el-form-item>
        <el-form-item label="申请日期" prop="applyDate">
          <el-date-picker clearable
            v-model="form.applyDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择申请日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="用车开始时间" prop="useStartTime">
          <el-date-picker clearable
            v-model="form.useStartTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择用车开始时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="用车结束时间" prop="useEndTime">
          <el-date-picker clearable
            v-model="form.useEndTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择用车结束时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="申请人ID" prop="applicantUserId">
          <el-input v-model="form.applicantUserId" placeholder="请输入申请人ID" />
        </el-form-item>
        <el-form-item label="申请单位负责人ID" prop="applyDeptLeaderId">
          <el-input v-model="form.applyDeptLeaderId" placeholder="请输入申请单位负责人ID" />
        </el-form-item>
        <el-form-item label="分管队领导ID" prop="branchLeaderId">
          <el-input v-model="form.branchLeaderId" placeholder="请输入分管队领导ID" />
        </el-form-item>
        <el-form-item label="用车事由" prop="useReason">
            <el-input v-model="form.useReason" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="派车部门ID" prop="dispatchDeptId">
          <el-input v-model="form.dispatchDeptId" placeholder="请输入派车部门ID" />
        </el-form-item>
        <el-form-item label="派车部门负责人审批人ID" prop="dispatchApproverUserId">
          <el-input v-model="form.dispatchApproverUserId" placeholder="请输入派车部门负责人审批人ID" />
        </el-form-item>
        <el-form-item label="起止及途经地点" prop="routeDesc">
            <el-input v-model="form.routeDesc" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="行驶公里数" prop="plannedMileage">
          <el-input v-model="form.plannedMileage" placeholder="请输入行驶公里数" />
        </el-form-item>
        <el-form-item label="车辆ID" prop="vehicleId">
          <el-input v-model="form.vehicleId" placeholder="请输入车辆ID" />
        </el-form-item>
        <el-form-item label="驾驶员ID" prop="driverUserId">
          <el-input v-model="form.driverUserId" placeholder="请输入驾驶员ID" />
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

<script setup name="UseApply" lang="ts">
import { listUseApply, getUseApply, delUseApply, addUseApply, updateUseApply } from '@/api/car/useApply';
import { UseApplyVO, UseApplyQuery, UseApplyForm } from '@/api/car/useApply/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const useApplyList = ref<UseApplyVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const useApplyFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: UseApplyForm = {
  id: undefined,
  applyNo: undefined,
  applyVehicleDeptId: undefined,
  applyDate: undefined,
  useStartTime: undefined,
  useEndTime: undefined,
  applicantUserId: undefined,
  applyDeptLeaderId: undefined,
  branchLeaderId: undefined,
  useReason: undefined,
  dispatchDeptId: undefined,
  dispatchApproverUserId: undefined,
  routeDesc: undefined,
  plannedMileage: undefined,
  vehicleId: undefined,
  driverUserId: undefined,
  applyStatus: undefined,
  remark: undefined,
}
const data = reactive<PageData<UseApplyForm, UseApplyQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    applyNo: undefined,
    applyVehicleDeptId: undefined,
    applyDate: undefined,
    useStartTime: undefined,
    useEndTime: undefined,
    applicantUserId: undefined,
    applyDeptLeaderId: undefined,
    branchLeaderId: undefined,
    useReason: undefined,
    dispatchDeptId: undefined,
    dispatchApproverUserId: undefined,
    routeDesc: undefined,
    plannedMileage: undefined,
    vehicleId: undefined,
    driverUserId: undefined,
    applyStatus: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    applyStatus: [
      { required: true, message: "申请状态 1:待审批 2:已审批 3:已派车 4:已完成 5:已取消不能为空", trigger: "change" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询出车申请列表 */
const getList = async () => {
  loading.value = true;
  const res = await listUseApply(queryParams.value);
  useApplyList.value = res.rows;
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
  useApplyFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: UseApplyVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加出车申请";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: UseApplyVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getUseApply(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改出车申请";
}

/** 提交按钮 */
const submitForm = () => {
  useApplyFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateUseApply(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addUseApply(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: UseApplyVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除出车申请编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delUseApply(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('car/useApply/export', {
    ...queryParams.value
  }, `useApply_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
