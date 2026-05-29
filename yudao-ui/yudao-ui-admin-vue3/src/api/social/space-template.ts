import request from '@/config/axios'

export interface SocialSpaceTemplateVO {
  id?: number
  name: string
  resourceId?: string
  resourceVersion?: string
  seatLayoutJson?: string
  cameraConfigJson?: string
  status?: number
  createTime?: string
}

export const SocialSpaceTemplateApi = {
  getSpaceTemplatePage: async (params: any) => {
    return await request.get({ url: '/social/space-templates/page', params })
  },

  createSpaceTemplate: async (data: SocialSpaceTemplateVO) => {
    return await request.post({ url: '/social/space-templates/create', data })
  },

  updateSpaceTemplate: async (data: SocialSpaceTemplateVO) => {
    return await request.put({ url: '/social/space-templates/update', data })
  }
}
