<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="publicar.DtEvento"%>
<%@page import="publicar.DtAsistente"%>
<%@page import="com.eventosuy.mobile.EstadoSesion"%>
<%@ page import="java.util.List"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EventosUY - Mobile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        body {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            min-height: 100vh;
            padding-bottom: 20px;
        }
        
        .navbar {
            background: rgba(255, 255, 255, 0.95) !important;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        
        .navbar-brand {
            font-weight: 700;
            color: #4facfe !important;
        }
        
        .event-card {
            background: white;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            margin-bottom: 20px;
            transition: transform 0.3s;
        }
        
        .event-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 6px 20px rgba(0,0,0,0.15);
        }
        
        .event-img {
            width: 100%;
            height: 200px;
            object-fit: cover;
            display: block;
            background-color: #f8f9fa;
        }
        
        .btn-primary {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            border: none;
        }
        
        .btn-primary:hover {
            background: linear-gradient(135deg, #00f2fe 0%, #4facfe 100%);
        }
        
        .container-content {
            padding-top: 20px;
        }
        
        .welcome-header {
            background: white;
            border-radius: 15px;
            padding: 20px;
            margin-bottom: 30px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }
        
        .welcome-header h1 {
            color: #4facfe;
            margin: 0;
        }
        
        .user-info {
            color: #00a8cc;
            font-size: 0.9em;
        }
    </style>
</head>
<body>
    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-light">
        <div class="container-fluid">
            <a class="navbar-brand" href="<%= request.getContextPath() %>/mobile/home">
                <i class="bi bi-calendar-event"></i> EventosUY
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link active" href="<%= request.getContextPath() %>/mobile/home">
                            <i class="bi bi-house"></i> Inicio
                        </a>
                    </li>
                    <%
                    EstadoSesion estado = (EstadoSesion) session.getAttribute("estado_sesion");
                    if (estado == EstadoSesion.LOGIN_CORRECTO) {
                        DtAsistente usuario = (DtAsistente) session.getAttribute("usuario_logueado");
                    %>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %>/mobile/mis-registros">
                            <i class="bi bi-ticket-perforated"></i> Mis Registros
                        </a>
                    </li>
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                            <i class="bi bi-person-circle"></i> <%= usuario.getNickname() %>
                        </a>
                        <ul class="dropdown-menu dropdown-menu-end">
                            <li><a class="dropdown-item" href="<%= request.getContextPath() %>/mobile/logout">
                                <i class="bi bi-box-arrow-right"></i> Cerrar Sesión
                            </a></li>
                        </ul>
                    </li>
                    <%
                    } else {
                    %>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %>/mobile/login">
                            <i class="bi bi-box-arrow-in-right"></i> Iniciar Sesión
                        </a>
                    </li>
                    <%
                    }
                    %>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Contenido -->
    <div class="container container-content">
        <%
        EstadoSesion estadoHeader = (EstadoSesion) session.getAttribute("estado_sesion");
        if (estadoHeader == EstadoSesion.LOGIN_CORRECTO) {
            DtAsistente usuarioHeader = (DtAsistente) session.getAttribute("usuario_logueado");
        %>
        <div class="welcome-header">
            <h1><i class="bi bi-person-check"></i> Bienvenid@, <%= usuarioHeader.getNombre() %>!</h1>
            <p class="user-info mb-0">
                <i class="bi bi-envelope"></i> <%= usuarioHeader.getEmail() %>
            </p>
        </div>
        <%
        } else {
        %>
        <div class="welcome-header">
            <h1><i class="bi bi-calendar-event"></i> Eventos Disponibles</h1>
            <p class="mb-0">Explora los eventos y ediciones disponibles</p>
        </div>
        <%
        }
        %>
        
        <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
        %>
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            <i class="bi bi-exclamation-triangle"></i> <%= error %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <%
        }
        %>

        <div class="row">
            <%
            List<DtEvento> eventos = (List<DtEvento>) request.getAttribute("eventos");
            if (eventos != null && !eventos.isEmpty()) {
                for (DtEvento evento : eventos) {
                if (!evento.isFinalizado()){
            %>
            <div class="col-12 col-md-6 col-lg-4">
                <div class="event-card">
                    <img src="<%= request.getContextPath() %>/resources/img/<%= evento.getImage() != null ? evento.getImage() : "placeholder.jpg" %>" 
                         class="event-img" 
                         alt="<%= evento.getNombre() %>"
                         onerror="this.src='<%= request.getContextPath() %>/resources/img/placeholder.jpg';">
                    <div class="card-body p-3">
                        <h5 class="card-title"><%= evento.getNombre() %></h5>
                        <p class="card-text text-muted">
                            <%= evento.getDescripcion().length() > 100 
                                ? evento.getDescripcion().substring(0, 100) + "..." 
                                : evento.getDescripcion() %>
                        </p>
                        <form action="<%= request.getContextPath() %>/mobile/listar-ediciones" method="GET">
                            <input type="hidden" name="evento" value="<%= evento.getNombre() %>">
                            <button type="submit" class="btn btn-primary w-100">
                                <i class="bi bi-calendar-check"></i> Ver Ediciones
                            </button>
                        </form>
                    </div>
                </div>
            </div>
            <%
                }}
            } else {
            %>
            <div class="col-12">
                <div class="alert alert-info text-center">
                    <i class="bi bi-info-circle"></i> No hay eventos disponibles en este momento.
                </div>
            </div>
            <%
            }
            %>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
