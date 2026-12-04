const call=async(path,options={})=>{
 const res=await fetch(path,{headers:{'Content-Type':'application/json',...options.headers},...options})
 if(!res.ok){let msg=`Request failed (${res.status})`;try{msg=(await res.json()).message||msg}catch{};throw new Error(msg)}
 return res.status===204?null:res.json()
}
export const api={
 projects:()=>call('/api/projects'),
 createProject:data=>call('/api/projects',{method:'POST',body:JSON.stringify(data)}),
 updateProject:(id,data)=>call(`/api/projects/${id}`,{method:'PUT',body:JSON.stringify(data)}),
 deleteProject:id=>call(`/api/projects/${id}`,{method:'DELETE'}),
 tasks:(filters={})=>{const q=new URLSearchParams();Object.entries(filters).forEach(([k,v])=>v&&q.set(k,v));return call(`/api/tasks?${q}`)},
 createTask:data=>call('/api/tasks',{method:'POST',body:JSON.stringify(data)}),
 updateTask:(id,data)=>call(`/api/tasks/${id}`,{method:'PUT',body:JSON.stringify(data)}),
 deleteTask:id=>call(`/api/tasks/${id}`,{method:'DELETE'}),
 status:(id,status)=>call(`/api/tasks/${id}/status`,{method:'PATCH',body:JSON.stringify({status})}),
 dashboard:()=>call('/api/dashboard')
}
