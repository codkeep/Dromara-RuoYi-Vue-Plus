<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="用户ID" prop="userId">
              <el-input v-model="queryParams.userId" placeholder="请输入用户ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="证书名称" prop="certificateName">
              <el-input v-model="queryParams.certificateName" placeholder="请输入证书名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="证书类型字典项ID" prop="certificateTypeId">
              <el-input v-model="queryParams.certificateTypeId" placeholder="请输入证书类型字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="证书级别字典项ID" prop="certificateLevelId">
              <el-input v-model="queryParams.certificateLevelId" placeholder="请输入证书级别字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="证书编号" prop="certificateNo">
              <el-input v-model="queryParams.certificateNo" placeholder="请输入证书编号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="发证机关" prop="issuingAuthority">
              <el-input v-model="queryParams.issuingAuthority" placeholder="请输入发证机关" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="有效期开始时间" prop="validStartDate">
              <el-date-picker clearable
                v-model="queryParams.validStartDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择有效期开始时间"
              />
            </el-form-item>
            <el-form-item label="有效期结束时间" prop="validEndDate">
              <el-date-picker clearable
                v-model="queryParams.validEndDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择有效期结束时间"
              />
            </el-form-item>
            <el-form-item label="项目使用限制 1:可多项目使用 2:仅限单项目使用" prop="projectUsageLimit">
              <el-input v-model="queryParams.projectUsageLimit" placeholder="请输入项目使用限制 1:可多项目使用 2:仅限单项目使用" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['system:userCertificate:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['system:userCertificate:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['system:userCertificate:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['system:userCertificate:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="userCertificateList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="用户ID" align="center" prop="userId" />
        <el-table-column label="证书名称" align="center" prop="certificateName" />
        <el-table-column label="证书类型字典项ID" align="center" prop="certificateTypeId" />
        <el-table-column label="证书级别字典项ID" align="center" prop="certificateLevelId" />
        <el-table-column label="证书编号" align="center" prop="certificateNo" />
        <el-table-column label="发证机关" align="center" prop="issuingAuthority" />
        <el-table-column label="证书有效期类型 1:有固定到期时间 2:长期有效" align="center" prop="validityType" />
        <el-table-column label="有效期开始时间" align="center" prop="validStartDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.validStartDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="有效期结束时间" align="center" prop="validEndDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.validEndDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="项目使用限制 1:可多项目使用 2:仅限单项目使用" align="center" prop="projectUsageLimit" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['system:userCertificate:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['system:userCertificate:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改人员证书对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="userCertificateFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户ID" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入用户ID" />
        </el-form-item>
        <el-form-item label="证书名称" prop="certificateName">
          <el-input v-model="form.certificateName" placeholder="请输入证书名称" />
        </el-form-item>
        <el-form-item label="证书类型字典项ID" prop="certificateTypeId">
          <el-input v-model="form.certificateTypeId" placeholder="请输入证书类型字典项ID" />
        </el-form-item>
        <el-form-item label="证书级别字典项ID" prop="certificateLevelId">
          <el-input v-model="form.certificateLevelId" placeholder="请输入证书级别字典项ID" />
        </el-form-item>
        <el-form-item label="证书编号" prop="certificateNo">
          <el-input v-model="form.certificateNo" placeholder="请输入证书编号" />
        </el-form-item>
        <el-form-item label="发证机关" prop="issuingAuthority">
          <el-input v-model="form.issuingAuthority" placeholder="请输入发证机关" />
        </el-form-item>
        <el-form-item label="有效期开始时间" prop="validStartDate">
          <el-date-picker clearable
            v-model="form.validStartDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择有效期开始时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="有效期结束时间" prop="validEndDate">
          <el-date-picker clearable
            v-model="form.validEndDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择有效期结束时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="项目使用限制 1:可多项目使用 2:仅限单项目使用" prop="projectUsageLimit">
          <el-input v-model="form.projectUsageLimit" placeholder="请输入项目使用限制 1:可多项目使用 2:仅限单项目使用" />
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

<script setup name="UserCertificate" lang="ts">
import { listUserCertificate, getUserCertificate, delUserCertificate, addUserCertificate, updateUserCertificate } from '@/api/system/userCertificate';
import { UserCertificateVO, UserCertificateQuery, UserCertificateForm } from '@/api/system/userCertificate/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const userCertificateList = ref<UserCertificateVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const userCertificateFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: UserCertificateForm = {
  id: undefined,
  userId: undefined,
  certificateName: undefined,
  certificateTypeId: undefined,
  certificateLevelId: undefined,
  certificateNo: undefined,
  issuingAuthority: undefined,
  validityType: undefined,
  validStartDate: undefined,
  validEndDate: undefined,
  projectUsageLimit: undefined,
  remark: undefined,
}
const data = reactive<PageData<UserCertificateForm, UserCertificateQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    userId: undefined,
    certificateName: undefined,
    certificateTypeId: undefined,
    certificateLevelId: undefined,
    certificateNo: undefined,
    issuingAuthority: undefined,
    validityType: undefined,
    validStartDate: undefined,
    validEndDate: undefined,
    projectUsageLimit: undefined,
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

/** 查询人员证书列表 */
const getList = async () => {
  loading.value = true;
  const res = await listUserCertificate(queryParams.value);
  userCertificateList.value = res.rows;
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
  userCertificateFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: UserCertificateVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加人员证书";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: UserCertificateVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getUserCertificate(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改人员证书";
}

/** 提交按钮 */
const submitForm = () => {
  userCertificateFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateUserCertificate(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addUserCertificate(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: UserCertificateVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除人员证书编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delUserCertificate(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('system/userCertificate/export', {
    ...queryParams.value
  }, `userCertificate_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
