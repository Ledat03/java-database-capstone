function renderFooter(){
 const footer=document.getElementById("footer"); if(!footer)return;
 footer.innerHTML='<footer class="footer"><div class="footer-container"><div class="footer-logo"><img src="/assets/images/logo/logo.png" alt="Clinic logo"><p>© Smart Clinic Management System</p></div><div class="footer-links"><div class="footer-column"><h4>Company</h4><a href="/">About</a></div><div class="footer-column"><h4>Support</h4><a href="/">Help Center</a></div><div class="footer-column"><h4>Legals</h4><a href="/">Privacy Policy</a></div></div></div></footer>';
}
renderFooter();
