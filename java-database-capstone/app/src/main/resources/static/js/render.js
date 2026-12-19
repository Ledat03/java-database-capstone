function selectRole(role) { localStorage.setItem("userRole",role); if(role==="patient") location.href="/pages/patientDashboard.html"; }
function renderContent(){ if(!localStorage.getItem("userRole")&&location.pathname!=="/") location.href="/"; }
