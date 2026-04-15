<template>
  <div class="type-page p-2">
    <el-card shadow="never" class="type-page-card">
      <template #header>
        <div class="type-page-card__header">
          <div class="type-page-card__title">
            <el-icon class="type-page-card__title-icon"><CollectionTag /></el-icon>
            <span>模板类型</span>
          </div>
          <div class="type-page-card__actions">
            <el-button icon="Refresh" @click="getList">刷新</el-button>
            <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['tpl:type:add']">新增</el-button>
          </div>
        </div>
      </template>

      <el-table v-loading="loading" :data="typeList" class="type-page-table">
        <el-table-column label="序号" type="index" width="80" align="center" :index="indexMethod" />
        <el-table-column label="类型名称" align="center" prop="typeName" min-width="320" />
        <el-table-column label="状态" align="center" width="180">
          <template #default="scope">
            <dict-tag :options="sys_normal_disable" :value="scope.row.status" />
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="380" class-name="type-page-table__actions">
          <template #default="scope">
            <el-button link type="primary" @click="handleOpenRoleConfig(scope.row)">
              <span class="type-page-link-button">
                <i class="list-button-icon iconfont icon-shezhi"></i>
                <span>角色配置</span>
              </span>
            </el-button>
            <el-button link type="warning" @click="handleConfig('阶段配置', scope.row)">
              <span class="type-page-link-button">
                <i class="list-button-icon iconfont icon-shezhi"></i>
                <span>阶段配置</span>
              </span>
            </el-button>
            <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['tpl:type:edit']">编辑</el-button>
            <el-button link type="danger" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['tpl:type:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="type-page-card__footer">
        <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
      </div>
    </el-card>

    <!-- 添加或修改模板类型对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="typeFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="类型名称" prop="typeName">
          <el-input v-model="form.typeName" placeholder="请输入类型名称" />
        </el-form-item>
        <el-form-item label="配置编码" prop="configCode">
          <el-input v-model="form.configCode" placeholder="请输入配置编码" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio v-for="dict in sys_normal_disable" :key="dict.value" :value="Number(dict.value)">{{ dict.label }}</el-radio>
          </el-radio-group>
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

    <el-dialog v-model="configDialog.visible" :title="configDialog.title" width="960px" append-to-body destroy-on-close class="type-config-dialog">
      <div class="type-config-dialog__intro">配置项目的基本信息、归档策略和权限设置</div>
      <el-tabs v-model="configDialog.activeTab" class="type-config-dialog__tabs">
        <el-tab-pane label="项目岗位" name="post">
          <div class="type-config-panel">
            <div class="type-config-panel__header">
              <div></div>
              <el-button type="primary" icon="Plus" @click="handleAddPost" v-hasPermi="['tpl:post:add']"> 添加岗位 </el-button>
            </div>

            <div v-loading="postLoading" class="type-config-post-list">
              <div v-if="postList.length" class="type-config-post-list__content">
                <div v-for="item in postList" :key="item.id" class="type-config-post-card">
                  <div class="type-config-post-card__name">{{ item.postName }}</div>
                  <div class="type-config-post-card__actions">
                    <el-button size="small" @click="handleUpdatePost(item)" v-hasPermi="['tpl:post:edit']">编辑</el-button>
                    <el-button size="small" type="danger" @click="handleDeletePost(item)" v-hasPermi="['tpl:post:remove']">删除</el-button>
                  </div>
                </div>
              </div>
              <el-empty v-else description="暂无项目岗位数据" />
            </div>

            <div v-if="postTotal > postQueryParams.pageSize" class="type-config-panel__footer">
              <pagination
                v-show="postTotal > 0"
                v-model:page="postQueryParams.pageNum"
                v-model:limit="postQueryParams.pageSize"
                :total="postTotal"
                @pagination="getPostList"
              />
            </div>
          </div>
        </el-tab-pane>
        <el-tab-pane label="项目权限管理" name="permission">
          <div class="type-config-placeholder">
            <el-empty description="项目权限管理页签下次再接入，本次先处理项目岗位。" />
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-dialog>

    <el-dialog v-model="postDialog.visible" :title="postDialog.title" width="760px" append-to-body destroy-on-close class="type-post-dialog">
      <el-form ref="postFormRef" :model="postForm" :rules="postRules" label-width="96px" class="type-post-dialog__form">
        <el-form-item label="岗位名称" prop="postName">
          <el-input v-model="postForm.postName" placeholder="请输入岗位名称" />
        </el-form-item>
        <el-form-item label="岗位描述" prop="postDesc">
          <el-input v-model="postForm.postDesc" type="textarea" :rows="5" resize="none" placeholder="请输入岗位描述" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="cancelPostDialog">取 消</el-button>
          <el-button :loading="postButtonLoading" type="primary" @click="submitPostForm">确 定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Type" lang="ts">
import { CollectionTag } from '@element-plus/icons-vue';
import { listType, getType, delType, addType, updateType } from '@/api/tpl/type';
import { TypeVO, TypeQuery, TypeForm } from '@/api/tpl/type/types';
import { listPost, getPost, delPost, addPost, updatePost } from '@/api/tpl/post';
import { PostVO, PostQuery, PostForm } from '@/api/tpl/post/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { sys_normal_disable } = toRefs<any>(proxy?.useDict('sys_normal_disable'));

const typeList = ref<TypeVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const total = ref(0);
const currentType = ref<TypeVO>();

const postList = ref<PostVO[]>([]);
const postLoading = ref(false);
const postButtonLoading = ref(false);
const postTotal = ref(0);

const typeFormRef = ref<ElFormInstance>();
const postFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const configDialog = reactive({
  visible: false,
  title: '',
  activeTab: 'post'
});

const postDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: TypeForm = {
  id: undefined,
  typeName: undefined,
  configCode: undefined,
  status: undefined,
  remark: undefined
};
const data = reactive<PageData<TypeForm, TypeQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    typeName: undefined,
    configCode: undefined,
    status: undefined,
    params: {}
  },
  rules: {
    typeName: [{ required: true, message: '类型名称不能为空', trigger: 'blur' }],
    configCode: [{ required: true, message: '配置编码不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

const initPostFormData: PostForm = {
  id: undefined,
  templateTypeId: undefined,
  postName: undefined,
  postDesc: undefined,
  sortNo: 1,
  remark: undefined
};

const postForm = ref<PostForm>({ ...initPostFormData });
const postQueryParams = reactive<PostQuery>({
  pageNum: 1,
  pageSize: 10,
  templateTypeId: undefined,
  postName: undefined,
  postDesc: undefined,
  sortNo: undefined,
  params: {}
});

const postRules: ElFormRules = {
  postName: [{ required: true, message: '岗位名称不能为空', trigger: 'blur' }],
  sortNo: [{ required: true, message: '排序不能为空', trigger: 'blur' }]
};

/** 查询模板类型列表 */
const getList = async () => {
  loading.value = true;
  const res = await listType(queryParams.value);
  typeList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  typeFormRef.value?.resetFields();
};

const indexMethod = (index: number) => (queryParams.value.pageNum - 1) * queryParams.value.pageSize + index + 1;
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  form.value.status = 1;
  dialog.visible = true;
  dialog.title = '添加模板类型';
};

/** 修改按钮操作 */
const handleUpdate = async (row: TypeVO) => {
  reset();
  const res = await getType(row.id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改模板类型';
};

const resetPostForm = () => {
  postForm.value = {
    ...initPostFormData,
    templateTypeId: currentType.value?.id,
    sortNo: 1
  };
  postFormRef.value?.resetFields();
};

const getPostList = async () => {
  if (!currentType.value?.id) {
    postList.value = [];
    postTotal.value = 0;
    return;
  }
  postLoading.value = true;
  postQueryParams.templateTypeId = currentType.value.id;
  try {
    const res = await listPost(postQueryParams);
    postList.value = res.rows;
    postTotal.value = res.total;
  } finally {
    postLoading.value = false;
  }
};

const handleOpenRoleConfig = async (row: TypeVO) => {
  currentType.value = row;
  configDialog.visible = true;
  configDialog.activeTab = 'post';
  configDialog.title = `${row.typeName} - 角色配置`;
  postQueryParams.pageNum = 1;
  await getPostList();
};

const handleAddPost = () => {
  resetPostForm();
  postDialog.visible = true;
  postDialog.title = '新增岗位';
};

const handleUpdatePost = async (row: PostVO) => {
  resetPostForm();
  const res = await getPost(row.id);
  postForm.value = {
    ...res.data
  };
  postDialog.visible = true;
  postDialog.title = '编辑岗位';
};

const cancelPostDialog = () => {
  resetPostForm();
  postDialog.visible = false;
};

const submitPostForm = () => {
  if (!currentType.value?.id) {
    proxy?.$modal.msgWarning('当前未选择模板类型');
    return;
  }
  postForm.value.templateTypeId = currentType.value.id;
  postFormRef.value?.validate(async (valid: boolean) => {
    if (!valid) {
      return;
    }
    postButtonLoading.value = true;
    try {
      if (postForm.value.id) {
        await updatePost(postForm.value);
      } else {
        await addPost(postForm.value);
      }
      proxy?.$modal.msgSuccess('操作成功');
      postDialog.visible = false;
      await getPostList();
    } finally {
      postButtonLoading.value = false;
    }
  });
};

const handleDeletePost = async (row: PostVO) => {
  await proxy?.$modal.confirm(`是否确认删除项目岗位“${row.postName}”？`);
  await delPost(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  if (postList.value.length === 1 && postQueryParams.pageNum > 1) {
    postQueryParams.pageNum -= 1;
  }
  await getPostList();
};

const handleConfig = (title: string, row: TypeVO) => {
  if (title === '角色配置') {
    handleOpenRoleConfig(row);
    return;
  }
  proxy?.$modal.msgWarning(`${title}功能暂未接入，当前类型：${row.typeName}`);
};

/** 提交按钮 */
const submitForm = () => {
  typeFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateType(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addType(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row: TypeVO) => {
  await proxy?.$modal.confirm('是否确认删除模板类型“' + row.typeName + '”？').finally(() => (loading.value = false));
  await delType(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

onMounted(() => {
  getList();
});
</script>

<style scoped>
.type-page-card {
  border: 0;
  border-radius: 10px;
}

.type-page-card__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
}

.type-page-card__title {
  display: flex;
  align-items: center;
  gap: 8px;
  color: var(--el-text-color-primary);
  font-size: 16px;
  font-weight: 600;
}

.type-page-card__title-icon {
  color: var(--el-color-primary);
  font-size: 16px;
}

.type-page-card__actions {
  display: flex;
  align-items: center;
  gap: 12px;
}

.type-page-card__footer {
  display: flex;
  justify-content: flex-end;
  padding-top: 18px;
}

:deep(.type-page-card .el-card__header) {
  padding: 18px 24px;
  border-bottom: 1px solid var(--el-border-color-lighter);
}

:deep(.type-page-card .el-card__body) {
  padding: 0 24px 20px;
}

:deep(.type-page-table .el-table__header-wrapper th) {
  background: #fafbfd;
  color: var(--el-text-color-primary);
  font-weight: 600;
}

:deep(.type-page-table .el-table__cell) {
  padding: 14px 0;
}

:deep(.type-page-table__actions .cell) {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 4px;
  flex-wrap: wrap;
}
.list-button-icon {
  width: 14px;
  height: 14px;
  color: inherit;
}

.type-page-link-button {
  display: inline-flex;
  align-items: center;
  gap: 4px;
}

.type-config-dialog__intro {
  margin-bottom: 16px;
  color: var(--el-text-color-secondary);
  font-size: 13px;
}

.type-config-dialog__tabs {
  margin-top: 4px;
}

.type-config-panel {
  min-height: 420px;
}

.type-config-panel__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 12px;
}

.type-config-panel__footer {
  display: flex;
  justify-content: flex-end;
  padding-top: 16px;
}

.type-config-placeholder {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 420px;
}

.type-config-post-list {
  min-height: 260px;
}

.type-config-post-list__content {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.type-config-post-card {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  min-height: 72px;
  padding: 18px 20px;
  border: 1px solid var(--el-border-color-light);
  border-radius: 10px;
  background: #fff;
  box-shadow: 0 4px 12px rgb(15 23 42 / 4%);
}

.type-config-post-card__name {
  flex: 1;
  color: var(--el-text-color-primary);
  font-size: 18px;
  font-weight: 600;
  line-height: 1.4;
}

.type-config-post-card__actions {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-shrink: 0;
}

:deep(.type-post-dialog .el-dialog) {
  border-radius: 14px;
}

:deep(.type-post-dialog .el-dialog__header) {
  padding: 22px 28px 18px;
  margin-right: 0;
  border-bottom: 1px solid var(--el-border-color-light);
}

:deep(.type-post-dialog .el-dialog__title) {
  color: var(--el-text-color-primary);
  font-size: 18px;
  font-weight: 600;
}

:deep(.type-post-dialog .el-dialog__body) {
  padding: 20px 28px 10px;
}

:deep(.type-post-dialog .el-dialog__footer) {
  padding: 20px 28px 24px;
}

.type-post-dialog__form {
  padding-top: 4px;
}

:deep(.type-post-dialog__form .el-form-item) {
  margin-bottom: 22px;
}

:deep(.type-post-dialog__form .el-form-item__label) {
  color: var(--el-text-color-primary);
  font-size: 15px;
  font-weight: 600;
}
</style>
