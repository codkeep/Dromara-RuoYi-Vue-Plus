<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="父id" prop="pid">
              <el-input v-model="queryParams.pid" placeholder="请输入父id" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="模板ID" prop="templateId">
              <el-input v-model="queryParams.templateId" placeholder="请输入模板ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文件夹名称" prop="folderName">
              <el-input v-model="queryParams.folderName" placeholder="请输入文件夹名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文件夹描述" prop="folderDesc">
              <el-input v-model="queryParams.folderDesc" placeholder="请输入文件夹描述" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="最大文件大小(MB)" prop="maxFileSizeMb">
              <el-input v-model="queryParams.maxFileSizeMb" placeholder="请输入最大文件大小(MB)" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="排序" prop="sortNo">
              <el-input v-model="queryParams.sortNo" placeholder="请输入排序" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['tpl:folder:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['tpl:folder:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['tpl:folder:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['tpl:folder:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="folderList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="父id" align="center" prop="pid" />
        <el-table-column label="模板ID" align="center" prop="templateId" />
        <el-table-column label="文件夹名称" align="center" prop="folderName" />
        <el-table-column label="文件夹描述" align="center" prop="folderDesc" />
        <el-table-column label="最大文件大小(MB)" align="center" prop="maxFileSizeMb" />
        <el-table-column label="排序" align="center" prop="sortNo" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['tpl:folder:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['tpl:folder:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改模板文件夹对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="folderFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="父id" prop="pid">
          <el-input v-model="form.pid" placeholder="请输入父id" />
        </el-form-item>
        <el-form-item label="模板ID" prop="templateId">
          <el-input v-model="form.templateId" placeholder="请输入模板ID" />
        </el-form-item>
        <el-form-item label="文件夹名称" prop="folderName">
          <el-input v-model="form.folderName" placeholder="请输入文件夹名称" />
        </el-form-item>
        <el-form-item label="文件夹描述" prop="folderDesc">
            <el-input v-model="form.folderDesc" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="最大文件大小(MB)" prop="maxFileSizeMb">
          <el-input v-model="form.maxFileSizeMb" placeholder="请输入最大文件大小(MB)" />
        </el-form-item>
        <el-form-item label="排序" prop="sortNo">
          <el-input v-model="form.sortNo" placeholder="请输入排序" />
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

<script setup name="Folder" lang="ts">
import { listFolder, getFolder, delFolder, addFolder, updateFolder } from '@/api/tpl/folder';
import { FolderVO, FolderQuery, FolderForm } from '@/api/tpl/folder/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const folderList = ref<FolderVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const folderFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: FolderForm = {
  id: undefined,
  pid: undefined,
  templateId: undefined,
  folderName: undefined,
  folderDesc: undefined,
  maxFileSizeMb: undefined,
  sortNo: undefined,
  remark: undefined,
}
const data = reactive<PageData<FolderForm, FolderQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    pid: undefined,
    templateId: undefined,
    folderName: undefined,
    folderDesc: undefined,
    maxFileSizeMb: undefined,
    sortNo: undefined,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    templateId: [
      { required: true, message: "模板ID不能为空", trigger: "blur" }
    ],
    folderName: [
      { required: true, message: "文件夹名称不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询模板文件夹列表 */
const getList = async () => {
  loading.value = true;
  const res = await listFolder(queryParams.value);
  folderList.value = res.rows;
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
  folderFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: FolderVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加模板文件夹";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: FolderVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getFolder(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改模板文件夹";
}

/** 提交按钮 */
const submitForm = () => {
  folderFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateFolder(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addFolder(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: FolderVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除模板文件夹编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delFolder(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('tpl/folder/export', {
    ...queryParams.value
  }, `folder_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
