import { openModal } from "./components/modals.js";
import "./services/index.js";
document.getElementById("adminBtn").onclick=()=>openModal("adminLogin");
document.getElementById("doctorBtn").onclick=()=>openModal("doctorLogin");
document.getElementById("patientBtn").onclick=()=>{localStorage.removeItem("token");selectRole("patient");};
