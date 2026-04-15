<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="资产编号" prop="assetCode">
              <el-input v-model="queryParams.assetCode" placeholder="请输入资产编号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="资产名称" prop="assetName">
              <el-input v-model="queryParams.assetName" placeholder="请输入资产名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="资产类别字典项ID" prop="assetCategoryId">
              <el-input v-model="queryParams.assetCategoryId" placeholder="请输入资产类别字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="规格型号" prop="specModel">
              <el-input v-model="queryParams.specModel" placeholder="请输入规格型号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="购买日期" prop="purchaseDate">
              <el-date-picker clearable
                v-model="queryParams.purchaseDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择购买日期"
              />
            </el-form-item>
            <el-form-item label="购入金额(万元)" prop="purchaseAmount">
              <el-input v-model="queryParams.purchaseAmount" placeholder="请输入购入金额(万元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="原值(万元)" prop="originalValue">
              <el-input v-model="queryParams.originalValue" placeholder="请输入原值(万元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="现值(万元)" prop="currentValue">
              <el-input v-model="queryParams.currentValue" placeholder="请输入现值(万元)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="保管部门ID" prop="custodyDeptId">
              <el-input v-model="queryParams.custodyDeptId" placeholder="请输入保管部门ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="保管人ID" prop="custodianUserId">
              <el-input v-model="queryParams.custodianUserId" placeholder="请输入保管人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="报废操作人ID" prop="scrapOperatorUserId">
              <el-input v-model="queryParams.scrapOperatorUserId" placeholder="请输入报废操作人ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="报废原因字典项ID" prop="scrapReasonId">
              <el-input v-model="queryParams.scrapReasonId" placeholder="请输入报废原因字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="报废说明" prop="scrapDesc">
              <el-input v-model="queryParams.scrapDesc" placeholder="请输入报废说明" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="报废时间" prop="scrapTime">
              <el-date-picker clearable
                v-model="queryParams.scrapTime"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择报废时间"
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['ep:equipment:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['ep:equipment:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['ep:equipment:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['ep:equipment:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="equipmentList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="资产编号" align="center" prop="assetCode" />
        <el-table-column label="资产名称" align="center" prop="assetName" />
        <el-table-column label="资产类别字典项ID" align="center" prop="assetCategoryId" />
        <el-table-column label="规格型号" align="center" prop="specModel" />
        <el-table-column label="购买日期" align="center" prop="purchaseDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.purchaseDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="购入金额(万元)" align="center" prop="purchaseAmount" />
        <el-table-column label="原值(万元)" align="center" prop="originalValue" />
        <el-table-column label="现值(万元)" align="center" prop="currentValue" />
        <el-table-column label="资产状态 1:闲置 2:使用中 3:借用中 4:已报废" align="center" prop="assetStatus" />
        <el-table-column label="保管部门ID" align="center" prop="custodyDeptId" />
        <el-table-column label="保管人ID" align="center" prop="custodianUserId" />
        <el-table-column label="报废操作人ID" align="center" prop="scrapOperatorUserId" />
        <el-table-column label="报废原因字典项ID" align="center" prop="scrapReasonId" />
        <el-table-column label="报废说明" align="center" prop="scrapDesc" />
        <el-table-column label="报废时间" align="center" prop="scrapTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.scrapTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['ep:equipment:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['ep:equipment:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改资产主对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="equipmentFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="资产编号" prop="assetCode">
          <el-input v-model="form.assetCode" placeholder="请输入资产编号" />
        </el-form-item>
        <el-form-item label="资产名称" prop="assetName">
          <el-input v-model="form.assetName" placeholder="请输入资产名称" />
        </el-form-item>
        <el-form-item label="资产类别字典项ID" prop="assetCategoryId">
          <el-input v-model="form.assetCategoryId" placeholder="请输入资产类别字典项ID" />
        </el-form-item>
        <el-form-item label="规格型号" prop="specModel">
          <el-input v-model="form.specModel" placeholder="请输入规格型号" />
        </el-form-item>
        <el-form-item label="购买日期" prop="purchaseDate">
          <el-date-picker clearable
            v-model="form.purchaseDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择购买日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="购入金额(万元)" prop="purchaseAmount">
          <el-input v-model="form.purchaseAmount" placeholder="请输入购入金额(万元)" />
        </el-form-item>
        <el-form-item label="原值(万元)" prop="originalValue">
          <el-input v-model="form.originalValue" placeholder="请输入原值(万元)" />
        </el-form-item>
        <el-form-item label="现值(万元)" prop="currentValue">
          <el-input v-model="form.currentValue" placeholder="请输入现值(万元)" />
        </el-form-item>
        <el-form-item label="保管部门ID" prop="custodyDeptId">
          <el-input v-model="form.custodyDeptId" placeholder="请输入保管部门ID" />
        </el-form-item>
        <el-form-item label="保管人ID" prop="custodianUserId">
          <el-input v-model="form.custodianUserId" placeholder="请输入保管人ID" />
        </el-form-item>
        <el-form-item label="报废操作人ID" prop="scrapOperatorUserId">
          <el-input v-model="form.scrapOperatorUserId" placeholder="请输入报废操作人ID" />
        </el-form-item>
        <el-form-item label="报废原因字典项ID" prop="scrapReasonId">
          <el-input v-model="form.scrapReasonId" placeholder="请输入报废原因字典项ID" />
        </el-form-item>
        <el-form-item label="报废说明" prop="scrapDesc">
            <el-input v-model="form.scrapDesc" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="报废时间" prop="scrapTime">
          <el-date-picker clearable
            v-model="form.scrapTime"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择报废时间">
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

<script setup name="Equipment" lang="ts">
import { listEquipment, getEquipment, delEquipment, addEquipment, updateEquipment } from '@/api/ep/equipment';
import { EquipmentVO, EquipmentQuery, EquipmentForm } from '@/api/ep/equipment/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const equipmentList = ref<EquipmentVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const equipmentFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: EquipmentForm = {
  id: undefined,
  assetCode: undefined,
  assetName: undefined,
  assetCategoryId: undefined,
  specModel: undefined,
  purchaseDate: undefined,
  purchaseAmount: undefined,
  originalValue: undefined,
  currentValue: undefined,
  assetStatus: undefined,
  custodyDeptId: undefined,
  custodianUserId: undefined,
  scrapOperatorUserId: undefined,
  scrapReasonId: undefined,
  scrapDesc: undefined,
  scrapTime: undefined,
  remark: undefined,
}
const data = reactive<PageData<EquipmentForm, EquipmentQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    assetCode: undefined,
    assetName: undefined,
    assetCategoryId: undefined,
    specModel: undefined,
    purchaseDate: undefined,
    purchaseAmount: undefined,
    originalValue: undefined,
    currentValue: undefined,
    assetStatus: undefined,
    custodyDeptId: undefined,
    custodianUserId: undefined,
    scrapOperatorUserId: undefined,
    scrapReasonId: undefined,
    scrapDesc: undefined,
    scrapTime: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    assetName: [
      { required: true, message: "资产名称不能为空", trigger: "blur" }
    ],
    specModel: [
      { required: true, message: "规格型号不能为空", trigger: "blur" }
    ],
    assetStatus: [
      { required: true, message: "资产状态 1:闲置 2:使用中 3:借用中 4:已报废不能为空", trigger: "change" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询资产主列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEquipment(queryParams.value);
  equipmentList.value = res.rows;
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
  equipmentFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: EquipmentVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加资产主";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: EquipmentVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getEquipment(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改资产主";
}

/** 提交按钮 */
const submitForm = () => {
  equipmentFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateEquipment(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addEquipment(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: EquipmentVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除资产主编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delEquipment(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('ep/equipment/export', {
    ...queryParams.value
  }, `equipment_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
