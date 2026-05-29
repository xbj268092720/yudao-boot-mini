import request from '@/config/axios'

export interface SocialRoomVO {
  id?: number
  roomName: string
  coverUrl?: string
  ownerUserId?: number
  hostUserId?: number
  roomTemplateId?: number
  spaceTemplateId?: number
  status?: number
  recommendWeight?: number
  onlineCount?: number
  ownerNickname?: string
  roomStatus?: string
  spaceResourceId?: string
  createTime?: string
}

export const SocialRoomApi = {
  getRoomPage: async (params: any) => {
    return await request.get({ url: '/social/rooms/page', params })
  },

  createRoom: async (data: SocialRoomVO) => {
    return await request.post({ url: '/social/rooms/create', data })
  },

  updateRoom: async (data: SocialRoomVO) => {
    return await request.put({ url: '/social/rooms/update', data })
  },

  updateRoomStatus: async (id: number, status: number) => {
    return await request.put({ url: '/social/rooms/update-status', params: { id, status } })
  },

  setOwner: async (id: number, ownerUserId: number) => {
    return await request.put({ url: '/social/rooms/set-owner', params: { id, ownerUserId } })
  },

  setHost: async (id: number, hostUserId: number) => {
    return await request.put({ url: '/social/rooms/set-host', params: { id, hostUserId } })
  },

  kickOut: async (id: number, userId: number, reason?: string) => {
    return await request.put({ url: '/social/rooms/kick-user', params: { roomId: id, userId, reason } })
  },

  closeRoom: async (id: number, reason?: string) => {
    return await request.put({ url: '/social/rooms/close', params: { roomId: id, reason } })
  },

  lockSeat: async (roomId: number, seatNo: number, locked: boolean, reason?: string) => {
    return await request.put({ url: '/social/rooms/lock-seat', data: { roomId, seatNo, locked, reason } })
  },

  forceMute: async (roomId: number, seatNo: number, muted: boolean, reason?: string) => {
    return await request.put({ url: '/social/rooms/force-mute', data: { roomId, seatNo, muted, reason } })
  },

  getRuntimeOverview: async () => {
    return await request.get({ url: '/social/rooms/runtime-overview' })
  },

  getOperationLogPage: async (params: any) => {
    return await request.get({ url: '/social/rooms/operation-logs/page', params })
  }
}
