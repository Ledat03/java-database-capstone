function renderHeader() {
  const header = document.getElementById("header"); if (!header) return;
  const role=localStorage.getItem("userRole"), token=localStorage.getItem("token");
  const root=location.pathname==="/"; let links="";
  if (!root && role==="admin" && token) links='<button id="logoutBtn">Logout</button>';
  else if (!root && role==="doctor" && token) links='<button id="doctorHome">Appointments</button><button id="logoutBtn">Logout</button>';
  else if (!root && role==="loggedPatient" && token) links='<a href="/pages/loggedPatientDashboard.html">Doctors</a><a href="/pages/patientAppointments.html">My Appointments</a><button id="logoutBtn">Logout</button>';
  else if (!root) links='<button id="patientLogin">Login</button><button id="patientSignup">Sign Up</button>';
  else links='<a href="/">Home</a>';
  header.innerHTML='<header class="header"><a class="logo-link" href="/"><img class="logo-img" src="/assets/images/logo/logo.png" alt="Clinic logo"><span class="logo-title">Smart Clinic</span></a><nav>'+links+'</nav></header>';
  document.getElementById("logoutBtn")?.addEventListener("click",()=>{localStorage.removeItem("token");localStorage.removeItem("userRole");location.href="/";});
  document.getElementById("doctorHome")?.addEventListener("click",()=>{location.href="/doctorDashboard/"+token;});
}
renderHeader();
