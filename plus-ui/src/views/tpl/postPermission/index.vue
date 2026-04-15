<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="岗位id" prop="postId">
              <el-input v-model="queryParams.postId" placeholder="请输入岗位id" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="权限id" prop="permissionId">
              <el-input v-model="queryParams.permissionId" placeholder="请输入权限id" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="状态 1:正常 0:删除" prop="state">
              <el-input v-model="queryParams.state" placeholder="请输入状态 1:正常 0:删除" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="创建用户ID" prop="createUser">
              <el-input v-model="queryParams.createUser" placeholder="请输入创建用户ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="最近更新用户ID" prop="updateUser">
              <el-input v-model="queryParams.updateUser" placeholder="请输入最近更新用户ID" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['tpl:postPermission:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['tpl:postPermission:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['tpl:postPermission:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['tpl:postPermission:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="postPermissionList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="岗位id" align="center" prop="postId" />
        <el-table-column label="权限id" align="center" prop="permissionId" />
        <el-table-column label="状态 1:正常 0:删除" align="center" prop="state" />
        <el-table-column label="创建用户ID" align="center" prop="createUser" />
        <el-table-column label="最近更新用户ID" align="center" prop="updateUser" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['tpl:postPermission:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['tpl:postPermission:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改模板岗位权限对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="postPermissionFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="岗位id" prop="postId">
          <el-input v-model="form.postId" placeholder="请输入岗位id" />
        </el-form-item>
        <el-form-item label="权限id" prop="permissionId">
          <el-input v-model="form.permissionId" placeholder="请输入权限id" />
        </el-form-item>
        <el-form-item label="状态 1:正常 0:删除" prop="state">
          <el-input v-model="form.state" placeholder="请输入状态 1:正常 0:删除" />
        </el-form-item>
        <el-form-item label="创建用户ID" prop="createUser">
          <el-input v-model="form.createUser" placeholder="请输入创建用户ID" />
        </el-form-item>
        <el-form-item label="最近更新用户ID" prop="updateUser">
          <el-input v-model="form.updateUser" placeholder="请输入最近更新用户ID" />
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

<script setup name="PostPermission" lang="ts">
import { listPostPermission, getPostPermission, delPostPermission, addPostPermission, updatePostPermission } from '@/api/tpl/postPermission';
import { PostPermissionVO, PostPermissionQuery, PostPermissionForm } from '@/api/tpl/postPermission/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const postPermissionList = ref<PostPermissionVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const postPermissionFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: PostPermissionForm = {
  id: undefined,
  postId: undefined,
  permissionId: undefined,
  state: undefined,
  createUser: undefined,
  updateUser: undefined,
}
const data = reactive<PageData<PostPermissionForm, PostPermissionQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    postId: undefined,
    permissionId: undefined,
    state: undefined,
    createUser: undefined,
    updateUser: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    postId: [
      { required: true, message: "岗位id不能为空", trigger: "blur" }
    ],
    permissionId: [
      { required: true, message: "权限id不能为空", trigger: "blur" }
    ],
    state: [
      { required: true, message: "状态 1:正常 0:删除不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询模板岗位权限列表 */
const getList = async () => {
  loading.value = true;
  const res = await listPostPermission(queryParams.value);
  postPermissionList.value = res.rows;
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
  postPermissionFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: PostPermissionVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加模板岗位权限";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: PostPermissionVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getPostPermission(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改模板岗位权限";
}

/** 提交按钮 */
const submitForm = () => {
  postPermissionFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updatePostPermission(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addPostPermission(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: PostPermissionVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除模板岗位权限编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delPostPermission(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('tpl/postPermission/export', {
    ...queryParams.value
  }, `postPermission_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
