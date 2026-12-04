import {useEffect,useState} from 'react'
import {X} from 'lucide-react'

export default function Modal({title,initial,onClose,onSave,children,wide=false}){
 const [busy,setBusy]=useState(false),[error,setError]=useState('')
 async function submit(e){e.preventDefault();setBusy(true);setError('');const data=Object.fromEntries(new FormData(e.currentTarget).entries());try{await onSave(data)}catch(err){setError(err.message)}finally{setBusy(false)}}
 return <div className="overlay" onMouseDown={e=>e.target===e.currentTarget&&onClose()}><form className={`modal ${wide?'wide':''}`} onSubmit={submit}>
  <div className="modal-head"><div><span className="kicker">PROJECT MANAGEMENT TOOL</span><h2>{title}</h2></div><button type="button" className="icon-btn" onClick={onClose}><X size={18}/></button></div>
  {children(initial)}
  {error&&<p className="error-text">{error}</p>}
  <div className="modal-actions"><button type="button" className="btn ghost" onClick={onClose}>Cancel</button><button className="btn primary" disabled={busy}>{busy?'Saving...':'Save changes'}</button></div>
 </form></div>
}
