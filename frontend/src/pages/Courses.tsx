import { useEffect, useState } from 'react'
import { Button, Dialog, DialogActions, DialogContent, DialogTitle, Paper, Stack, TextField, Typography } from '@mui/material'
import { useApi } from '../services/api'

type Course = { id?: number, title: string, description?: string }

export default function Courses() {
  const api = useApi()
  const [courses, setCourses] = useState<Course[]>([])
  const [open, setOpen] = useState(false)
  const [form, setForm] = useState<Course>({ title: '', description: '' })
  const [error, setError] = useState('')

  const load = async () => {
    const { data } = await api.get('/api/courses')
    setCourses(data)
  }
  useEffect(() => { load() }, [])

  const submit = async () => {
    try {
      await api.post('/api/courses', form)
      setOpen(false)
      setForm({ title: '', description: '' })
      load()
    } catch (e: any) { setError(e?.response?.data?.message || 'Error') }
  }

  return (
    <Stack spacing={2}>
      <Stack direction="row" justifyContent="space-between" alignItems="center">
        <Typography variant="h5">Cursos</Typography>
        <Button variant="contained" onClick={() => setOpen(true)}>Nuevo</Button>
      </Stack>
      <Stack spacing={1}>
        {courses.map(c => (
          <Paper key={c.id} sx={{ p: 2 }}>
            <Typography variant="subtitle1">{c.title}</Typography>
            <Typography variant="body2">{c.description}</Typography>
          </Paper>
        ))}
      </Stack>
      <Dialog open={open} onClose={() => setOpen(false)}>
        <DialogTitle>Nuevo Curso</DialogTitle>
        <DialogContent>
          <Stack spacing={2} sx={{ mt: 1 }}>
            <TextField label="Título" value={form.title} onChange={e => setForm({ ...form, title: e.target.value })} />
            <TextField label="Descripción" value={form.description} onChange={e => setForm({ ...form, description: e.target.value })} />
            {error && <Typography color="error">{error}</Typography>}
          </Stack>
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setOpen(false)}>Cancelar</Button>
          <Button onClick={submit} variant="contained">Guardar</Button>
        </DialogActions>
      </Dialog>
    </Stack>
  )
}

