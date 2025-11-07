import { Routes, Route, Navigate, Link } from 'react-router-dom'
import { CssBaseline, AppBar, Toolbar, Typography, Button, Container } from '@mui/material'
import Login from './pages/Login'
import Register from './pages/Register'
import Dashboard from './pages/Dashboard'
import Courses from './pages/Courses'
import Lessons from './pages/Lessons'
import { AuthProvider, useAuth } from './store/auth'

function PrivateRoute({ children }: { children: JSX.Element }) {
  const { token } = useAuth()
  return token ? children : <Navigate to="/login" replace />
}

function Nav() {
  const { token, logout } = useAuth()
  return (
    <AppBar position="static">
      <Toolbar>
        <Typography variant="h6" sx={{ flexGrow: 1 }}>
          <Link to="/" style={{ color: '#fff', textDecoration: 'none' }}>Educación</Link>
        </Typography>
        {token ? <Button color="inherit" onClick={logout}>Salir</Button> : <Button color="inherit" component={Link} to="/login">Login</Button>}
      </Toolbar>
    </AppBar>
  )
}

export default function App() {
  return (
    <AuthProvider>
      <CssBaseline />
      <Nav />
      <Container sx={{ mt: 3 }}>
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />
          <Route path="/" element={<PrivateRoute><Dashboard /></PrivateRoute>} />
          <Route path="/courses" element={<PrivateRoute><Courses /></PrivateRoute>} />
          <Route path="/lessons" element={<PrivateRoute><Lessons /></PrivateRoute>} />
        </Routes>
      </Container>
    </AuthProvider>
  )
}

