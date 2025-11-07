import { useEffect, useState } from 'react'
import { Button, Dialog, DialogActions, DialogContent, DialogTitle, MenuItem, Paper, Stack, TextField, Typography } from '@mui/material'
import { useApi } from '../services/api'

type Lesson = { id?: number, title: string, content?: string, courseId: number }
type Course = { id: number, title: string }

export default function Lessons() {
  const api = useApi()
  const [lessons, setLessons] = useState<Lesson[]>([])
  const [courses, setCourses] = useState<Course[]>([])
  const [open, setOpen] = useState(false)
  const [form, setForm] = useState<Lesson>({ title: '', content: '', courseId: 0 })
  const [error, setError] = useState('')

  const load = async () => {
    const { data: l } = await api.get('/api/lessons')
    setLessons(l)
    const { data: c } = await api.get('/api/courses')
    setCourses(c)
  }
  useEffect(() => { load() }, [])

  const submit = async () => {
    try {
      await api.post('/api/lessons', form)
      setOpen(false)
      setForm({ title: '', content: '', courseId: 0 })
      load()
    } catch (e: any) { setError(e?.response?.data?.message || 'Error') }
  }

  return (
    <Stack spacing={2}>
      <Stack direction="row" justifyContent="space-between" alignItems="center">
        <Typography variant="h5">Lecciones</Typography>
        <Button variant="contained" onClick={() => setOpen(true)}>Nueva</Button>
      </Stack>
      <Stack spacing={1}>
        {lessons.map(l => (
          <Paper key={l.id} sx={{ p: 2 }}>
            <Typography variant="subtitle1">{l.title}</Typography>
            <Typography variant="body2">{l.content}</Typography>
          </Paper>
        ))}
      </Stack>
      <Dialog open={open} onClose={() => setOpen(false)}>
        <DialogTitle>Nueva Lección</DialogTitle>
        <DialogContent>
          <Stack spacing={2} sx={{ mt: 1 }}>
            <TextField label="Título" value={form.title} onChange={e => setForm({ ...form, title: e.target.value })} />
            <TextField label="Contenido" value={form.content} onChange={e => setForm({ ...form, content: e.target.value })} />
            <TextField select label="Curso" value={form.courseId} onChange={e => setForm({ ...form, courseId: Number(e.target.value) })}>
              <MenuItem value={0} disabled>Selecciona curso</MenuItem>
              {courses.map(c => <MenuItem key={c.id} value={c.id}>{c.title}</MenuItem>)}
            </TextField>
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

