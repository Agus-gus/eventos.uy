<!-- Header Template-->
<%@ page import="com.eventosuy.model.EstadoSesion" %>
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
        <div class="d-flex">
			<a href="/eventos-uy/login" class="btn btn-link"> Iniciar Sesion </a>
            <a href="./signup.html" class="btn btn-link"> Registrarme </a>
        </div>
    </div>
</nav>
<!-- End Header Template-->
