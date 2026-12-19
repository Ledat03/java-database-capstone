import {getDoctors,filterDoctors,saveDoctor} from "./services/doctorServices.js";
import {createDoctorCard} from "./components/doctorCard.js";
import {openModal} from "./components/modals.js";
const content=document.getElementById("content"), notice=document.getElementById("notice");
function render(doctors){content.replaceChildren(...doctors.map(createDoctorCard)); if(!doctors.length)content.textContent="No doctors found.";}
async function refresh(){const data=await getDoctors();render(data);}
async function filter(){const {doctors}=await filterDoctors(document.getElementById("searchBar").value,document.getElementById("filterTime").value,document.getElementById("filterSpecialty").value);render(doctors);}
document.getElementById("addDoctorBtn").onclick=()=>openModal("addDoctor");
for(const id of ["searchBar","filterTime","filterSpecialty"])document.getElementById(id).addEventListener(id==="searchBar"?"input":"change",filter);
window.adminAddDoctor=async()=>{
 const value=id=>document.getElementById(id).value.trim();
 const doctor={name:value("doctorName"),specialty:value("specialization"),email:value("doctorEmail"),password:value("doctorPassword"),phone:value("doctorPhone"),availableTimes:[...document.querySelectorAll("input[name=availability]:checked")].map(x=>x.value)};
 const result=await saveDoctor(doctor,localStorage.getItem("token"));
 if(result.success){document.getElementById("modal").style.display="none";notice.textContent="Doctor added successfully: "+doctor.name;await refresh();}
 else alert(result.message);
};
refresh().catch(e=>notice.textContent=e.message);
