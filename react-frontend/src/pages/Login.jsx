import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { login } from '../api'

export default function Login(){
  const [email,setEmail]=useState(''); const [password,setPassword]=useState(''); const [err,setErr]=useState(''); const nav=useNavigate();
  async function onSubmit(e){ e.preventDefault(); setErr(''); try{ await login({email,password}); nav('/'); }catch(e){ setErr('Invalid email or password'); } }
  return (
    <div className="row justify-content-center">
      <div className="col-md-6">
        <div className="card shadow-sm">
          <div className="card-body">
            <h3 className="mb-3">Login</h3>
            {err && <div className="alert alert-danger">{err}</div>}
            <form onSubmit={onSubmit} className="vstack gap-3">
              <div>
                <label className="form-label">Email</label>
                <input className="form-control" value={email} onChange={e=>setEmail(e.target.value)} required/>
              </div>
              <div>
                <label className="form-label">Password</label>
                <input className="form-control" type="password" value={password} onChange={e=>setPassword(e.target.value)} required/>
              </div>
              <button className="btn btn-primary">Login</button>
            </form>
          </div>
        </div>
      </div>
    </div>
  )
}
