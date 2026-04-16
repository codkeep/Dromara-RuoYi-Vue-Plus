<template>
  <div class="upload-file">
    <el-upload
      ref="fileUploadRef"
      multiple
      :action="uploadAction"
      :before-upload="handleBeforeUpload"
      :file-list="fileList"
      :limit="limit"
      :accept="fileAccept"
      :data="uploadExtraData"
      :on-error="handleUploadError"
      :on-exceed="handleExceed"
      :on-success="handleUploadSuccess"
      :show-file-list="false"
      :headers="headers"
      class="upload-file-uploader"
      v-if="!disabled"
    >
      <el-button type="primary">选取文件</el-button>
    </el-upload>
    <div v-if="showTip && !disabled" class="el-upload__tip">
      请上传
      <template v-if="fileSize">
        大小不超过 <b style="color: #f56c6c">{{ fileSize }}MB</b>
      </template>
      <template v-if="fileType?.length">
        格式为 <b style="color: #f56c6c">{{ fileType.join('/') }}</b>
      </template>
      的文件
    </div>
    <transition-group class="upload-file-list el-upload-list el-upload-list--text" name="el-fade-in-linear" tag="ul">
      <li v-for="(file, index) in fileList" :key="file.uid" class="el-upload-list__item ele-upload-list__item-content">
        <el-link :underline="false" @click="handleDownload(file)">
          <span class="el-icon-document"> {{ getFileName(file.name) }} </span>
        </el-link>
        <div class="ele-upload-list__item-content-action">
          <el-button type="danger" v-if="!disabled" link @click="handleDelete(index)">删除</el-button>
        </div>
      </li>
    </transition-group>
  </div>
</template>

<script setup lang="ts">
import { propTypes } from '@/utils/propTypes';
import { delFile, listFile, listFileByIds } from '@/api/system/file';
import { globalHeaders } from '@/utils/request';

const props = defineProps({
  modelValue: {
    type: [String, Object, Array],
    default: ''
  },
  limit: propTypes.number.def(5),
  fileSize: propTypes.number.def(20),
  fileType: propTypes.array.def([]),
  isShowTip: propTypes.bool.def(true),
  disabled: propTypes.bool.def(false),
  businessType: propTypes.string.def(''),
  businessId: {
    type: [String, Number],
    default: undefined
  },
  position: propTypes.number.def(undefined),
  documentTypeId: {
    type: [String, Number],
    default: undefined
  }
});

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const emit = defineEmits(['update:modelValue']);
const uploadCount = ref(0);
const uploadList = ref<any[]>([]);
const baseUrl = import.meta.env.VITE_APP_BASE_API;
const uploadAction = `${baseUrl}/system/file/upload`;
const headers = ref(globalHeaders());
const fileList = ref<any[]>([]);
const fileUploadRef = ref<ElUploadInstance>();
const showTip = computed(() => props.isShowTip && (props.fileType?.length || props.fileSize));
const fileAccept = computed(() => (props.fileType?.length ? props.fileType.map((type) => `.${type}`).join(',') : ''));
const hasBusinessQuery = computed(() => props.businessType && props.businessId !== undefined && props.businessId !== null && props.businessId !== '');
const lastLoadedKey = ref('');
let syncSequence = 0;

const uploadExtraData = computed(() => {
  const data: Record<string, any> = {
    businessType: props.businessType
  };
  if (props.businessId !== undefined && props.businessId !== null && props.businessId !== '') {
    data.businessId = props.businessId;
  }
  if (props.position !== undefined && props.position !== null) {
    data.position = props.position;
  }
  if (props.documentTypeId !== undefined && props.documentTypeId !== null && props.documentTypeId !== '') {
    data.documentTypeId = props.documentTypeId;
  }
  return data;
});

const normalizeModelValue = (value: any) => {
  if (!value) {
    return '';
  }
  if (Array.isArray(value)) {
    return value.map((v) => String(v).trim()).filter((v) => v).join(',');
  }
  return String(value)
    .split(',')
    .map((v) => v.trim())
    .filter((v) => v)
    .join(',');
};

const buildQueryKey = () => {
  if (hasBusinessQuery.value) {
    return `business:${props.businessType}:${props.businessId}:${props.position ?? ''}`;
  }
  return `ids:${normalizeModelValue(props.modelValue)}`;
};

const syncFileList = async (force = false) => {
  const currentKey = buildQueryKey();
  if (!force && currentKey === lastLoadedKey.value) {
    return;
  }
  const currentSequence = ++syncSequence;
  if (hasBusinessQuery.value) {
    const res = await listFile({
      pageNum: 1,
      pageSize: 100,
      businessType: props.businessType,
      businessId: props.businessId,
      position: props.position
    });
    if (currentSequence !== syncSequence) {
      return;
    }
    let seed = 1;
    fileList.value = (res.rows || []).map((item: any) => ({
      uid: `${item.id}_${seed++}`,
      name: item.originalFileName || item.fileName,
      fileId: item.id
    }));
    const nextValue = listToString(fileList.value);
    if (nextValue !== normalizeModelValue(props.modelValue)) {
      emit('update:modelValue', nextValue);
    }
    lastLoadedKey.value = currentKey;
    return;
  }
  const val = props.modelValue;
  if (!val) {
    fileList.value = [];
    lastLoadedKey.value = currentKey;
    return;
  }
  let ids: Array<string | number> = [];
  if (Array.isArray(val)) {
    ids = val;
  } else {
    ids = String(val)
      .split(',')
      .map((v) => v.trim())
      .filter((v) => v);
  }
  if (!ids.length) {
    fileList.value = [];
    lastLoadedKey.value = currentKey;
    return;
  }
  const res = await listFileByIds(ids.join(','));
  if (currentSequence !== syncSequence) {
    return;
  }
  let seed = 1;
  fileList.value = (res.data || []).map((item: any) => ({
    uid: `${item.id}_${seed++}`,
    name: item.originalFileName || item.fileName,
    fileId: item.id
  }));
  lastLoadedKey.value = currentKey;
};

watch(
  () => [props.businessType, props.businessId, props.position],
  async () => {
    lastLoadedKey.value = '';
    await syncFileList();
  },
  { immediate: true }
);

watch(
  () => props.modelValue,
  async () => {
    if (hasBusinessQuery.value) {
      return;
    }
    await syncFileList();
  },
  { immediate: true }
);

const handleBeforeUpload = (file: any) => {
  if (props.fileType?.length) {
    const fileName = file.name.split('.');
    const fileExt = fileName[fileName.length - 1];
    const isTypeOk = props.fileType.indexOf(fileExt) >= 0;
    if (!isTypeOk) {
      proxy?.$modal.msgError(`文件格式不正确, 请上传${props.fileType.join('/')}格式文件!`);
      return false;
    }
  }
  if (file.name.includes(',')) {
    proxy?.$modal.msgError('文件名不正确，不能包含英文逗号!');
    return false;
  }
  if (props.fileSize) {
    const isLt = file.size / 1024 / 1024 < props.fileSize;
    if (!isLt) {
      proxy?.$modal.msgError(`上传文件大小不能超过 ${props.fileSize} MB!`);
      return false;
    }
  }
  proxy?.$modal.loading('正在上传文件，请稍候...');
  uploadCount.value++;
  return true;
};

const handleExceed = () => {
  proxy?.$modal.msgError(`上传文件数量不能超过 ${props.limit} 个!`);
};

const handleUploadError = () => {
  proxy?.$modal.msgError('上传文件失败');
  proxy?.$modal.closeLoading();
};

const handleUploadSuccess = (res: any) => {
  if (res.code === 200) {
    uploadList.value.push({
      name: res.data.fileName,
      fileId: res.data.fileId
    });
    uploadedSuccessfully();
    return;
  }
  uploadCount.value--;
  proxy?.$modal.closeLoading();
  proxy?.$modal.msgError(res.msg || '上传失败');
  uploadedSuccessfully();
};

const handleDownload = (file: any) => {
  if (!file.fileId) {
    return;
  }
  proxy?.$download.file(file.fileId);
};

const handleDelete = async (index: number) => {
  const fileId = fileList.value[index].fileId;
  await delFile(fileId);
  if (hasBusinessQuery.value) {
    lastLoadedKey.value = '';
    await syncFileList(true);
    return;
  }
  fileList.value.splice(index, 1);
  emit('update:modelValue', listToString(fileList.value));
};

const uploadedSuccessfully = () => {
  if (uploadCount.value > 0 && uploadList.value.length === uploadCount.value) {
    fileList.value = fileList.value.filter((f) => f.fileId !== undefined).concat(uploadList.value);
    uploadList.value = [];
    uploadCount.value = 0;
    emit('update:modelValue', listToString(fileList.value));
    proxy?.$modal.closeLoading();
    lastLoadedKey.value = '';
    syncFileList(true);
  }
};

const getFileName = (name: string) => {
  if (name.lastIndexOf('/') > -1) {
    return name.slice(name.lastIndexOf('/') + 1);
  }
  return name;
};

const listToString = (list: any[]) => {
  return list
    .map((item) => item.fileId)
    .filter((id) => id !== undefined && id !== null && id !== '')
    .join(',');
};
</script>

<style lang="scss" scoped>
.upload-file-uploader {
  margin-bottom: 5px;
}

.upload-file-list .el-upload-list__item {
  border: 1px solid #e4e7ed;
  line-height: 2;
  margin-bottom: 10px;
  position: relative;
}

.upload-file-list .ele-upload-list__item-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: inherit;
}
</style>

