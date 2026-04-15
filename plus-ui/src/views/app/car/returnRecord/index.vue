<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="出车申请ID" prop="applyId">
              <el-input v-model="queryParams.applyId" placeholder="请输入出车申请ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="申请编号" prop="applyNo">
              <el-input v-model="queryParams.applyNo" placeholder="请输入申请编号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="车辆ID" prop="vehicleId">
              <el-input v-model="queryParams.vehicleId" placeholder="请输入车辆ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="驾驶员ID" prop="driverUserId">
              <el-input v-model="queryParams.driverUserId" placeholder="请输入驾驶员ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="实际还车时间" prop="actualReturnTime">
              <el-date-picker clearable
                v-model="queryParams.actualReturnTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择实际还车时间"
              />
            </el-form-item>
            <el-form-item label="实际行驶里程" prop="actualMileage">
              <el-input v-model="queryParams.actualMileage" placeholder="请输入实际行驶里程" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="过路费(元)" prop="tollFee">
              <el-input v-model="queryParams.tollFee" placeholder="请输入过路费(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="停车费(元)" prop="parkingFee">
              <el-input v-model="queryParams.parkingFee" placeholder="请输入停车费(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="维修费用(元)" prop="maintenanceFee">
              <el-input v-model="queryParams.maintenanceFee" placeholder="请输入维修费用(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="洗车费用(元)" prop="carWashFee">
              <el-input v-model="queryParams.carWashFee" placeholder="请输入洗车费用(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="其他费用(元)" prop="otherFee">
              <el-input v-model="queryParams.otherFee" placeholder="请输入其他费用(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="其他费用备注" prop="otherFeeRemark">
              <el-input v-model="queryParams.otherFeeRemark" placeholder="请输入其他费用备注" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="总费用(元)" prop="totalFee">
              <el-input v-model="queryParams.totalFee" placeholder="请输入总费用(元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="车辆状况字典项ID" prop="vehicleConditionId">
              <el-input v-model="queryParams.vehicleConditionId" placeholder="请输入车辆状况字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="还车人ID" prop="returnUserId">
              <el-input v-model="queryParams.returnUserId" placeholder="请输入还车人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="损坏描述" prop="damageDesc">
              <el-input v-model="queryParams.damageDesc" placeholder="请输入损坏描述" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['car:returnRecord:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['car:returnRecord:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['car:returnRecord:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['car:returnRecord:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="returnRecordList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="出车申请ID" align="center" prop="applyId" />
        <el-table-column label="申请编号" align="center" prop="applyNo" />
        <el-table-column label="车辆ID" align="center" prop="vehicleId" />
        <el-table-column label="驾驶员ID" align="center" prop="driverUserId" />
        <el-table-column label="实际还车时间" align="center" prop="actualReturnTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.actualReturnTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="实际行驶里程" align="center" prop="actualMileage" />
        <el-table-column label="过路费(元)" align="center" prop="tollFee" />
        <el-table-column label="停车费(元)" align="center" prop="parkingFee" />
        <el-table-column label="维修费用(元)" align="center" prop="maintenanceFee" />
        <el-table-column label="洗车费用(元)" align="center" prop="carWashFee" />
        <el-table-column label="其他费用(元)" align="center" prop="otherFee" />
        <el-table-column label="其他费用备注" align="center" prop="otherFeeRemark" />
        <el-table-column label="总费用(元)" align="center" prop="totalFee" />
        <el-table-column label="车辆状况字典项ID" align="center" prop="vehicleConditionId" />
        <el-table-column label="还车人ID" align="center" prop="returnUserId" />
        <el-table-column label="损坏描述" align="center" prop="damageDesc" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['car:returnRecord:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['car:returnRecord:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改还车登记对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="returnRecordFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="出车申请ID" prop="applyId">
          <el-input v-model="form.applyId" placeholder="请输入出车申请ID" />
        </el-form-item>
        <el-form-item label="申请编号" prop="applyNo">
          <el-input v-model="form.applyNo" placeholder="请输入申请编号" />
        </el-form-item>
        <el-form-item label="车辆ID" prop="vehicleId">
          <el-input v-model="form.vehicleId" placeholder="请输入车辆ID" />
        </el-form-item>
        <el-form-item label="驾驶员ID" prop="driverUserId">
          <el-input v-model="form.driverUserId" placeholder="请输入驾驶员ID" />
        </el-form-item>
        <el-form-item label="实际还车时间" prop="actualReturnTime">
          <el-date-picker clearable
            v-model="form.actualReturnTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择实际还车时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="实际行驶里程" prop="actualMileage">
          <el-input v-model="form.actualMileage" placeholder="请输入实际行驶里程" />
        </el-form-item>
        <el-form-item label="过路费(元)" prop="tollFee">
          <el-input v-model="form.tollFee" placeholder="请输入过路费(元)" />
        </el-form-item>
        <el-form-item label="停车费(元)" prop="parkingFee">
          <el-input v-model="form.parkingFee" placeholder="请输入停车费(元)" />
        </el-form-item>
        <el-form-item label="维修费用(元)" prop="maintenanceFee">
          <el-input v-model="form.maintenanceFee" placeholder="请输入维修费用(元)" />
        </el-form-item>
        <el-form-item label="洗车费用(元)" prop="carWashFee">
          <el-input v-model="form.carWashFee" placeholder="请输入洗车费用(元)" />
        </el-form-item>
        <el-form-item label="其他费用(元)" prop="otherFee">
          <el-input v-model="form.otherFee" placeholder="请输入其他费用(元)" />
        </el-form-item>
        <el-form-item label="其他费用备注" prop="otherFeeRemark">
            <el-input v-model="form.otherFeeRemark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="总费用(元)" prop="totalFee">
          <el-input v-model="form.totalFee" placeholder="请输入总费用(元)" />
        </el-form-item>
        <el-form-item label="车辆状况字典项ID" prop="vehicleConditionId">
          <el-input v-model="form.vehicleConditionId" placeholder="请输入车辆状况字典项ID" />
        </el-form-item>
        <el-form-item label="还车人ID" prop="returnUserId">
          <el-input v-model="form.returnUserId" placeholder="请输入还车人ID" />
        </el-form-item>
        <el-form-item label="损坏描述" prop="damageDesc">
            <el-input v-model="form.damageDesc" type="textarea" placeholder="请输入内容" />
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

<script setup name="ReturnRecord" lang="ts">
import { listReturnRecord, getReturnRecord, delReturnRecord, addReturnRecord, updateReturnRecord } from '@/api/car/returnRecord';
import { ReturnRecordVO, ReturnRecordQuery, ReturnRecordForm } from '@/api/car/returnRecord/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const returnRecordList = ref<ReturnRecordVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const returnRecordFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: ReturnRecordForm = {
  id: undefined,
  applyId: undefined,
  applyNo: undefined,
  vehicleId: undefined,
  driverUserId: undefined,
  actualReturnTime: undefined,
  actualMileage: undefined,
  tollFee: undefined,
  parkingFee: undefined,
  maintenanceFee: undefined,
  carWashFee: undefined,
  otherFee: undefined,
  otherFeeRemark: undefined,
  totalFee: undefined,
  vehicleConditionId: undefined,
  returnUserId: undefined,
  damageDesc: undefined,
  remark: undefined,
}
const data = reactive<PageData<ReturnRecordForm, ReturnRecordQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    applyId: undefined,
    applyNo: undefined,
    vehicleId: undefined,
    driverUserId: undefined,
    actualReturnTime: undefined,
    actualMileage: undefined,
    tollFee: undefined,
    parkingFee: undefined,
    maintenanceFee: undefined,
    carWashFee: undefined,
    otherFee: undefined,
    otherFeeRemark: undefined,
    totalFee: undefined,
    vehicleConditionId: undefined,
    returnUserId: undefined,
    damageDesc: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询还车登记列表 */
const getList = async () => {
  loading.value = true;
  const res = await listReturnRecord(queryParams.value);
  returnRecordList.value = res.rows;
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
  returnRecordFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: ReturnRecordVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加还车登记";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: ReturnRecordVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getReturnRecord(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改还车登记";
}

/** 提交按钮 */
const submitForm = () => {
  returnRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateReturnRecord(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addReturnRecord(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: ReturnRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除还车登记编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delReturnRecord(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('car/returnRecord/export', {
    ...queryParams.value
  }, `returnRecord_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
