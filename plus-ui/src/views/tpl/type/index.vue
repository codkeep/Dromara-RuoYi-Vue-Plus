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

    <el-dialog v-model="configDialog.visible" :title="configDialog.title" width="1200px" append-to-body destroy-on-close class="type-config-dialog">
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
          <div v-loading="permissionLoading" class="type-config-permission">
            <div class="type-config-permission__sidebar">
              <div class="type-config-permission__sidebar-title">
                <el-icon><UserFilled /></el-icon>
                <span>角色列表</span>
              </div>
              <div v-if="permissionPostList.length" class="type-config-role-list">
                <div
                  v-for="item in permissionPostList"
                  :key="item.id"
                  :class="['type-config-role-item', { 'is-active': item.id === activePermissionPostId }]"
                  @click="handleSelectPermissionPost(item)"
                >
                  <div class="type-config-role-item__name">{{ item.postName }}</div>
                  <div class="type-config-role-item__count">已选 {{ getPermissionCount(item.id) }} 项权限</div>
                </div>
              </div>
              <el-empty v-else description="暂无项目岗位数据" />
            </div>

            <div class="type-config-permission__content">
              <div v-if="activePermissionPost" class="type-config-permission__content-header">
                <div class="type-config-permission__content-title">
                  <el-icon><User /></el-icon>
                  <span>{{ activePermissionPost.postName }}</span>
                </div>
                <div class="type-config-permission__content-actions">
                  <el-button type="primary" :loading="permissionSaving" :disabled="!hasPermissionChanges" @click="submitPermissionSelection">保存</el-button>
                  <el-button :disabled="!hasPermissionChanges" @click="resetPermissionSelection">重置</el-button>
                </div>
              </div>

              <template v-if="activePermissionPost">
                <div v-if="permissionGroupList.length" class="type-config-permission__groups">
                  <div v-for="group in permissionGroupList" :key="group.dictCode" class="type-config-permission-card">
                    <div class="type-config-permission-card__header">
                      <div class="type-config-permission-card__title">{{ group.dictLabel }}</div>
                      <el-switch
                        :model-value="isGroupChecked(group)"
                        inline-prompt
                        active-text="开"
                        inactive-text="关"
                        @change="(value) => handlePermissionGroupChange(group, value)"
                      />
                    </div>
                    <div v-if="group.permissions.length" class="type-config-permission-card__body">
                      <el-checkbox
                        v-for="permission in group.permissions"
                        :key="permission.id"
                        :model-value="isPermissionChecked(permission.id)"
                        @change="(value) => handlePermissionItemChange(permission.id, value)"
                      >
                        {{ permission.name }}
                      </el-checkbox>
                    </div>
                    <el-empty v-else description="该分类暂无权限明细" :image-size="60" />
                  </div>
                </div>
                <el-empty v-else description="暂无权限分类或权限明细" />
              </template>

              <el-empty v-else description="请选择左侧角色查看权限" />
            </div>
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

    <el-dialog v-model="stageDialog.visible" :title="stageDialog.title" width="960px" append-to-body destroy-on-close class="type-stage-dialog">
      <div class="type-stage-dialog__toolbar">
        <el-button type="primary" icon="Plus" @click="handleAddStage" v-hasPermi="['tpl:stage:add']">新增</el-button>
      </div>

      <el-table v-loading="stageLoading" :data="stageList" border class="type-stage-dialog__table">
        <el-table-column label="序号" type="index" width="100" align="center" :index="stageIndexMethod" />
        <el-table-column label="阶段名称" align="center" prop="stageName" min-width="260" />
        <el-table-column label="排序" align="center" prop="sortNo" width="180" />
        <el-table-column label="操作" align="center" min-width="220">
          <template #default="scope">
            <el-button link type="primary" icon="Edit" @click="handleUpdateStage(scope.row)" v-hasPermi="['tpl:stage:edit']">修改</el-button>
            <el-button link type="danger" icon="Delete" @click="handleDeleteStage(scope.row)" v-hasPermi="['tpl:stage:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="type-stage-dialog__footer">
        <pagination
          v-show="stageTotal > 0"
          v-model:page="stageQueryParams.pageNum"
          v-model:limit="stageQueryParams.pageSize"
          :total="stageTotal"
          @pagination="getStageList"
        />
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="stageDialog.visible = false">取 消</el-button>
          <el-button type="primary" @click="stageDialog.visible = false">确 定</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog v-model="stageFormDialog.visible" :title="stageFormDialog.title" width="560px" append-to-body destroy-on-close class="type-stage-form-dialog">
      <el-form ref="stageFormRef" :model="stageForm" :rules="stageRules" label-width="88px">
        <el-form-item label="阶段名称" prop="stageName">
          <el-input v-model="stageForm.stageName" placeholder="请输入阶段名称" />
        </el-form-item>
        <el-form-item label="排序" prop="sortNo">
          <el-input-number v-model="stageForm.sortNo" :min="1" controls-position="right" class="type-stage-form-dialog__number" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="stageForm.remark" type="textarea" :rows="4" resize="none" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="cancelStageFormDialog">取 消</el-button>
          <el-button :loading="stageButtonLoading" type="primary" @click="submitStageForm">确 定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Type" lang="ts">
import { CollectionTag, User, UserFilled } from '@element-plus/icons-vue';
import { listType, getType, delType, addType, updateType } from '@/api/tpl/type';
import { TypeVO, TypeQuery, TypeForm } from '@/api/tpl/type/types';
import { listPost, getPost, delPost, addPost, updatePost } from '@/api/tpl/post';
import { PostVO, PostQuery, PostForm } from '@/api/tpl/post/types';
import { listStage, getStage, delStage, addStage, updateStage } from '@/api/tpl/stage';
import { StageVO, StageQuery, StageForm } from '@/api/tpl/stage/types';
import { listData } from '@/api/system/dict/data';
import { DictDataVO } from '@/api/system/dict/data/types';
import { listPermission } from '@/api/pj/permission';
import { PermissionVO } from '@/api/pj/permission/types';
import { addPostPermission, delPostPermission, listPostPermission } from '@/api/tpl/postPermission';
import { PostPermissionForm, PostPermissionVO } from '@/api/tpl/postPermission/types';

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
const stageList = ref<StageVO[]>([]);
const stageLoading = ref(false);
const stageButtonLoading = ref(false);
const stageTotal = ref(0);
const permissionLoading = ref(false);
const permissionSaving = ref(false);
const permissionPostList = ref<PostVO[]>([]);
const activePermissionPostId = ref<string | number>();
const permissionTypeList = ref<DictDataVO[]>([]);
const permissionList = ref<PermissionVO[]>([]);
const permissionSelectionMap = ref<Record<string, Array<string>>>({});
const savedPermissionMap = ref<Record<string, PostPermissionVO[]>>({});

const typeFormRef = ref<ElFormInstance>();
const postFormRef = ref<ElFormInstance>();
const stageFormRef = ref<ElFormInstance>();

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

const stageDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const stageFormDialog = reactive<DialogOption>({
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

const initStageFormData: StageForm = {
  id: undefined,
  templateId: undefined,
  stageName: undefined,
  sortNo: 1,
  remark: undefined
};

const stageForm = ref<StageForm>({ ...initStageFormData });
const stageQueryParams = reactive<StageQuery>({
  pageNum: 1,
  pageSize: 10,
  templateId: undefined,
  stageName: undefined,
  sortNo: undefined,
  params: {}
});

const stageRules: ElFormRules = {
  stageName: [{ required: true, message: '阶段名称不能为空', trigger: 'blur' }],
  sortNo: [{ required: true, message: '排序不能为空', trigger: 'blur' }]
};

const activePermissionPost = computed(() => permissionPostList.value.find((item) => item.id === activePermissionPostId.value));

const permissionGroupList = computed(() =>
  permissionTypeList.value.map((item) => ({
    ...item,
    permissions: permissionList.value.filter((permission) => String(permission.type) === String(item.dictValue))
  }))
);

const currentPermissionSelection = computed(() => {
  const postId = activePermissionPostId.value;
  if (postId === undefined || postId === null) {
    return [];
  }
  return permissionSelectionMap.value[String(postId)] || [];
});

const currentSavedPermissionList = computed(() => {
  const postId = activePermissionPostId.value;
  if (postId === undefined || postId === null) {
    return [];
  }
  return savedPermissionMap.value[String(postId)] || [];
});

const permissionMetaMap = computed(() =>
  permissionList.value.reduce(
    (acc, item) => {
      acc[String(item.id)] = item;
      return acc;
    },
    {} as Record<string, PermissionVO>
  )
);

const currentSavedPermissionIds = computed(() => currentSavedPermissionList.value.map((item) => String(item.permissionId)).sort());

const hasPermissionChanges = computed(() => {
  const currentIds = [...currentPermissionSelection.value].sort();
  const savedIds = currentSavedPermissionIds.value;
  if (currentIds.length !== savedIds.length) {
    return true;
  }
  return currentIds.some((item, index) => item !== savedIds[index]);
});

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

const resetStageForm = () => {
  stageForm.value = {
    ...initStageFormData,
    templateId: currentType.value?.id,
    sortNo: 1
  };
  stageFormRef.value?.resetFields();
};

const getStageList = async () => {
  if (!currentType.value?.id) {
    stageList.value = [];
    stageTotal.value = 0;
    return;
  }
  stageLoading.value = true;
  stageQueryParams.templateId = currentType.value.id;
  try {
    const res = await listStage(stageQueryParams);
    stageList.value = res.rows;
    stageTotal.value = res.total;
  } finally {
    stageLoading.value = false;
  }
};

const stageIndexMethod = (index: number) => (stageQueryParams.pageNum - 1) * stageQueryParams.pageSize + index + 1;

const loadPermissionBaseData = async () => {
  const [dictRes, permissionRes] = await Promise.all([
    listData({
      pageNum: 1,
      pageSize: 1000,
      dictType: 'project_template_type',
      dictName: '',
      dictLabel: ''
    }),
    listPermission({
      pageNum: 1,
      pageSize: 1000
    })
  ]);
  permissionTypeList.value = (dictRes.rows || []).sort((a, b) => Number(a.dictSort || 0) - Number(b.dictSort || 0));
  permissionList.value = permissionRes.rows || [];
};

const getPermissionPostList = async () => {
  if (!currentType.value?.id) {
    permissionPostList.value = [];
    activePermissionPostId.value = undefined;
    permissionSelectionMap.value = {};
    savedPermissionMap.value = {};
    return;
  }
  const res = await listPost({
    pageNum: 1,
    pageSize: 1000,
    templateTypeId: currentType.value.id
  });
  permissionPostList.value = res.rows || [];
  permissionSelectionMap.value = permissionPostList.value.reduce(
    (acc, item) => {
      acc[String(item.id)] = permissionSelectionMap.value[String(item.id)] || [];
      return acc;
    },
    {} as Record<string, Array<string>>
  );
  savedPermissionMap.value = permissionPostList.value.reduce(
    (acc, item) => {
      acc[String(item.id)] = savedPermissionMap.value[String(item.id)] || [];
      return acc;
    },
    {} as Record<string, PostPermissionVO[]>
  );
  activePermissionPostId.value = permissionPostList.value[0]?.id;
};

const getSavedPostPermissionList = async () => {
  const postIds = permissionPostList.value.map((item) => item.id);
  if (!postIds.length) {
    savedPermissionMap.value = {};
    permissionSelectionMap.value = {};
    return;
  }
  const responses = await Promise.all(
    postIds.map((postId) =>
      listPostPermission({
        pageNum: 1,
        pageSize: 1000,
        postId,
        state: 1
      })
    )
  );
  const nextSavedMap: Record<string, PostPermissionVO[]> = {};
  const nextSelectionMap: Record<string, Array<string>> = {};
  postIds.forEach((postId, index) => {
    const key = String(postId);
    const rows = (responses[index].rows || []).filter((item) => Number(item.state) === 1);
    nextSavedMap[key] = rows;
    nextSelectionMap[key] = rows.map((item) => String(item.permissionId));
  });
  savedPermissionMap.value = nextSavedMap;
  permissionSelectionMap.value = nextSelectionMap;
};

const getCurrentPostPermissionList = async (postId: string | number) => {
  const res = await listPostPermission({
    pageNum: 1,
    pageSize: 1000,
    postId,
    state: 1
  });
  const rows = (res.rows || []).filter((item) => Number(item.state) === 1);
  const key = String(postId);
  savedPermissionMap.value[key] = rows;
  permissionSelectionMap.value[key] = rows.map((item) => String(item.permissionId));
};

const getPermissionViewData = async () => {
  if (!currentType.value?.id) {
    return;
  }
  permissionLoading.value = true;
  try {
    await Promise.all([loadPermissionBaseData(), getPermissionPostList()]);
    await getSavedPostPermissionList();
  } finally {
    permissionLoading.value = false;
  }
};

const handleSelectPermissionPost = (row: PostVO) => {
  activePermissionPostId.value = row.id;
};

const isGroupChecked = (group: { permissions: PermissionVO[] }) =>
  group.permissions.length > 0 && group.permissions.every((item) => currentPermissionSelection.value.includes(String(item.id)));

const isPermissionChecked = (permissionId: string | number) => currentPermissionSelection.value.includes(String(permissionId));

const handlePermissionGroupChange = (group: { permissions: PermissionVO[] }, value: string | number | boolean) => {
  const postId = activePermissionPostId.value;
  if (postId === undefined || postId === null) {
    return;
  }
  const key = String(postId);
  const selectedSet = new Set(permissionSelectionMap.value[key] || []);
  const permissionIds = group.permissions.map((item) => String(item.id));
  if (value) {
    permissionIds.forEach((id) => selectedSet.add(id));
  } else {
    permissionIds.forEach((id) => selectedSet.delete(id));
  }
  permissionSelectionMap.value[key] = Array.from(selectedSet);
};

const handlePermissionItemChange = (permissionId: string | number, value: string | number | boolean) => {
  const postId = activePermissionPostId.value;
  if (postId === undefined || postId === null) {
    return;
  }
  const key = String(postId);
  const selectedSet = new Set(permissionSelectionMap.value[key] || []);
  const targetId = String(permissionId);
  if (value) {
    selectedSet.add(targetId);
  } else {
    selectedSet.delete(targetId);
  }
  permissionSelectionMap.value[key] = Array.from(selectedSet);
};

const getPermissionCount = (postId?: string | number) => {
  if (postId === undefined || postId === null) {
    return permissionList.value.length;
  }
  return permissionSelectionMap.value[String(postId)]?.length || 0;
};

const resetPermissionSelection = () => {
  const postId = activePermissionPostId.value;
  if (postId === undefined || postId === null) {
    return;
  }
  permissionSelectionMap.value[String(postId)] = currentSavedPermissionList.value.map((item) => String(item.permissionId));
};

const submitPermissionSelection = async () => {
  const postId = activePermissionPostId.value;
  if (postId === undefined || postId === null) {
    proxy?.$modal.msgWarning('请先选择角色');
    return;
  }
  if (!hasPermissionChanges.value) {
    return;
  }

  const key = String(postId);
  const selectedIds = Array.from(new Set(permissionSelectionMap.value[key] || []));
  const savedList = savedPermissionMap.value[key] || [];
  const savedIdMap = new Map(savedList.map((item) => [String(item.permissionId), item]));
  const selectedIdSet = new Set(selectedIds);

  const createPayloads: PostPermissionForm[] = selectedIds
    .filter((permissionId) => !savedIdMap.has(permissionId))
    .map((permissionId) => {
      const permission = permissionMetaMap.value[permissionId];
      return {
        postId,
        permissionId,
        type: permission?.type,
        state: 1
      };
    })
    .filter((item) => item.type !== undefined);

  const deleteIds = savedList.filter((item) => !selectedIdSet.has(String(item.permissionId))).map((item) => item.id);

  permissionSaving.value = true;
  try {
    await Promise.all(createPayloads.map((item) => addPostPermission(item)));
    if (deleteIds.length) {
      await delPostPermission(deleteIds);
    }
    proxy?.$modal.msgSuccess('权限保存成功');
    await getCurrentPostPermissionList(postId);
  } finally {
    permissionSaving.value = false;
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

const handleOpenStageConfig = async (row: TypeVO) => {
  currentType.value = row;
  stageDialog.visible = true;
  stageDialog.title = '阶段配置';
  stageQueryParams.pageNum = 1;
  await getStageList();
};

watch(
  () => configDialog.activeTab,
  async (tab) => {
    if (tab === 'permission' && configDialog.visible) {
      await getPermissionViewData();
    }
  }
);

const handleAddPost = () => {
  resetPostForm();
  postDialog.visible = true;
  postDialog.title = '新增岗位';
};

const handleAddStage = () => {
  resetStageForm();
  stageFormDialog.visible = true;
  stageFormDialog.title = '新增阶段';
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

const handleUpdateStage = async (row: StageVO) => {
  resetStageForm();
  const res = await getStage(row.id);
  stageForm.value = {
    ...res.data
  };
  stageFormDialog.visible = true;
  stageFormDialog.title = '编辑阶段';
};

const cancelPostDialog = () => {
  resetPostForm();
  postDialog.visible = false;
};

const cancelStageFormDialog = () => {
  resetStageForm();
  stageFormDialog.visible = false;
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

const submitStageForm = () => {
  if (!currentType.value?.id) {
    proxy?.$modal.msgWarning('当前未选择模板类型');
    return;
  }
  stageForm.value.templateId = currentType.value.id;
  stageFormRef.value?.validate(async (valid: boolean) => {
    if (!valid) {
      return;
    }
    stageButtonLoading.value = true;
    try {
      if (stageForm.value.id) {
        await updateStage(stageForm.value);
      } else {
        await addStage(stageForm.value);
      }
      proxy?.$modal.msgSuccess('操作成功');
      stageFormDialog.visible = false;
      await getStageList();
    } finally {
      stageButtonLoading.value = false;
    }
  });
};

const handleDeleteStage = async (row: StageVO) => {
  await proxy?.$modal.confirm(`是否确认删除阶段“${row.stageName}”？`);
  await delStage(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  if (stageList.value.length === 1 && stageQueryParams.pageNum > 1) {
    stageQueryParams.pageNum -= 1;
  }
  await getStageList();
};

const handleConfig = (title: string, row: TypeVO) => {
  if (title === '角色配置') {
    handleOpenRoleConfig(row);
    return;
  }
  if (title === '阶段配置') {
    handleOpenStageConfig(row);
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

.type-config-permission {
  display: flex;
  gap: 16px;
  min-height: 520px;
}

.type-config-permission__sidebar {
  width: 240px;
  padding: 16px;
  border: 1px solid var(--el-border-color-light);
  border-radius: 12px;
  background: #fff;
}

.type-config-permission__sidebar-title {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 14px;
  color: var(--el-text-color-primary);
  font-size: 16px;
  font-weight: 600;
}

.type-config-role-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.type-config-role-item {
  padding: 14px 16px;
  border: 1px solid transparent;
  border-radius: 10px;
  background: #fff;
  cursor: pointer;
  transition: all 0.2s ease;
}

.type-config-role-item:hover {
  border-color: var(--el-color-primary-light-5);
  background: var(--el-color-primary-light-9);
}

.type-config-role-item.is-active {
  border-color: var(--el-color-primary-light-3);
  background: var(--el-color-primary-light-9);
  box-shadow: 0 0 0 1px rgb(64 158 255 / 12%);
}

.type-config-role-item__name {
  color: var(--el-text-color-primary);
  font-size: 16px;
  font-weight: 600;
  line-height: 1.5;
}

.type-config-role-item__count {
  margin-top: 6px;
  color: var(--el-text-color-secondary);
  font-size: 13px;
}

.type-config-permission__content {
  flex: 1;
  min-width: 0;
}

.type-config-permission__content-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 16px;
}

.type-config-permission__content-title {
  display: flex;
  align-items: center;
  gap: 8px;
  color: var(--el-text-color-primary);
  font-size: 24px;
  font-weight: 600;
}

.type-config-permission__content-actions {
  display: flex;
  align-items: center;
  gap: 12px;
}

.type-config-permission__groups {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 16px;
}

.type-config-permission-card {
  border: 1px solid var(--el-border-color-light);
  border-radius: 12px;
  background: #fff;
  overflow: hidden;
}

.type-config-permission-card__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  min-height: 56px;
  padding: 0 16px;
  border-bottom: 1px solid var(--el-border-color-lighter);
}

.type-config-permission-card__title {
  color: var(--el-text-color-primary);
  font-size: 16px;
  font-weight: 600;
}

.type-config-permission-card__body {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 12px 18px;
  padding: 16px;
}

::deep(.type-config-permission-card__body .el-checkbox) {
  margin-right: 0;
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

.type-stage-dialog__toolbar {
  display: flex;
  justify-content: flex-start;
  margin-bottom: 16px;
}

.type-stage-dialog__footer {
  display: flex;
  justify-content: flex-end;
  padding-top: 16px;
}

.type-stage-form-dialog__number {
  width: 100%;
}

::deep(.type-stage-dialog .el-dialog),
::deep(.type-stage-form-dialog .el-dialog) {
  border-radius: 14px;
}

::deep(.type-stage-dialog .el-dialog__header),
::deep(.type-stage-form-dialog .el-dialog__header) {
  padding: 22px 28px 18px;
  margin-right: 0;
  border-bottom: 1px solid var(--el-border-color-light);
}

::deep(.type-stage-dialog .el-dialog__body) {
  padding: 20px 24px 24px;
}

::deep(.type-stage-form-dialog .el-dialog__body) {
  padding: 20px 28px 10px;
}

::deep(.type-stage-form-dialog .el-dialog__footer) {
  padding: 20px 28px 24px;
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
