<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="publicar.DtEvento"%>
<%@page import="publicar.DtEdicion"%>
<%@page import="publicar.DtAsistente"%>
<%@page import="com.eventosuy.mobile.EstadoSesion"%>
<%@ page import="java.util.List"%>
<%@ page import="java.text.SimpleDateFormat"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ediciones - EventosUY Mobile</title>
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
        
        .event-header {
            background: white;
            border-radius: 15px;
            padding: 25px;
            margin: 20px 0 30px 0;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }
        
        .event-header h1 {
            color: #4facfe;
            margin-bottom: 10px;
        }
        
        .event-header p {
            color: #6c757d;
            margin: 0;
        }
        
        .edition-card {
            background: white;
            border-radius: 15px;
            padding: 20px;
            margin-bottom: 20px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            transition: transform 0.3s;
        }
        
        .edition-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 6px 20px rgba(0,0,0,0.15);
        }
        
        .edition-title {
            color: #4facfe;
            font-weight: 600;
            font-size: 1.2em;
            margin-bottom: 15px;
        }
        
        .edition-info {
            display: flex;
            flex-direction: column;
            gap: 10px;
            margin-bottom: 15px;
        }
        
        .info-item {
            display: flex;
            align-items: center;
            gap: 8px;
            color: #495057;
        }
        
        .info-item i {
            color: #00a8cc;
            width: 20px;
        }
        
        .btn-primary {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            border: none;
        }
        
        .btn-primary:hover {
            background: linear-gradient(135deg, #00f2fe 0%, #4facfe 100%);
        }
        
        .btn-secondary {
            background: #6c757d;
            border: none;
        }
        
        .btn-secondary:hover {
            background: #5a6268;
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
                        <a class="nav-link" href="<%= request.getContextPath() %>/mobile/home">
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
    <div class="container">
        <%
        DtEvento evento = (DtEvento) request.getAttribute("evento");
        if (evento != null) {
        %>
        <div class="event-header">
            <h1><i class="bi bi-calendar-event"></i> <%= evento.getNombre() %></h1>
            <p><%= evento.getDescripcion() %></p>
        </div>
        <%
        }
        %>

        <%
        List<DtEdicion> ediciones = (List<DtEdicion>) request.getAttribute("ediciones");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        if (ediciones != null && !ediciones.isEmpty()) {
            for (DtEdicion edicion : ediciones) {
        %>
        <div class="edition-card">
            <div class="row g-3">
                <!-- Columna izquierda: Información -->
                <div class="col-8">
                    <div class="edition-title">
                        <i class="bi bi-calendar-check"></i> <%= edicion.getNombre() %>
                    </div>
                    <div class="edition-info">
                        <div class="info-item">
                            <i class="bi bi-calendar3"></i>
                            <span>Fecha de inicio: <%= edicion.getFechaInicio() %></span>
                        </div>
                        <div class="info-item">
                            <i class="bi bi-calendar-x"></i>
                            <span>Fecha de fin: <%= edicion.getFechaFin() %></span>
                        </div>
                        <div class="info-item">
                            <i class="bi bi-geo-alt"></i>
                            <span>Lugar: <%= edicion.getCiudad() %>, <%= edicion.getPais() %></span>
                        </div>
                    </div>
                </div>
                
                <!-- Columna derecha: Imagen -->
                <div class="col-4 d-flex align-items-center justify-content-center">
                    <%
                    if (edicion.getImage() != null && !edicion.getImage().equals("-")) {
                    %>
                    <img src="<%= request.getContextPath() %>/resources/img/<%= edicion.getImage() %>" 
                         alt="<%= edicion.getNombre() %>"
                         style="max-width: 100%; max-height: 120px; width: auto; height: auto; object-fit: contain; border-radius: 8px;"
                         onerror="this.style.display='none'">
                    <%
                    }
                    %>
                </div>
            </div>
            
            <form action="<%= request.getContextPath() %>/mobile/consultar-edicion" method="GET" class="mt-3">
                <input type="hidden" name="evento" value="<%= evento.getNombre() %>">
                <input type="hidden" name="edicion" value="<%= edicion.getNombre() %>">
                <button type="submit" class="btn btn-primary w-100">
                    <i class="bi bi-eye"></i> Ver Detalles
                </button>
            </form>
        </div>
        <%
            }
        } else {
        %>
        <div class="alert alert-info text-center">
            <i class="bi bi-info-circle"></i> No hay ediciones aprobadas disponibles para este evento.
        </div>
        <%
        }
        %>

        <a href="<%= request.getContextPath() %>/mobile/home" class="btn btn-secondary w-100 mt-3">
            <i class="bi bi-arrow-left"></i> Volver al Inicio
        </a>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
