import { Button, Stack, Typography } from '@mui/material'
import { Link } from 'react-router-dom'

export default function Dashboard() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Dashboard</Typography>
      <Stack direction="row" spacing={2}>
        <Button variant="contained" component={Link} to="/courses">Cursos</Button>
        <Button variant="contained" component={Link} to="/lessons">Lecciones</Button>
      </Stack>
    </Stack>
  )
}

