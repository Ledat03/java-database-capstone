import { API_BASE_URL } from "../config/config.js";
const DOCTOR_API=API_BASE_URL+"/doctor";
async function request(path="",options={}) {
 const response=await fetch(DOCTOR_API+path,options); const data=await response.json();
 if(!response.ok) throw new Error(data.message||JSON.stringify(data)); return data;
}
export async function getDoctors(){ return (await request()).doctors; }
export async function deleteDoctor(id,token){try{return {success:true,message:(await request("/"+id+"/"+token,{method:"DELETE"})).message};}catch(e){return {success:false,message:e.message};}}
export async function saveDoctor(doctor,token){try{return {success:true,message:(await request("/"+token,{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify(doctor)})).message};}catch(e){return {success:false,message:e.message};}}
export async function filterDoctors(name,time,specialty){return request("/filter/"+[name,time,specialty].map(x=>encodeURIComponent(x||"null")).join("/"));}

export async function getDoctorAvailability(doctorId,date,token,user="patient"){
 return (await request("/availability/"+user+"/"+doctorId+"/"+date+"/"+token)).availability;
}
