<template>
  <ContentWrap>
    <el-table v-loading="loading" :data="list" stripe>
      <el-table-column label="ID" prop="id" width="80" />
      <el-table-column label="房间ID" prop="roomId" width="90" />
      <el-table-column label="发送人" prop="senderUserId" width="90" />
      <el-table-column label="内容" prop="content" min-width="220" />
      <el-table-column label="状态" prop="auditStatus" width="110" />
      <el-table-column label="拒绝原因" prop="rejectReason" min-width="180" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="scope">
          <el-button link type="primary" @click="approve(scope.row)" v-hasPermi="['social:chat-audit:approve']">通过</el-button>
          <el-button link type="danger" @click="openReject(scope.row)" v-hasPermi="['social:chat-audit:reject']">拒绝</el-button>
        </template>
      </el-table-column>
    </el-table>
    <Pagination :total="total" v-model:page="queryParams.pageNo" v-model:limit="queryParams.pageSize" @pagination="getList" />
  </ContentWrap>

  <el-dialog title="拒绝原因" v-model="rejectVisible" width="480px">
    <el-form :model="rejectForm" label-width="90px">
      <el-form-item label="记录ID"><el-input :model-value="rejectForm.id" disabled /></el-form-item>
      <el-form-item label="原因"><el-input v-model="rejectForm.reason" type="textarea" :rows="3" /></el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="rejectVisible = false">取消</el-button>
      <el-button type="danger" :loading="rejecting" @click="submitReject">确认拒绝</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { SocialChatAuditApi, SocialChatAuditVO } from '@/api/social/chat-audit'

defineOptions({ name: 'SocialChatAuditAdmin' })

const message = useMessage()
const loading = ref(false)
const rejecting = ref(false)
const list = ref<SocialChatAuditVO[]>([])
const total = ref(0)
const queryParams = reactive({ pageNo: 1, pageSize: 10 })

const rejectVisible = ref(false)
const rejectForm = reactive({ id: 0, reason: '' })

const getList = async () => {
  loading.value = true
  try {
    const page = await SocialChatAuditApi.getAuditPage(queryParams)
    list.value = page.list || []
    total.value = page.total || 0
  } finally {
    loading.value = false
  }
}

const approve = async (row: SocialChatAuditVO) => {
  if (!row.id) return
  await SocialChatAuditApi.approve(row.id)
  message.success('已通过')
  await getList()
}

const openReject = (row: SocialChatAuditVO) => {
  rejectForm.id = row.id || 0
  rejectForm.reason = row.rejectReason || ''
  rejectVisible.value = true
}

const submitReject = async () => {
  if (!rejectForm.id) return
  rejecting.value = true
  try {
    await SocialChatAuditApi.reject(rejectForm.id, rejectForm.reason || '人工审核拒绝')
    message.success('已拒绝')
    rejectVisible.value = false
    await getList()
  } finally {
    rejecting.value = false
  }
}

onMounted(() => {
  getList()
})
</script>

