import axios from 'axios'
import type { InsuranceProduct, ConsultationRequest, ConsultationResponse } from '@/types'

const api = axios.create({
  baseURL: '/api',
  headers: {
    'Content-Type': 'application/json'
  }
})

export const productApi = {
  getAll: () => api.get<InsuranceProduct[]>('/products'),
  getByCategory: (category: string) => api.get<InsuranceProduct[]>(`/products/category/${category}`),
  getPopular: () => api.get<InsuranceProduct[]>('/products/popular'),
  getById: (id: number) => api.get<InsuranceProduct>(`/products/${id}`)
}

export const consultationApi = {
  create: (data: ConsultationRequest) => api.post<ConsultationResponse>('/consultations', data),
  getPending: () => api.get<ConsultationResponse[]>('/consultations/pending'),
  getBySessionCode: (code: string) => api.get<ConsultationResponse>(`/consultations/session/${code}`),
  updateStatus: (id: number, status: string) => api.patch<ConsultationResponse>(`/consultations/${id}/status`, { status }),
  updateCobrowseSession: (id: number, sessionId: string) => api.patch<ConsultationResponse>(`/consultations/${id}/cobrowse-session`, { sessionId })
}
