<template>
  <ContentWrap>
    <el-button type="primary" plain @click="openForm()" v-hasPermi="['social:space-template:create']">
      新增空间模板
    </el-button>
  </ContentWrap>

  <ContentWrap>
    <el-table v-loading="loading" :data="list" stripe>
      <el-table-column label="ID" prop="id" width="90" />
      <el-table-column label="模板名" prop="name" min-width="160" />
      <el-table-column label="资源ID" prop="resourceId" min-width="140" />
      <el-table-column label="资源版本" prop="resourceVersion" width="120" />
      <el-table-column label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
            {{ scope.row.status === 1 ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" fixed="right">
        <template #default="scope">
          <el-button link type="primary" @click="openForm(scope.row)" v-hasPermi="['social:space-template:update']">
            编辑
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <Pagination
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />
  </ContentWrap>

  <el-dialog :title="formData.id ? '编辑空间模板' : '新增空间模板'" v-model="formVisible" width="780px">
    <el-form ref="formRef" :model="formData" :rules="rules" label-width="120px">
      <el-form-item label="模板名" prop="name">
        <el-input v-model="formData.name" maxlength="64" />
      </el-form-item>
      <el-form-item label="资源ID" prop="resourceId">
        <el-input v-model="formData.resourceId" />
      </el-form-item>
      <el-form-item label="资源版本" prop="resourceVersion">
        <el-input v-model="formData.resourceVersion" />
      </el-form-item>
      <el-form-item label="座位布局JSON" prop="seatLayoutJson">
        <el-input v-model="formData.seatLayoutJson" type="textarea" :rows="4" />
      </el-form-item>
      <el-form-item label="相机配置JSON" prop="cameraConfigJson">
        <el-input v-model="formData.cameraConfigJson" type="textarea" :rows="4" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="1">启用</el-radio>
          <el-radio :value="0">禁用</el-radio>
        </el-radio-group>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="formVisible = false">取消</el-button>
      <el-button type="primary" :loading="submitting" @click="submitForm">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { SocialSpaceTemplateApi, SocialSpaceTemplateVO } from '@/api/social/space-template'

defineOptions({ name: 'SocialSpaceTemplateAdmin' })

const message = useMessage()
const loading = ref(false)
const submitting = ref(false)
const list = ref<SocialSpaceTemplateVO[]>([])
const total = ref(0)
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10
})

const formVisible = ref(false)
const formRef = ref()
const formData = ref<SocialSpaceTemplateVO>({
  name: '',
  resourceId: '',
  resourceVersion: '',
  seatLayoutJson: '[]',
  cameraConfigJson: '{}',
  status: 1
})

const rules = reactive({
  name: [{ required: true, message: '请输入模板名', trigger: 'blur' }]
})

const getList = async () => {
  loading.value = true
  try {
    const page = await SocialSpaceTemplateApi.getSpaceTemplatePage(queryParams)
    list.value = page.list || []
    total.value = page.total || 0
  } finally {
    loading.value = false
  }
}

const resetForm = () => {
  formData.value = {
    name: '',
    resourceId: '',
    resourceVersion: '',
    seatLayoutJson: '[]',
    cameraConfigJson: '{}',
    status: 1
  }
  formRef.value?.resetFields()
}

const openForm = (row?: SocialSpaceTemplateVO) => {
  resetForm()
  if (row) {
    formData.value = { ...row }
  }
  formVisible.value = true
}

const submitForm = async () => {
  await formRef.value.validate()
  submitting.value = true
  try {
    if (formData.value.id) {
      await SocialSpaceTemplateApi.updateSpaceTemplate(formData.value)
    } else {
      await SocialSpaceTemplateApi.createSpaceTemplate(formData.value)
    }
    message.success('保存成功')
    formVisible.value = false
    await getList()
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  getList()
})
</script>
