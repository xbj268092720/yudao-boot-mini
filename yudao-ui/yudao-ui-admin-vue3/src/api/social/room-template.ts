import request from '@/config/axios'

export interface SocialRoomTemplateVO {
  id?: number
  name: string
  hostSeatCount?: number
  guestSeatCount?: number
  guestClickTake?: boolean
  defaultSpaceTemplateId?: number
  status?: number
  createTime?: string
}

export const SocialRoomTemplateApi = {
  getRoomTemplatePage: async (params: any) => {
    return await request.get({ url: '/social/room-templates/page', params })
  },

  createRoomTemplate: async (data: SocialRoomTemplateVO) => {
    return await request.post({ url: '/social/room-templates/create', data })
  },

  updateRoomTemplate: async (data: SocialRoomTemplateVO) => {
    return await request.put({ url: '/social/room-templates/update', data })
  },

  deleteRoomTemplate: async (id: number) => {
    return await request.delete({ url: '/social/room-templates/delete', params: { id } })
  }
}
