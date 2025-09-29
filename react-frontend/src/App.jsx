import React from 'react'
import { Routes, Route, Link } from 'react-router-dom'
import Login from './pages/Login'
import Signup from './pages/Signup'
import Dashboard from './pages/Dashboard'

export default function App(){
  return (
    <div className="container py-4">
      <nav className="navbar navbar-expand-lg bg-white border rounded-3 shadow-sm p-3 mb-4">
        <div className="container-fluid">
          <span className="navbar-brand fw-bold">HMS</span>
          <div className="ms-auto">
            <Link className="btn btn-outline-primary me-2" to="/">Dashboard</Link>
            <Link className="btn btn-outline-secondary me-2" to="/login">Login</Link>
            <Link className="btn btn-primary" to="/signup">Signup</Link>
          </div>
        </div>
      </nav>
      <Routes>
        <Route path="/" element={<Dashboard/>}/>
        <Route path="/login" element={<Login/>}/>
        <Route path="/signup" element={<Signup/>}/>
      </Routes>
    </div>
  )
}
