export interface InsuranceProduct {
  id: number
  name: string
  category: string
  description: string
  monthlyPremium: number
  coverageAmount: string
  imageUrl: string
  features: string
  isPopular: boolean
}

export interface ConsultationRequest {
  customerName: string
  phoneNumber: string
  email?: string
  productCategory: string
  inquiryContent?: string
}

export interface ConsultationResponse {
  id: number
  customerName: string
  phoneNumber: string
  email?: string
  productCategory: string
  inquiryContent?: string
  status: string
  cobrowseSessionCode: string
  createdAt: string
}
