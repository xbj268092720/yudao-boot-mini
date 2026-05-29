import request from '@/config/axios'

export interface SocialChatAuditVO {
  id?: number
  roomId?: number
  senderUserId?: number
  content?: string
  auditStatus?: string
  rejectReason?: string
  createTime?: string
}

export const SocialChatAuditApi = {
  getAuditPage: async (params: any) => {
    return await request.get({ url: '/social/chat-audits/page', params })
  },
  approve: async (id: number) => {
    return await request.put({ url: '/social/chat-audits/approve', data: { id } })
  },
  reject: async (id: number, reason: string) => {
    return await request.put({ url: '/social/chat-audits/reject', data: { id, reason } })
  }
}

