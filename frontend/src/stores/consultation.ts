import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { ConsultationRequest, ConsultationResponse } from '@/types'
import { consultationApi } from '@/api'

export const useConsultationStore = defineStore('consultation', () => {
  const currentConsultation = ref<ConsultationResponse | null>(null)
  const isLoading = ref(false)
  const isCobrowseActive = ref(false)

  async function createConsultation(data: ConsultationRequest) {
    isLoading.value = true
    try {
      const { data: response } = await consultationApi.create(data)
      currentConsultation.value = response
      return response
    } finally {
      isLoading.value = false
    }
  }

  function setCobrowseActive(active: boolean) {
    isCobrowseActive.value = active
  }

  function clearConsultation() {
    currentConsultation.value = null
    isCobrowseActive.value = false
  }

  return {
    currentConsultation,
    isLoading,
    isCobrowseActive,
    createConsultation,
    setCobrowseActive,
    clearConsultation
  }
})
