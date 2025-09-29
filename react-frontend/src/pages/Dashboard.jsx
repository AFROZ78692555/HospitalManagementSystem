import React, { useEffect, useState } from 'react'
import { me, logout } from '../api'

export default function Dashboard(){
  const [data,setData]=useState(null); const [err,setErr]=useState('');
  useEffect(()=>{ me().then(r=>setData(r.data)).catch(()=>setErr('Please login to view dashboard')) },[]);
  if(err) return <div className="alert alert-warning">{err}</div>
  if(!data) return <p>Loading...</p>
  return (
    <div className="card shadow-sm">
      <div className="card-body">
        <h3 className="mb-3">Welcome, {data.fullName}</h3>
        <div className="row">
          <div className="col-md-4"><b>Email:</b></div><div className="col-md-8">{data.email}</div>
          <div className="col-md-4"><b>Role:</b></div><div className="col-md-8">{data.role}</div>
        </div>
        <button className="btn btn-outline-secondary mt-3" onClick={()=>{logout();location.reload();}}>Logout</button>
      </div>
    </div>
  )
}
