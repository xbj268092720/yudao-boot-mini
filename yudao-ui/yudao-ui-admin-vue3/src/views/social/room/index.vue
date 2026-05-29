<template>
  <ContentWrap>
    <el-button type="primary" plain @click="openForm()" v-hasPermi="['social:room:create']">
      新增房间
    </el-button>
  </ContentWrap>

  <ContentWrap>
    <el-row :gutter="12">
      <el-col :span="8"><el-statistic title="在线房间数" :value="overview.onlineRoomCount" /></el-col>
      <el-col :span="8"><el-statistic title="在线成员数" :value="overview.onlineMemberCount" /></el-col>
      <el-col :span="8"><el-statistic title="占用麦位数" :value="overview.seatOccupiedCount" /></el-col>
    </el-row>
  </ContentWrap>

  <ContentWrap>
    <el-table v-loading="loading" :data="list" stripe>
      <el-table-column label="ID" prop="id" width="90" />
      <el-table-column label="房间名" prop="roomName" min-width="180" />
      <el-table-column label="在线人数" prop="onlineCount" width="100" />
      <el-table-column label="房主" prop="ownerUserId" width="100" />
      <el-table-column label="主持人" prop="hostUserId" width="100" />
      <el-table-column label="模板ID" prop="roomTemplateId" width="110" />
      <el-table-column label="空间模板ID" prop="spaceTemplateId" width="130" />
      <el-table-column label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
            {{ scope.row.status === 1 ? '在线' : '下线' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" min-width="420" fixed="right">
        <template #default="scope">
          <el-button link type="primary" @click="openForm(scope.row)" v-hasPermi="['social:room:update']">
            编辑
          </el-button>
          <el-button link type="primary" @click="toggleStatus(scope.row)" v-hasPermi="['social:room:update-status']">
            {{ scope.row.status === 1 ? '下线' : '上线' }}
          </el-button>
          <el-button link type="primary" @click="openOwner(scope.row)" v-hasPermi="['social:room:set-owner']">
            设置房主
          </el-button>
          <el-button link type="primary" @click="openHost(scope.row)" v-hasPermi="['social:room:set-host']">
            设置主持
          </el-button>
          <el-button link type="danger" @click="openKick(scope.row)" v-hasPermi="['social:room:kick-out']">
            踢人
          </el-button>
          <el-button link type="danger" @click="closeRoom(scope.row)" v-hasPermi="['social:room:close']">
            关房
          </el-button>
          <el-button link type="warning" @click="openLock(scope.row)" v-hasPermi="['social:room:lock-seat']">
            锁麦
          </el-button>
          <el-button link type="warning" @click="openMute(scope.row)" v-hasPermi="['social:room:force-mute']">
            强制闭麦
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

  <ContentWrap>
    <el-table v-loading="logLoading" :data="operationLogs" stripe>
      <el-table-column label="日志ID" prop="id" width="90" />
      <el-table-column label="房间ID" prop="roomId" width="90" />
      <el-table-column label="操作人" prop="operatorUserId" width="90" />
      <el-table-column label="目标用户" prop="targetUserId" width="100" />
      <el-table-column label="操作类型" prop="operationType" min-width="140" />
      <el-table-column label="原因" prop="reason" min-width="160" />
      <el-table-column label="时间" prop="createTime" min-width="160" />
    </el-table>
    <Pagination
      :total="logTotal"
      v-model:page="logQueryParams.pageNo"
      v-model:limit="logQueryParams.pageSize"
      @pagination="getOperationLogs"
    />
  </ContentWrap>

  <el-dialog :title="formData.id ? '编辑房间' : '新增房间'" v-model="formVisible" width="680px">
    <el-form ref="formRef" :model="formData" :rules="rules" label-width="110px">
      <el-form-item label="房间名" prop="roomName">
        <el-input v-model="formData.roomName" maxlength="64" />
      </el-form-item>
      <el-form-item label="封面 URL" prop="coverUrl">
        <el-input v-model="formData.coverUrl" />
      </el-form-item>
      <el-form-item label="房主用户ID" prop="ownerUserId">
        <el-input-number v-model="formData.ownerUserId" :min="1" class="!w-full" />
      </el-form-item>
      <el-form-item label="主持用户ID" prop="hostUserId">
        <el-input-number v-model="formData.hostUserId" :min="1" class="!w-full" />
      </el-form-item>
      <el-form-item label="房间模板ID" prop="roomTemplateId">
        <el-input-number v-model="formData.roomTemplateId" :min="1" class="!w-full" />
      </el-form-item>
      <el-form-item label="空间模板ID" prop="spaceTemplateId">
        <el-input-number v-model="formData.spaceTemplateId" :min="1" class="!w-full" />
      </el-form-item>
      <el-form-item label="推荐权重" prop="recommendWeight">
        <el-input-number v-model="formData.recommendWeight" :min="0" class="!w-full" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-radio-group v-model="formData.status">
          <el-radio :value="1">在线</el-radio>
          <el-radio :value="0">下线</el-radio>
        </el-radio-group>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="formVisible = false">取消</el-button>
      <el-button type="primary" :loading="submitting" @click="submitForm">保存</el-button>
    </template>
  </el-dialog>

  <el-dialog title="踢人" v-model="kickVisible" width="460px">
    <el-form :model="kickForm" label-width="90px">
      <el-form-item label="房间ID">
        <el-input :model-value="kickForm.roomId" disabled />
      </el-form-item>
      <el-form-item label="用户ID">
        <el-input-number v-model="kickForm.userId" :min="1" class="!w-full" />
      </el-form-item>
      <el-form-item label="原因">
        <el-input v-model="kickForm.reason" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="kickVisible = false">取消</el-button>
      <el-button type="danger" :loading="kicking" @click="submitKick">确认踢出</el-button>
    </template>
  </el-dialog>

  <el-dialog title="设置房主" v-model="ownerVisible" width="440px">
    <el-form :model="ownerForm" label-width="90px">
      <el-form-item label="房间ID">
        <el-input :model-value="ownerForm.roomId" disabled />
      </el-form-item>
      <el-form-item label="房主用户ID">
        <el-input-number v-model="ownerForm.ownerUserId" :min="1" class="!w-full" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="ownerVisible = false">取消</el-button>
      <el-button type="primary" :loading="ownerSaving" @click="submitOwner">保存</el-button>
    </template>
  </el-dialog>

  <el-dialog title="设置主持" v-model="hostVisible" width="440px">
    <el-form :model="hostForm" label-width="90px">
      <el-form-item label="房间ID">
        <el-input :model-value="hostForm.roomId" disabled />
      </el-form-item>
      <el-form-item label="主持用户ID">
        <el-input-number v-model="hostForm.hostUserId" :min="1" class="!w-full" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="hostVisible = false">取消</el-button>
      <el-button type="primary" :loading="hostSaving" @click="submitHost">保存</el-button>
    </template>
  </el-dialog>

  <el-dialog title="锁麦" v-model="lockVisible" width="460px">
    <el-form :model="lockForm" label-width="90px">
      <el-form-item label="房间ID"><el-input :model-value="lockForm.roomId" disabled /></el-form-item>
      <el-form-item label="麦位号"><el-input-number v-model="lockForm.seatNo" :min="0" :max="8" class="!w-full" /></el-form-item>
      <el-form-item label="状态"><el-switch v-model="lockForm.locked" active-text="锁定" inactive-text="解锁" /></el-form-item>
      <el-form-item label="原因"><el-input v-model="lockForm.reason" /></el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="lockVisible = false">取消</el-button>
      <el-button type="warning" :loading="locking" @click="submitLock">确认</el-button>
    </template>
  </el-dialog>

  <el-dialog title="强制闭麦" v-model="muteVisible" width="460px">
    <el-form :model="muteForm" label-width="90px">
      <el-form-item label="房间ID"><el-input :model-value="muteForm.roomId" disabled /></el-form-item>
      <el-form-item label="麦位号"><el-input-number v-model="muteForm.seatNo" :min="0" :max="8" class="!w-full" /></el-form-item>
      <el-form-item label="状态"><el-switch v-model="muteForm.muted" active-text="闭麦" inactive-text="开麦" /></el-form-item>
      <el-form-item label="原因"><el-input v-model="muteForm.reason" /></el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="muteVisible = false">取消</el-button>
      <el-button type="warning" :loading="muting" @click="submitMute">确认</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { SocialRoomApi, SocialRoomVO } from '@/api/social/room'

defineOptions({ name: 'SocialRoomAdmin' })

const message = useMessage()
const loading = ref(false)
const submitting = ref(false)
const kicking = ref(false)
const locking = ref(false)
const muting = ref(false)
const list = ref<SocialRoomVO[]>([])
const total = ref(0)
const overview = reactive({ onlineRoomCount: 0, onlineMemberCount: 0, seatOccupiedCount: 0 })
const logLoading = ref(false)
const operationLogs = ref<any[]>([])
const logTotal = ref(0)
const logQueryParams = reactive({ pageNo: 1, pageSize: 10 })
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10
})

const formVisible = ref(false)
const formRef = ref()
const formData = ref<SocialRoomVO>({
  roomName: '',
  coverUrl: '',
  ownerUserId: undefined,
  hostUserId: undefined,
  roomTemplateId: undefined,
  spaceTemplateId: undefined,
  status: 1,
  recommendWeight: 0
})

const rules = reactive({
  roomName: [{ required: true, message: '请输入房间名', trigger: 'blur' }]
})

const kickVisible = ref(false)
const kickForm = reactive({
  roomId: 0,
  userId: undefined as number | undefined,
  reason: 'KICK_OUT'
})
const ownerVisible = ref(false)
const ownerSaving = ref(false)
const ownerForm = reactive({
  roomId: 0,
  ownerUserId: undefined as number | undefined
})
const hostVisible = ref(false)
const hostSaving = ref(false)
const hostForm = reactive({
  roomId: 0,
  hostUserId: undefined as number | undefined
})
const lockVisible = ref(false)
const lockForm = reactive({ roomId: 0, seatNo: 1, locked: true, reason: 'ADMIN_OPERATION' })
const muteVisible = ref(false)
const muteForm = reactive({ roomId: 0, seatNo: 1, muted: true, reason: 'ADMIN_OPERATION' })

const getList = async () => {
  loading.value = true
  try {
    const page = await SocialRoomApi.getRoomPage(queryParams)
    list.value = page.list || []
    total.value = page.total || 0
  } finally {
    loading.value = false
  }
}

const getOverview = async () => {
  const data = await SocialRoomApi.getRuntimeOverview()
  overview.onlineRoomCount = data?.onlineRoomCount || 0
  overview.onlineMemberCount = data?.onlineMemberCount || 0
  overview.seatOccupiedCount = data?.seatOccupiedCount || 0
}

const getOperationLogs = async () => {
  logLoading.value = true
  try {
    const page = await SocialRoomApi.getOperationLogPage(logQueryParams)
    operationLogs.value = page.list || []
    logTotal.value = page.total || 0
  } finally {
    logLoading.value = false
  }
}

const resetForm = () => {
  formData.value = {
    roomName: '',
    coverUrl: '',
    ownerUserId: undefined,
    hostUserId: undefined,
    roomTemplateId: undefined,
    spaceTemplateId: undefined,
    status: 1,
    recommendWeight: 0
  }
  formRef.value?.resetFields()
}

const openForm = (row?: SocialRoomVO) => {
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
      await SocialRoomApi.updateRoom(formData.value)
    } else {
      await SocialRoomApi.createRoom(formData.value)
    }
    message.success('保存成功')
    formVisible.value = false
    await getList()
  } finally {
    submitting.value = false
  }
}

const toggleStatus = async (row: SocialRoomVO) => {
  await SocialRoomApi.updateRoomStatus(row.id!, row.status === 1 ? 0 : 1)
  message.success('状态已更新')
  await getList()
}

const openKick = (row: SocialRoomVO) => {
  kickForm.roomId = row.id || 0
  kickForm.userId = undefined
  kickForm.reason = 'KICK_OUT'
  kickVisible.value = true
}

const submitKick = async () => {
  if (!kickForm.userId) {
    message.warning('请输入用户ID')
    return
  }
  kicking.value = true
  try {
    await SocialRoomApi.kickOut(kickForm.roomId, kickForm.userId, kickForm.reason)
    message.success('踢人成功')
    kickVisible.value = false
    await getOperationLogs()
  } finally {
    kicking.value = false
  }
}

const closeRoom = async (row: SocialRoomVO) => {
  await SocialRoomApi.closeRoom(row.id!, 'CLOSED_BY_ADMIN')
  message.success('关房成功')
  await Promise.all([getList(), getOverview(), getOperationLogs()])
}

const openOwner = (row: SocialRoomVO) => {
  ownerForm.roomId = row.id || 0
  ownerForm.ownerUserId = row.ownerUserId
  ownerVisible.value = true
}

const submitOwner = async () => {
  if (!ownerForm.ownerUserId) {
    message.warning('请输入房主用户ID')
    return
  }
  ownerSaving.value = true
  try {
    await SocialRoomApi.setOwner(ownerForm.roomId, ownerForm.ownerUserId)
    message.success('房主设置成功')
    ownerVisible.value = false
    await getList()
  } finally {
    ownerSaving.value = false
  }
}

const openHost = (row: SocialRoomVO) => {
  hostForm.roomId = row.id || 0
  hostForm.hostUserId = row.hostUserId
  hostVisible.value = true
}

const submitHost = async () => {
  if (!hostForm.hostUserId) {
    message.warning('请输入主持用户ID')
    return
  }
  hostSaving.value = true
  try {
    await SocialRoomApi.setHost(hostForm.roomId, hostForm.hostUserId)
    message.success('主持设置成功')
    hostVisible.value = false
    await getList()
  } finally {
    hostSaving.value = false
  }
}

const openLock = (row: SocialRoomVO) => {
  lockForm.roomId = row.id || 0
  lockForm.seatNo = 1
  lockForm.locked = true
  lockForm.reason = 'ADMIN_OPERATION'
  lockVisible.value = true
}

const submitLock = async () => {
  locking.value = true
  try {
    await SocialRoomApi.lockSeat(lockForm.roomId, lockForm.seatNo, lockForm.locked, lockForm.reason)
    message.success('锁麦操作已提交')
    lockVisible.value = false
    await getOperationLogs()
  } finally {
    locking.value = false
  }
}

const openMute = (row: SocialRoomVO) => {
  muteForm.roomId = row.id || 0
  muteForm.seatNo = 1
  muteForm.muted = true
  muteForm.reason = 'ADMIN_OPERATION'
  muteVisible.value = true
}

const submitMute = async () => {
  muting.value = true
  try {
    await SocialRoomApi.forceMute(muteForm.roomId, muteForm.seatNo, muteForm.muted, muteForm.reason)
    message.success('强制闭麦操作已提交')
    muteVisible.value = false
    await getOperationLogs()
  } finally {
    muting.value = false
  }
}

onMounted(() => {
  Promise.all([getList(), getOverview(), getOperationLogs()])
})
</script>
