import { useState } from 'react'
import { Button, Paper, Stack, TextField, Typography } from '@mui/material'
import { useAuth } from '../store/auth'
import { api } from '../services/api'
import { useNavigate } from 'react-router-dom'

export default function Register() {
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState('')
  const { login } = useAuth()
  const navigate = useNavigate()

  const onSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setError('')
    try {
      const { data } = await api.post('/api/auth/register', { username, password })
      login(data.token)
      navigate('/')
    } catch (e: any) {
      setError(e?.response?.data?.message || 'Error de registro')
    }
  }

  return (
    <Paper sx={{ p: 3, maxWidth: 400, mx: 'auto' }}>
      <Typography variant="h5" gutterBottom>Registro</Typography>
      <form onSubmit={onSubmit}>
        <Stack spacing={2}>
          <TextField label="Usuario" value={username} onChange={e => setUsername(e.target.value)} required />
          <TextField label="Contraseña" type="password" value={password} onChange={e => setPassword(e.target.value)} required />
          {error && <Typography color="error">{error}</Typography>}
          <Button type="submit" variant="contained">Crear cuenta</Button>
        </Stack>
      </form>
    </Paper>
  )
}

