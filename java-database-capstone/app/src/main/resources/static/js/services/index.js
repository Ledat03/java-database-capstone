import { API_BASE_URL } from "../config/config.js";
async function login(role,credentials){
  const response=await fetch(API_BASE_URL+(role==="admin"?"/admin":"/doctor/login"),{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify(credentials)});
  const data=await response.json();
  if(!response.ok){alert(data.message||"Invalid credentials");return;}
  localStorage.setItem("token",data.token);localStorage.setItem("userRole",role);
  location.href="/"+role+"Dashboard/"+data.token;
}
window.adminLoginHandler=()=>login("admin",{username:document.getElementById("username").value,password:document.getElementById("password").value});
window.doctorLoginHandler=()=>login("doctor",{email:document.getElementById("email").value,password:document.getElementById("password").value});
