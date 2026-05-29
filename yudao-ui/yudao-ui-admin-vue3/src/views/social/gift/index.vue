<template>
  <ContentWrap>
    <el-button type="primary" plain @click="openForm()" v-hasPermi="['social:gift:create']">新增礼物</el-button>
  </ContentWrap>
  <ContentWrap>
    <el-table v-loading="loading" :data="list" stripe>
      <el-table-column label="ID" prop="id" width="80" />
      <el-table-column label="名称" prop="name" min-width="140" />
      <el-table-column label="编码" prop="giftCode" min-width="120" />
      <el-table-column label="价格(分)" prop="priceCent" width="100" />
      <el-table-column label="特效Key" prop="effectKey" min-width="120" />
      <el-table-column label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">{{ scope.row.status === 1 ? '上架' : '下架' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100" fixed="right">
        <template #default="scope">
          <el-button link type="primary" @click="openForm(scope.row)" v-hasPermi="['social:gift:update']">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>
    <Pagination :total="total" v-model:page="queryParams.pageNo" v-model:limit="queryParams.pageSize" @pagination="getList" />
  </ContentWrap>
  <ContentWrap>
    <el-table v-loading="recordLoading" :data="records" stripe>
      <el-table-column label="流水ID" prop="id" width="90" />
      <el-table-column label="房间ID" prop="roomId" width="90" />
      <el-table-column label="发送人" prop="senderUserId" width="90" />
      <el-table-column label="接收人" prop="receiverUserId" width="90" />
      <el-table-column label="礼物编码" prop="giftCode" min-width="120" />
      <el-table-column label="数量" prop="giftCount" width="80" />
      <el-table-column label="时间" prop="createTime" min-width="160" />
    </el-table>
  </ContentWrap>

  <el-dialog :title="formData.id ? '编辑礼物' : '新增礼物'" v-model="formVisible" width="580px">
    <el-form ref="formRef" :model="formData" :rules="rules" label-width="100px">
      <el-form-item label="名称" prop="name"><el-input v-model="formData.name" /></el-form-item>
      <el-form-item label="编码" prop="giftCode"><el-input v-model="formData.giftCode" /></el-form-item>
      <el-form-item label="价格(分)" prop="priceCent"><el-input-number v-model="formData.priceCent" :min="0" class="!w-full" /></el-form-item>
      <el-form-item label="特效Key" prop="effectKey"><el-input v-model="formData.effectKey" /></el-form-item>
      <el-form-item label="状态" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="1">上架</el-radio>
          <el-radio :value="0">下架</el-radio>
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
import { SocialGiftApi, SocialGiftVO, SocialGiftRecordVO } from '@/api/social/gift'

defineOptions({ name: 'SocialGiftAdmin' })

const message = useMessage()
const loading = ref(false)
const recordLoading = ref(false)
const submitting = ref(false)
const list = ref<SocialGiftVO[]>([])
const records = ref<SocialGiftRecordVO[]>([])
const total = ref(0)
const queryParams = reactive({ pageNo: 1, pageSize: 10 })

const formVisible = ref(false)
const formRef = ref()
const formData = ref<SocialGiftVO>({ name: '', giftCode: '', priceCent: 0, effectKey: '', status: 1 })
const rules = reactive({
  name: [{ required: true, message: '请输入名称', trigger: 'blur' }],
  giftCode: [{ required: true, message: '请输入编码', trigger: 'blur' }]
})

const getList = async () => {
  loading.value = true
  try {
    const page = await SocialGiftApi.getGiftPage(queryParams)
    list.value = page.list || []
    total.value = page.total || 0
  } finally {
    loading.value = false
  }
}

const getRecords = async () => {
  recordLoading.value = true
  try {
    const page = await SocialGiftApi.getGiftRecordPage({ pageNo: 1, pageSize: 20 })
    records.value = page.list || []
  } finally {
    recordLoading.value = false
  }
}

const openForm = (row?: SocialGiftVO) => {
  formData.value = row ? { ...row } : { name: '', giftCode: '', priceCent: 0, effectKey: '', status: 1 }
  formVisible.value = true
}

const submitForm = async () => {
  await formRef.value.validate()
  submitting.value = true
  try {
    if (formData.value.id) {
      await SocialGiftApi.updateGift(formData.value)
    } else {
      await SocialGiftApi.createGift(formData.value)
    }
    message.success('保存成功')
    formVisible.value = false
    await Promise.all([getList(), getRecords()])
  } finally {
    submitting.value = false
  }
}

onMounted(async () => {
  await Promise.all([getList(), getRecords()])
})
</script>

