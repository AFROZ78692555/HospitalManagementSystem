import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { signup } from '../api'

export default function Signup(){
  const [fullName,setFullName]=useState(''); const [email,setEmail]=useState(''); const [password,setPassword]=useState(''); const [role,setRole]=useState('PATIENT'); const [err,setErr]=useState(''); const nav=useNavigate();
  async function onSubmit(e){ e.preventDefault(); setErr(''); try{ await signup({fullName,email,password,role}); nav('/'); }catch(e){ setErr('Signup failed'); } }
  return (
    <div className="row justify-content-center">
      <div className="col-md-6">
        <div className="card shadow-sm">
          <div className="card-body">
            <h3 className="mb-3">Create account</h3>
            {err && <div className="alert alert-danger">{err}</div>}
            <form onSubmit={onSubmit} className="vstack gap-3">
              <div>
                <label className="form-label">Full Name</label>
                <input className="form-control" value={fullName} onChange={e=>setFullName(e.target.value)} required/>
              </div>
              <div>
                <label className="form-label">Email</label>
                <input className="form-control" value={email} onChange={e=>setEmail(e.target.value)} required/>
              </div>
              <div>
                <label className="form-label">Password</label>
                <input className="form-control" type="password" value={password} onChange={e=>setPassword(e.target.value)} required/>
              </div>
              <div>
                <label className="form-label">Role</label>
                <select className="form-select" value={role} onChange={e=>setRole(e.target.value)}>
                  <option value="PATIENT">Patient</option>
                  <option value="DOCTOR">Doctor</option>
                  <option value="ADMIN">Admin</option>
                </select>
              </div>
              <button className="btn btn-primary">Signup</button>
            </form>
          </div>
        </div>
      </div>
    </div>
  )
}
