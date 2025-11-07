import axios from 'axios'
import { useAuth } from '../store/auth'

export const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080'

export const api = axios.create({ baseURL: API_URL })

export function attachAuth(token: string | null) {
  api.interceptors.request.clear()
  api.interceptors.request.use(config => {
    if (token) config.headers = { ...config.headers, Authorization: `Bearer ${token}` }
    return config
  })
}

export function useApi() {
  const { token } = useAuth()
  attachAuth(token)
  return api
}

