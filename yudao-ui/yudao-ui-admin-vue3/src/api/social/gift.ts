import request from '@/config/axios'

export interface SocialGiftVO {
  id?: number
  name: string
  giftCode: string
  priceCent: number
  effectKey?: string
  status: number
}

export interface SocialGiftRecordVO {
  id?: number
  roomId?: number
  senderUserId?: number
  receiverUserId?: number
  giftCode?: string
  giftCount?: number
  createTime?: string
}

export const SocialGiftApi = {
  getGiftPage: async (params: any) => {
    return await request.get({ url: '/social/gifts/page', params })
  },
  createGift: async (data: SocialGiftVO) => {
    return await request.post({ url: '/social/gifts/create', data })
  },
  updateGift: async (data: SocialGiftVO) => {
    return await request.put({ url: '/social/gifts/update', data })
  },
  getGiftRecordPage: async (params: any) => {
    return await request.get({ url: '/social/gift-records/page', params })
  }
}

