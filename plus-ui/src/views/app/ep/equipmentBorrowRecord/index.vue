<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="资产ID" prop="assetId">
              <el-input v-model="queryParams.assetId" placeholder="请输入资产ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="借用人ID" prop="borrowUserId">
              <el-input v-model="queryParams.borrowUserId" placeholder="请输入借用人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="借用时间" prop="borrowTime">
              <el-date-picker clearable
                v-model="queryParams.borrowTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择借用时间"
              />
            </el-form-item>
            <el-form-item label="借用事由" prop="borrowReason">
              <el-input v-model="queryParams.borrowReason" placeholder="请输入借用事由" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="预计归还日期" prop="expectedReturnDate">
              <el-date-picker clearable
                v-model="queryParams.expectedReturnDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择预计归还日期"
              />
            </el-form-item>
            <el-form-item label="实际归还时间" prop="actualReturnTime">
              <el-date-picker clearable
                v-model="queryParams.actualReturnTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择实际归还时间"
              />
            </el-form-item>
            <el-form-item label="归还人ID" prop="returnUserId">
              <el-input v-model="queryParams.returnUserId" placeholder="请输入归还人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="归还状况 1:完好 2:轻微损坏 3:严重损坏" prop="returnCondition">
              <el-input v-model="queryParams.returnCondition" placeholder="请输入归还状况 1:完好 2:轻微损坏 3:严重损坏" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="归还说明" prop="returnDesc">
              <el-input v-model="queryParams.returnDesc" placeholder="请输入归还说明" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['ep:equipmentBorrowRecord:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['ep:equipmentBorrowRecord:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['ep:equipmentBorrowRecord:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['ep:equipmentBorrowRecord:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="equipmentBorrowRecordList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="资产ID" align="center" prop="assetId" />
        <el-table-column label="借用人ID" align="center" prop="borrowUserId" />
        <el-table-column label="借用时间" align="center" prop="borrowTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.borrowTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="借用事由" align="center" prop="borrowReason" />
        <el-table-column label="预计归还日期" align="center" prop="expectedReturnDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.expectedReturnDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="实际归还时间" align="center" prop="actualReturnTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.actualReturnTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="归还人ID" align="center" prop="returnUserId" />
        <el-table-column label="归还状况 1:完好 2:轻微损坏 3:严重损坏" align="center" prop="returnCondition" />
        <el-table-column label="归还说明" align="center" prop="returnDesc" />
        <el-table-column label="借用状态 1:借用中 2:已归还" align="center" prop="borrowStatus" />
        <el-table-column label="资产当前状态快照" align="center" prop="assetCurrentStatus" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['ep:equipmentBorrowRecord:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['ep:equipmentBorrowRecord:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改资产借用归还记录对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="equipmentBorrowRecordFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="资产ID" prop="assetId">
          <el-input v-model="form.assetId" placeholder="请输入资产ID" />
        </el-form-item>
        <el-form-item label="借用人ID" prop="borrowUserId">
          <el-input v-model="form.borrowUserId" placeholder="请输入借用人ID" />
        </el-form-item>
        <el-form-item label="借用时间" prop="borrowTime">
          <el-date-picker clearable
            v-model="form.borrowTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择借用时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="借用事由" prop="borrowReason">
            <el-input v-model="form.borrowReason" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="预计归还日期" prop="expectedReturnDate">
          <el-date-picker clearable
            v-model="form.expectedReturnDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择预计归还日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="实际归还时间" prop="actualReturnTime">
          <el-date-picker clearable
            v-model="form.actualReturnTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择实际归还时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="归还人ID" prop="returnUserId">
          <el-input v-model="form.returnUserId" placeholder="请输入归还人ID" />
        </el-form-item>
        <el-form-item label="归还状况 1:完好 2:轻微损坏 3:严重损坏" prop="returnCondition">
          <el-input v-model="form.returnCondition" placeholder="请输入归还状况 1:完好 2:轻微损坏 3:严重损坏" />
        </el-form-item>
        <el-form-item label="归还说明" prop="returnDesc">
            <el-input v-model="form.returnDesc" type="textarea" placeholder="请输入内容" />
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

<script setup name="EquipmentBorrowRecord" lang="ts">
import { listEquipmentBorrowRecord, getEquipmentBorrowRecord, delEquipmentBorrowRecord, addEquipmentBorrowRecord, updateEquipmentBorrowRecord } from '@/api/ep/equipmentBorrowRecord';
import { EquipmentBorrowRecordVO, EquipmentBorrowRecordQuery, EquipmentBorrowRecordForm } from '@/api/ep/equipmentBorrowRecord/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const equipmentBorrowRecordList = ref<EquipmentBorrowRecordVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const equipmentBorrowRecordFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: EquipmentBorrowRecordForm = {
  id: undefined,
  assetId: undefined,
  borrowUserId: undefined,
  borrowTime: undefined,
  borrowReason: undefined,
  expectedReturnDate: undefined,
  actualReturnTime: undefined,
  returnUserId: undefined,
  returnCondition: undefined,
  returnDesc: undefined,
  borrowStatus: undefined,
  assetCurrentStatus: undefined,
  remark: undefined,
}
const data = reactive<PageData<EquipmentBorrowRecordForm, EquipmentBorrowRecordQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    assetId: undefined,
    borrowUserId: undefined,
    borrowTime: undefined,
    borrowReason: undefined,
    expectedReturnDate: undefined,
    actualReturnTime: undefined,
    returnUserId: undefined,
    returnCondition: undefined,
    returnDesc: undefined,
    borrowStatus: undefined,
    assetCurrentStatus: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    assetId: [
      { required: true, message: "资产ID不能为空", trigger: "blur" }
    ],
    borrowStatus: [
      { required: true, message: "借用状态 1:借用中 2:已归还不能为空", trigger: "change" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询资产借用归还记录列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEquipmentBorrowRecord(queryParams.value);
  equipmentBorrowRecordList.value = res.rows;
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
  equipmentBorrowRecordFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: EquipmentBorrowRecordVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加资产借用归还记录";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: EquipmentBorrowRecordVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getEquipmentBorrowRecord(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改资产借用归还记录";
}

/** 提交按钮 */
const submitForm = () => {
  equipmentBorrowRecordFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateEquipmentBorrowRecord(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addEquipmentBorrowRecord(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: EquipmentBorrowRecordVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除资产借用归还记录编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delEquipmentBorrowRecord(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('ep/equipmentBorrowRecord/export', {
    ...queryParams.value
  }, `equipmentBorrowRecord_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
