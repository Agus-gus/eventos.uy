<!-- Header Template-->
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.eventosuy.controllers.EstadoSesion" %>
<%@page import="publicar.DtUsuario"%>
<nav class="navbar navbar-light" id="header">
    <div class="container-fluid">
        <a class="navbar-brand btn-link" href="/eventos-uy-0.0.1-SNAPSHOT/home"> Eventos.uy </a>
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
			DtUsuario usr = (DtUsuario) session.getAttribute("usuario");
			if (usr != null) {
		%>
        <div class="d-flex">
        <a 
                href="perfil?nickname=<%=usr.getNickname()%>"
                class="btn btn-link"> <%=usr.getNombre()%> 
        </a> 
        <!-- TODO: logout -->
        <a
                href="/eventos-uy-0.0.1-SNAPSHOT/home" class="btn btn-link" id="cerrar_sesion">
                Cerrar Sesión 
        </a>
        </div>
        <% } else { %>
        <div class="d-flex">
			<a href="/eventos-uy-0.0.1-SNAPSHOT/login" class="btn btn-link"> Iniciar Sesión </a>
            <a href="/eventos-uy-0.0.1-SNAPSHOT/sign-up" class="btn btn-link"> Registrarme </a>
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
