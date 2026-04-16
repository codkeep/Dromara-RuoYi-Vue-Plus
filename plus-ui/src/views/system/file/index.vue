<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="父id" prop="pid">
              <el-input v-model="queryParams.pid" placeholder="请输入父id" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文档类型字典项ID" prop="documentTypeId">
              <el-input v-model="queryParams.documentTypeId" placeholder="请输入文档类型字典项ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文档编号" prop="documentNo">
              <el-input v-model="queryParams.documentNo" placeholder="请输入文档编号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文档版本" prop="documentVersion">
              <el-input v-model="queryParams.documentVersion" placeholder="请输入文档版本" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="发布日期" prop="publishDate">
              <el-date-picker clearable
                v-model="queryParams.publishDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择发布日期"
              />
            </el-form-item>
            <el-form-item label="更新原因" prop="updateReason">
              <el-input v-model="queryParams.updateReason" placeholder="请输入更新原因" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文件名" prop="fileName">
              <el-input v-model="queryParams.fileName" placeholder="请输入文件名" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="原始文件名" prop="originalFileName">
              <el-input v-model="queryParams.originalFileName" placeholder="请输入原始文件名" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文件存储地址" prop="fileUrl">
              <el-input v-model="queryParams.fileUrl" placeholder="请输入文件存储地址" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文件后缀" prop="fileSuffix">
              <el-input v-model="queryParams.fileSuffix" placeholder="请输入文件后缀" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文件大小，单位字节" prop="fileSize">
              <el-input v-model="queryParams.fileSize" placeholder="请输入文件大小，单位字节" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文件MD5" prop="fileMd5">
              <el-input v-model="queryParams.fileMd5" placeholder="请输入文件MD5" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="业务id" prop="businessId">
              <el-input v-model="queryParams.businessId" placeholder="请输入业务id" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['system:file:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['system:file:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['system:file:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['system:file:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="fileList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="父id" align="center" prop="pid" />
        <el-table-column label="文档类型字典项ID" align="center" prop="documentTypeId" />
        <el-table-column label="文档编号" align="center" prop="documentNo" />
        <el-table-column label="文档版本" align="center" prop="documentVersion" />
        <el-table-column label="发布日期" align="center" prop="publishDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.publishDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="更新原因" align="center" prop="updateReason" />
        <el-table-column label="文件名" align="center" prop="fileName" />
        <el-table-column label="原始文件名" align="center" prop="originalFileName" />
        <el-table-column label="文件存储地址" align="center" prop="fileUrl" />
        <el-table-column label="文件后缀" align="center" prop="fileSuffix" />
        <el-table-column label="文件大小，单位字节" align="center" prop="fileSize" />
        <el-table-column label="文件MD5" align="center" prop="fileMd5" />
        <el-table-column label="存储类型：local、minio、oss等" align="center" prop="storageType" />
        <el-table-column label="业务类型" align="center" prop="businessType" />
        <el-table-column label="业务id" align="center" prop="businessId" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['system:file:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['system:file:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改文件对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="fileFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="父id" prop="pid">
          <el-input v-model="form.pid" placeholder="请输入父id" />
        </el-form-item>
        <el-form-item label="文档类型字典项ID" prop="documentTypeId">
          <el-input v-model="form.documentTypeId" placeholder="请输入文档类型字典项ID" />
        </el-form-item>
        <el-form-item label="文档编号" prop="documentNo">
          <el-input v-model="form.documentNo" placeholder="请输入文档编号" />
        </el-form-item>
        <el-form-item label="文档版本" prop="documentVersion">
          <el-input v-model="form.documentVersion" placeholder="请输入文档版本" />
        </el-form-item>
        <el-form-item label="发布日期" prop="publishDate">
          <el-date-picker clearable
            v-model="form.publishDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择发布日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="更新原因" prop="updateReason">
            <el-input v-model="form.updateReason" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="文件名" prop="fileName">
          <el-input v-model="form.fileName" placeholder="请输入文件名" />
        </el-form-item>
        <el-form-item label="原始文件名" prop="originalFileName">
          <el-input v-model="form.originalFileName" placeholder="请输入原始文件名" />
        </el-form-item>
        <el-form-item label="文件存储地址" prop="fileUrl">
            <el-input v-model="form.fileUrl" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="文件后缀" prop="fileSuffix">
          <el-input v-model="form.fileSuffix" placeholder="请输入文件后缀" />
        </el-form-item>
        <el-form-item label="文件大小，单位字节" prop="fileSize">
          <el-input v-model="form.fileSize" placeholder="请输入文件大小，单位字节" />
        </el-form-item>
        <el-form-item label="文件MD5" prop="fileMd5">
          <el-input v-model="form.fileMd5" placeholder="请输入文件MD5" />
        </el-form-item>
        <el-form-item label="业务id" prop="businessId">
          <el-input v-model="form.businessId" placeholder="请输入业务id" />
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

<script setup name="File" lang="ts">
import { listFile, getFile, delFile, addFile, updateFile } from '@/api/system/file';
import { FileVO, FileQuery, FileForm } from '@/api/system/file/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const fileList = ref<FileVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const fileFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: FileForm = {
  id: undefined,
  pid: undefined,
  documentTypeId: undefined,
  documentNo: undefined,
  documentVersion: undefined,
  publishDate: undefined,
  updateReason: undefined,
  fileName: undefined,
  originalFileName: undefined,
  fileUrl: undefined,
  fileSuffix: undefined,
  fileSize: undefined,
  fileMd5: undefined,
  storageType: undefined,
  businessType: undefined,
  businessId: undefined,
  remark: undefined,
}
const data = reactive<PageData<FileForm, FileQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    pid: undefined,
    documentTypeId: undefined,
    documentNo: undefined,
    documentVersion: undefined,
    publishDate: undefined,
    updateReason: undefined,
    fileName: undefined,
    originalFileName: undefined,
    fileUrl: undefined,
    fileSuffix: undefined,
    fileSize: undefined,
    fileMd5: undefined,
    storageType: undefined,
    businessType: undefined,
    businessId: undefined,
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

/** 查询文件列表 */
const getList = async () => {
  loading.value = true;
  const res = await listFile(queryParams.value);
  fileList.value = res.rows;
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
  fileFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: FileVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加文件";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: FileVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getFile(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改文件";
}

/** 提交按钮 */
const submitForm = () => {
  fileFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateFile(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addFile(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: FileVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除文件编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delFile(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('system/file/export', {
    ...queryParams.value
  }, `file_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
