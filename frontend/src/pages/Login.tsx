import { useState } from 'react'
import { Button, Paper, Stack, TextField, Typography } from '@mui/material'
import { useAuth } from '../store/auth'
import { api } from '../services/api'
import { Link, useNavigate } from 'react-router-dom'

export default function Login() {
  const [username, setUsername] = useState('admin')
  const [password, setPassword] = useState('admin123')
  const [error, setError] = useState('')
  const { login } = useAuth()
  const navigate = useNavigate()

  const onSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setError('')
    try {
      const { data } = await api.post('/api/auth/login', { username, password })
      login(data.token)
      navigate('/')
    } catch (e: any) {
      setError(e?.response?.data?.message || 'Error de autenticación')
    }
  }

  return (
    <Paper sx={{ p: 3, maxWidth: 400, mx: 'auto' }}>
      <Typography variant="h5" gutterBottom>Ingresar</Typography>
      <form onSubmit={onSubmit}>
        <Stack spacing={2}>
          <TextField label="Usuario" value={username} onChange={e => setUsername(e.target.value)} required />
          <TextField label="Contraseña" type="password" value={password} onChange={e => setPassword(e.target.value)} required />
          {error && <Typography color="error">{error}</Typography>}
          <Button type="submit" variant="contained">Entrar</Button>
          <Typography>¿No tienes cuenta? <Link to="/register">Regístrate</Link></Typography>
        </Stack>
      </form>
    </Paper>
  )
}

