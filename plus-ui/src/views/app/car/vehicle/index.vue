<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="车牌号" prop="plateNo">
              <el-input v-model="queryParams.plateNo" placeholder="请输入车牌号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="品牌型号" prop="brandModel">
              <el-input v-model="queryParams.brandModel" placeholder="请输入品牌型号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="车辆类型字典项ID" prop="vehicleTypeId">
              <el-input v-model="queryParams.vehicleTypeId" placeholder="请输入车辆类型字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="燃料类型字典项ID" prop="fuelTypeId">
              <el-input v-model="queryParams.fuelTypeId" placeholder="请输入燃料类型字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="购买日期" prop="purchaseDate">
              <el-date-picker clearable
                v-model="queryParams.purchaseDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择购买日期"
              />
            </el-form-item>
            <el-form-item label="座位数" prop="seatCount">
              <el-input v-model="queryParams.seatCount" placeholder="请输入座位数" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="发动机号" prop="engineNo">
              <el-input v-model="queryParams.engineNo" placeholder="请输入发动机号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="车架号" prop="frameNo">
              <el-input v-model="queryParams.frameNo" placeholder="请输入车架号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="使用部门ID" prop="useDeptId">
              <el-input v-model="queryParams.useDeptId" placeholder="请输入使用部门ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="当前里程" prop="currentMileage">
              <el-input v-model="queryParams.currentMileage" placeholder="请输入当前里程" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="保险公司" prop="insuranceCompany">
              <el-input v-model="queryParams.insuranceCompany" placeholder="请输入保险公司" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="保险单号" prop="insurancePolicyNo">
              <el-input v-model="queryParams.insurancePolicyNo" placeholder="请输入保险单号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="保险到期日期" prop="insuranceExpireDate">
              <el-date-picker clearable
                v-model="queryParams.insuranceExpireDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择保险到期日期"
              />
            </el-form-item>
            <el-form-item label="年检日期" prop="annualInspectionDate">
              <el-date-picker clearable
                v-model="queryParams.annualInspectionDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择年检日期"
              />
            </el-form-item>
            <el-form-item label="下次年检日期" prop="nextAnnualInspectionDate">
              <el-date-picker clearable
                v-model="queryParams.nextAnnualInspectionDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择下次年检日期"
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['car:vehicle:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['car:vehicle:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['car:vehicle:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['car:vehicle:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="vehicleList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="车牌号" align="center" prop="plateNo" />
        <el-table-column label="品牌型号" align="center" prop="brandModel" />
        <el-table-column label="车辆类型字典项ID" align="center" prop="vehicleTypeId" />
        <el-table-column label="燃料类型字典项ID" align="center" prop="fuelTypeId" />
        <el-table-column label="购买日期" align="center" prop="purchaseDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.purchaseDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="座位数" align="center" prop="seatCount" />
        <el-table-column label="发动机号" align="center" prop="engineNo" />
        <el-table-column label="车架号" align="center" prop="frameNo" />
        <el-table-column label="使用部门ID" align="center" prop="useDeptId" />
        <el-table-column label="当前里程" align="center" prop="currentMileage" />
        <el-table-column label="保险公司" align="center" prop="insuranceCompany" />
        <el-table-column label="保险单号" align="center" prop="insurancePolicyNo" />
        <el-table-column label="保险到期日期" align="center" prop="insuranceExpireDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.insuranceExpireDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="年检日期" align="center" prop="annualInspectionDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.annualInspectionDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="下次年检日期" align="center" prop="nextAnnualInspectionDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.nextAnnualInspectionDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="车辆状态 1:正常 2:使用中 3:维修中 4:停用" align="center" prop="vehicleStatus" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['car:vehicle:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['car:vehicle:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改车辆主对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="vehicleFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="车牌号" prop="plateNo">
          <el-input v-model="form.plateNo" placeholder="请输入车牌号" />
        </el-form-item>
        <el-form-item label="品牌型号" prop="brandModel">
          <el-input v-model="form.brandModel" placeholder="请输入品牌型号" />
        </el-form-item>
        <el-form-item label="车辆类型字典项ID" prop="vehicleTypeId">
          <el-input v-model="form.vehicleTypeId" placeholder="请输入车辆类型字典项ID" />
        </el-form-item>
        <el-form-item label="燃料类型字典项ID" prop="fuelTypeId">
          <el-input v-model="form.fuelTypeId" placeholder="请输入燃料类型字典项ID" />
        </el-form-item>
        <el-form-item label="购买日期" prop="purchaseDate">
          <el-date-picker clearable
            v-model="form.purchaseDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择购买日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="座位数" prop="seatCount">
          <el-input v-model="form.seatCount" placeholder="请输入座位数" />
        </el-form-item>
        <el-form-item label="发动机号" prop="engineNo">
          <el-input v-model="form.engineNo" placeholder="请输入发动机号" />
        </el-form-item>
        <el-form-item label="车架号" prop="frameNo">
          <el-input v-model="form.frameNo" placeholder="请输入车架号" />
        </el-form-item>
        <el-form-item label="使用部门ID" prop="useDeptId">
          <el-input v-model="form.useDeptId" placeholder="请输入使用部门ID" />
        </el-form-item>
        <el-form-item label="当前里程" prop="currentMileage">
          <el-input v-model="form.currentMileage" placeholder="请输入当前里程" />
        </el-form-item>
        <el-form-item label="保险公司" prop="insuranceCompany">
          <el-input v-model="form.insuranceCompany" placeholder="请输入保险公司" />
        </el-form-item>
        <el-form-item label="保险单号" prop="insurancePolicyNo">
          <el-input v-model="form.insurancePolicyNo" placeholder="请输入保险单号" />
        </el-form-item>
        <el-form-item label="保险到期日期" prop="insuranceExpireDate">
          <el-date-picker clearable
            v-model="form.insuranceExpireDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择保险到期日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="年检日期" prop="annualInspectionDate">
          <el-date-picker clearable
            v-model="form.annualInspectionDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择年检日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="下次年检日期" prop="nextAnnualInspectionDate">
          <el-date-picker clearable
            v-model="form.nextAnnualInspectionDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择下次年检日期">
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

<script setup name="Vehicle" lang="ts">
import { listVehicle, getVehicle, delVehicle, addVehicle, updateVehicle } from '@/api/car/vehicle';
import { VehicleVO, VehicleQuery, VehicleForm } from '@/api/car/vehicle/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const vehicleList = ref<VehicleVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const vehicleFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: VehicleForm = {
  id: undefined,
  plateNo: undefined,
  brandModel: undefined,
  vehicleTypeId: undefined,
  fuelTypeId: undefined,
  purchaseDate: undefined,
  seatCount: undefined,
  engineNo: undefined,
  frameNo: undefined,
  useDeptId: undefined,
  currentMileage: undefined,
  insuranceCompany: undefined,
  insurancePolicyNo: undefined,
  insuranceExpireDate: undefined,
  annualInspectionDate: undefined,
  nextAnnualInspectionDate: undefined,
  vehicleStatus: undefined,
  remark: undefined,
}
const data = reactive<PageData<VehicleForm, VehicleQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    plateNo: undefined,
    brandModel: undefined,
    vehicleTypeId: undefined,
    fuelTypeId: undefined,
    purchaseDate: undefined,
    seatCount: undefined,
    engineNo: undefined,
    frameNo: undefined,
    useDeptId: undefined,
    currentMileage: undefined,
    insuranceCompany: undefined,
    insurancePolicyNo: undefined,
    insuranceExpireDate: undefined,
    annualInspectionDate: undefined,
    nextAnnualInspectionDate: undefined,
    vehicleStatus: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    plateNo: [
      { required: true, message: "车牌号不能为空", trigger: "blur" }
    ],
    brandModel: [
      { required: true, message: "品牌型号不能为空", trigger: "blur" }
    ],
    vehicleStatus: [
      { required: true, message: "车辆状态 1:正常 2:使用中 3:维修中 4:停用不能为空", trigger: "change" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询车辆主列表 */
const getList = async () => {
  loading.value = true;
  const res = await listVehicle(queryParams.value);
  vehicleList.value = res.rows;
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
  vehicleFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: VehicleVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加车辆主";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: VehicleVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getVehicle(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改车辆主";
}

/** 提交按钮 */
const submitForm = () => {
  vehicleFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateVehicle(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addVehicle(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: VehicleVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除车辆主编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delVehicle(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('car/vehicle/export', {
    ...queryParams.value
  }, `vehicle_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
