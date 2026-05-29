<template>
  <ContentWrap>
    <el-button type="primary" plain @click="openForm()" v-hasPermi="['social:room-template:create']">
      新增房间模板
    </el-button>
  </ContentWrap>

  <ContentWrap>
    <el-table v-loading="loading" :data="list" stripe>
      <el-table-column label="ID" prop="id" width="90" />
      <el-table-column label="模板名" prop="name" min-width="180" />
      <el-table-column label="主持位数" prop="hostSeatCount" width="100" />
      <el-table-column label="嘉宾位数" prop="guestSeatCount" width="100" />
      <el-table-column label="可点上麦" width="120">
        <template #default="scope">
          <el-tag :type="scope.row.guestClickTake ? 'success' : 'info'">
            {{ scope.row.guestClickTake ? '是' : '否' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="默认空间模板ID" prop="defaultSpaceTemplateId" width="150" />
      <el-table-column label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
            {{ scope.row.status === 1 ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="scope">
          <el-button link type="primary" @click="openForm(scope.row)" v-hasPermi="['social:room-template:update']">
            编辑
          </el-button>
          <el-button link type="danger" @click="handleDelete(scope.row.id)" v-hasPermi="['social:room-template:delete']">
            删除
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

  <el-dialog :title="formData.id ? '编辑房间模板' : '新增房间模板'" v-model="formVisible" width="620px">
    <el-form ref="formRef" :model="formData" :rules="rules" label-width="130px">
      <el-form-item label="模板名" prop="name">
        <el-input v-model="formData.name" maxlength="64" />
      </el-form-item>
      <el-form-item label="主持位数" prop="hostSeatCount">
        <el-input-number v-model="formData.hostSeatCount" :min="1" class="!w-full" />
      </el-form-item>
      <el-form-item label="嘉宾位数" prop="guestSeatCount">
        <el-input-number v-model="formData.guestSeatCount" :min="1" class="!w-full" />
      </el-form-item>
      <el-form-item label="可点上麦" prop="guestClickTake">
        <el-switch v-model="formData.guestClickTake" />
      </el-form-item>
      <el-form-item label="默认空间模板ID" prop="defaultSpaceTemplateId">
        <el-input-number v-model="formData.defaultSpaceTemplateId" :min="1" class="!w-full" />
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
import { SocialRoomTemplateApi, SocialRoomTemplateVO } from '@/api/social/room-template'

defineOptions({ name: 'SocialRoomTemplateAdmin' })

const message = useMessage()
const loading = ref(false)
const submitting = ref(false)
const list = ref<SocialRoomTemplateVO[]>([])
const total = ref(0)
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10
})

const formVisible = ref(false)
const formRef = ref()
const formData = ref<SocialRoomTemplateVO>({
  name: '',
  hostSeatCount: 1,
  guestSeatCount: 8,
  guestClickTake: true,
  defaultSpaceTemplateId: undefined,
  status: 1
})

const rules = reactive({
  name: [{ required: true, message: '请输入模板名', trigger: 'blur' }]
})

const getList = async () => {
  loading.value = true
  try {
    const page = await SocialRoomTemplateApi.getRoomTemplatePage(queryParams)
    list.value = page.list || []
    total.value = page.total || 0
  } finally {
    loading.value = false
  }
}

const resetForm = () => {
  formData.value = {
    name: '',
    hostSeatCount: 1,
    guestSeatCount: 8,
    guestClickTake: true,
    defaultSpaceTemplateId: undefined,
    status: 1
  }
  formRef.value?.resetFields()
}

const openForm = (row?: SocialRoomTemplateVO) => {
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
      await SocialRoomTemplateApi.updateRoomTemplate(formData.value)
    } else {
      await SocialRoomTemplateApi.createRoomTemplate(formData.value)
    }
    message.success('保存成功')
    formVisible.value = false
    await getList()
  } finally {
    submitting.value = false
  }
}

const handleDelete = async (id?: number) => {
  if (!id) {
    return
  }
  await message.delConfirm()
  await SocialRoomTemplateApi.deleteRoomTemplate(id)
  message.success('删除成功')
  await getList()
}

onMounted(() => {
  getList()
})
</script>
