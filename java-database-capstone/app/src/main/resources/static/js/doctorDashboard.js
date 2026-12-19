import { getAllAppointments } from "./services/appointmentRecordService.js";
const tableBody=document.getElementById("patientTableBody"), datePicker=document.getElementById("datePicker"), search=document.getElementById("searchBar"), notice=document.getElementById("notice");
async function load(){
 try{
 const data=await getAllAppointments(datePicker.value||"null",encodeURIComponent(search.value.trim()||"null"),localStorage.getItem("token"));
 tableBody.replaceChildren();notice.textContent=data.appointments.length+" appointments";
 for(const a of data.appointments){const tr=document.createElement("tr");
 for(const value of [a.patient.id,a.patient.name,a.patient.phone,a.patient.email,a.appointmentTime.replace("T"," ").slice(0,16)]){const td=document.createElement("td");td.textContent=value;tr.append(td);}
 tr.firstChild.className="patient-id";tr.firstChild.onclick=()=>location.href="/pages/patientRecord.html?"+new URLSearchParams({id:a.patient.id,doctorId:a.doctor.id});
 const td=document.createElement("td"), btn=document.createElement("button");btn.textContent="Prescription";btn.onclick=()=>location.href="/pages/addPrescription.html?"+new URLSearchParams({appointmentId:a.id,patientName:a.patient.name});td.append(btn);tr.append(td);tableBody.append(tr);}
 if(!data.appointments.length){const tr=document.createElement("tr");const td=document.createElement("td");td.colSpan=6;td.textContent="No appointments found";tr.append(td);tableBody.append(tr);}
 }catch(e){notice.textContent=e.message;}
}
document.getElementById("allButton").onclick=()=>{datePicker.value="";load();};
document.getElementById("todayButton").onclick=()=>{datePicker.value=new Date().toLocaleDateString("en-CA");load();};
datePicker.onchange=load;search.oninput=load;load();
