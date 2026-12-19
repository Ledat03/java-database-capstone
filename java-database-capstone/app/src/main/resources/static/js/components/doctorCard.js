import { deleteDoctor } from "../services/doctorServices.js";
import { getPatientData } from "../services/patientServices.js";
export function createDoctorCard(doctor){
 const role=localStorage.getItem("userRole");const card=document.createElement("article");card.className="doctor-card";
 const info=document.createElement("div");info.className="doctor-info";
 const heading=document.createElement("h3");heading.textContent=doctor.name;info.append(heading);
 for(const line of [doctor.specialty,doctor.email,"Available times: "+(doctor.availableTimes||[]).join(", ")]){const p=document.createElement("p");p.textContent=line;info.append(p);}
 const actions=document.createElement("div");actions.className="card-actions";const button=document.createElement("button");
 if(role==="admin"){button.textContent="Delete";button.onclick=async()=>{if(!confirm("Delete "+doctor.name+"?"))return;const result=await deleteDoctor(doctor.id,localStorage.getItem("token"));if(result.success)card.remove();else alert(result.message);};}
 else if(role==="loggedPatient"){button.textContent="Book Now";button.onclick=async e=>{const patient=await getPatientData(localStorage.getItem("token"));if(!patient){location.href="/pages/patientDashboard.html";return;}const {showBookingOverlay}=await import("../loggedPatient.js");showBookingOverlay(e,doctor,patient);};}
 else{button.textContent="Book Now";button.onclick=()=>document.getElementById("patientLogin")?.click();}
 actions.append(button);card.append(info,actions);return card;
}
