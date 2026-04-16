<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="开始时间" prop="startDate">
              <el-date-picker clearable
                v-model="queryParams.startDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择开始时间"
              />
            </el-form-item>
            <el-form-item label="结束时间" prop="endDate">
              <el-date-picker clearable
                v-model="queryParams.endDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="请选择结束时间"
              />
            </el-form-item>
            <el-form-item label="文件大小，单位字节" prop="fileSize">
              <el-input v-model="queryParams.fileSize" placeholder="请输入文件大小，单位字节" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文件存储地址" prop="fileUrl">
              <el-input v-model="queryParams.fileUrl" placeholder="请输入文件存储地址" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="文件MD5" prop="fileMd5">
              <el-input v-model="queryParams.fileMd5" placeholder="请输入文件MD5" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="打包列表分类" prop="class">
              <el-input v-model="queryParams.class" placeholder="请输入打包列表分类" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['system:fileZip:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['system:fileZip:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['system:fileZip:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['system:fileZip:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="fileZipList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="开始时间" align="center" prop="startDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.startDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="结束时间" align="center" prop="endDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.endDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="打包状态" align="center" prop="status" />
        <el-table-column label="文件大小，单位字节" align="center" prop="fileSize" />
        <el-table-column label="文件存储地址" align="center" prop="fileUrl" />
        <el-table-column label="文件MD5" align="center" prop="fileMd5" />
        <el-table-column label="打包列表分类" align="center" prop="class" />
        <el-table-column label="备注" align="center" prop="remark" />
        <el-table-column label="操作" align="center" fixed="right"  class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['system:fileZip:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['system:fileZip:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改打包历史对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="fileZipFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="开始时间" prop="startDate">
          <el-date-picker clearable
            v-model="form.startDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择开始时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="结束时间" prop="endDate">
          <el-date-picker clearable
            v-model="form.endDate"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择结束时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="文件大小，单位字节" prop="fileSize">
          <el-input v-model="form.fileSize" placeholder="请输入文件大小，单位字节" />
        </el-form-item>
        <el-form-item label="文件存储地址" prop="fileUrl">
            <el-input v-model="form.fileUrl" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="文件MD5" prop="fileMd5">
          <el-input v-model="form.fileMd5" placeholder="请输入文件MD5" />
        </el-form-item>
        <el-form-item label="打包列表分类" prop="class">
          <el-input v-model="form.class" placeholder="请输入打包列表分类" />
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

<script setup name="FileZip" lang="ts">
import { listFileZip, getFileZip, delFileZip, addFileZip, updateFileZip } from '@/api/system/fileZip';
import { FileZipVO, FileZipQuery, FileZipForm } from '@/api/system/fileZip/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const fileZipList = ref<FileZipVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const fileZipFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: FileZipForm = {
  id: undefined,
  startDate: undefined,
  endDate: undefined,
  status: undefined,
  fileSize: undefined,
  fileUrl: undefined,
  fileMd5: undefined,
  class: undefined,
  remark: undefined,
}
const data = reactive<PageData<FileZipForm, FileZipQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    startDate: undefined,
    endDate: undefined,
    status: undefined,
    fileSize: undefined,
    fileUrl: undefined,
    fileMd5: undefined,
    class: undefined,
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

/** 查询打包历史列表 */
const getList = async () => {
  loading.value = true;
  const res = await listFileZip(queryParams.value);
  fileZipList.value = res.rows;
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
  fileZipFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: FileZipVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加打包历史";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: FileZipVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getFileZip(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改打包历史";
}

/** 提交按钮 */
const submitForm = () => {
  fileZipFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateFileZip(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addFileZip(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: FileZipVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除打包历史编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delFileZip(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('system/fileZip/export', {
    ...queryParams.value
  }, `fileZip_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
