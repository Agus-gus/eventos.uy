<!-- Header Template-->
<%@ page import="com.eventosuy.model.EstadoSesion" %>
<%@page import="com.eventosuy.model.datatypes.DTUsuario"%>
<nav class="navbar navbar-light" id="header">
    <div class="container-fluid">
        <a class="navbar-brand btn-link" href="/eventos-uy/home"> Eventos.uy </a>
        <form class="d-flex w-50" role="search">
            <input
                class="form-control me-2"
                type="search"
                placeholder="Usuario, Evento, Edicion"
                aria-label="Search"
            />
            <button class="btn btn-outline-primary" type="submit">
                Buscar
            </button>
        </form>
		<%
			DTUsuario usr = (DTUsuario) session.getAttribute("usuario");
			if (usr != null) {
		%>
        <div class="d-flex">
        <a 
                href="perfil?nickname=<%=usr.getNickname()%>"
                class="btn btn-link"> <%=usr.getNombre()%> 
        </a> 
        <!-- TODO: logout -->
        <a
                href="/eventos-uy/home" class="btn btn-link" id="cerrar_sesion">
                Cerrar Sesion 
        </a>
        </div>
        <% } else { %>
        <div class="d-flex">
			<a href="/eventos-uy/login" class="btn btn-link"> Iniciar Sesion </a>
            <a href="/eventos-uy/sign-up" class="btn btn-link"> Registrarme </a>
        </div>
        <% } %>
    </div>
</nav>

<script>
	document.getElementById("cerrar_sesion").addEventListener("click", function (e) {
		e.preventDefault();	
		
	    fetch("<%=request.getContextPath()%>/login", { method: "DELETE" })
	      .then(() => {
	        window.location.href = "<%=request.getContextPath()%>/home";
	      })
	      .catch(err => console.error("Logout failed:", err));	});
</script>
<!-- End Header Template-->
