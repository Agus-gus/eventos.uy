<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="publicar.DtEdicion"%>
<%@page import="publicar.DtAsistente"%>
<%@page import="publicar.DtTipoRegistro"%>
<%@page import="publicar.DtPatrocinio"%>
<%@page import="com.eventosuy.mobile.EstadoSesion"%>
<%@ page import="java.util.List"%>
<%@ page import="java.text.SimpleDateFormat"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Detalle Edición - EventosUY Mobile</title>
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
        
        .detail-card {
            background: white;
            border-radius: 15px;
            padding: 25px;
            margin: 20px 0;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }
        
        .detail-header {
            color: #4facfe;
            font-weight: 700;
            font-size: 1.8em;
            margin-bottom: 20px;
            padding-bottom: 15px;
            border-bottom: 3px solid #4facfe;
        }
        
        .section-title {
            color: #00a8cc;
            font-weight: 600;
            font-size: 1.2em;
            margin-top: 25px;
            margin-bottom: 15px;
            display: flex;
            align-items: center;
            gap: 10px;
        }
        
        .info-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 15px;
            margin-bottom: 20px;
        }
        
        .info-item {
            display: flex;
            align-items: flex-start;
            gap: 10px;
            padding: 12px;
            background: #f8f9fa;
            border-radius: 10px;
        }
        
        .info-item i {
            color: #4facfe;
            font-size: 1.2em;
            margin-top: 2px;
        }
        
        .info-content {
            flex: 1;
        }
        
        .info-label {
            font-weight: 600;
            color: #495057;
            font-size: 0.9em;
        }
        
        .info-value {
            color: #6c757d;
            margin-top: 2px;
        }
        
        .media-section {
            margin-top: 20px;
        }
        
        .media-section img {
            width: 100%;
            border-radius: 10px;
            margin-bottom: 15px;
        }
        
        .media-section video {
            width: 100%;
            border-radius: 10px;
        }
        
        .tipo-registro-card,
        .patrocinio-card {
            background: #f8f9fa;
            border-left: 4px solid #4facfe;
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 10px;
        }
        
        .btn-primary {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            border: none;
        }
        
        .btn-secondary {
            background: #6c757d;
            border: none;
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
        DtEdicion edicion = (DtEdicion) request.getAttribute("edicion");
        String nombreEvento = (String) request.getAttribute("evento");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        if (edicion != null) {
        %>
        <div class="detail-card">
            <div class="detail-header">
                <i class="bi bi-calendar-check"></i> <%= edicion.getNombre() %>
            </div>
            
            <!-- Información General -->
            <div class="info-grid">
                <div class="info-item">
                    <i class="bi bi-calendar3"></i>
                    <div class="info-content">
                        <div class="info-label">Fecha de Inicio</div>
                        <div class="info-value"><%= edicion.getFechaInicio() %></div>
                    </div>
                </div>
                <div class="info-item">
                    <i class="bi bi-calendar-x"></i>
                    <div class="info-content">
                        <div class="info-label">Fecha de Fin</div>
                        <div class="info-value"><%= edicion.getFechaFin() %></div>
                    </div>
                </div>
                <div class="info-item">
                    <i class="bi bi-geo-alt"></i>
                    <div class="info-content">
                        <div class="info-label">Lugar</div>
                        <div class="info-value"><%= edicion.getCiudad() %>, <%= edicion.getPais() %></div>
                    </div>
                </div>
                <div class="info-item">
                    <i class="bi bi-info-circle"></i>
                    <div class="info-content">
                        <div class="info-label">Estado</div>
                        <div class="info-value"><%= edicion.getEstado() %></div>
                    </div>
                </div>
                <div class="info-item">
                    <i class="bi bi-person-badge"></i>
                    <div class="info-content">
                        <div class="info-label">Organizador</div>
                        <div class="info-value"><%= edicion.getOrganizador() %></div>
                    </div>
                </div>
            </div>

            <!-- Tipos de Registro -->
            <%
            List<DtTipoRegistro> tiposRegistro = (List<DtTipoRegistro>) request.getAttribute("tiposRegistro");
            if (tiposRegistro != null && !tiposRegistro.isEmpty()) {
            %>
            <div class="section-title">
                <i class="bi bi-ticket-perforated"></i> Tipos de Registro
            </div>
            <%
                for (DtTipoRegistro tipo : tiposRegistro) {
            %>
            <div class="tipo-registro-card">
                <strong><%= tipo.getNombre() %></strong>
                <% if (tipo.getDescripcion() != null && !tipo.getDescripcion().isEmpty()) { %>
                <div class="mt-1"><small><%= tipo.getDescripcion() %></small></div>
                <% } %>
                <div class="mt-2">
                    <small class="text-muted">
                        <i class="bi bi-cash"></i> Costo: $<%= tipo.getCosto() %> | 
                        <i class="bi bi-people"></i> Cupo: <%= tipo.getCupo() %>
                    </small>
                </div>
            </div>
            <%
                }
            }
            %>

            <!-- Patrocinios -->
            <%
            List<DtPatrocinio> patrocinios = (List<DtPatrocinio>) request.getAttribute("patrocinios");
            if (patrocinios != null && !patrocinios.isEmpty()) {
            %>
            <div class="section-title">
                <i class="bi bi-award"></i> Patrocinios
            </div>
            <%
                for (DtPatrocinio patrocinio : patrocinios) {
            %>
            <div class="patrocinio-card">
                <strong><%= patrocinio.getCodigo() %></strong>
                <div class="mt-1">
                    <small class="text-muted">
                        <i class="bi bi-building"></i> Institución: <%= patrocinio.getInstitucion() %> | 
                        <i class="bi bi-cash-stack"></i> Monto: $<%= patrocinio.getMonto() %> | 
                        <i class="bi bi-star"></i> <%= patrocinio.getNivelPatrocinio() %>
                    </small>
                </div>
            </div>
            <%
                }
            }
            %>

            <!-- Imagen y Video -->
            <%
            if (edicion.getImage() != null && !edicion.getImage().equals("-")) {
            %>
            <div class="media-section">
                <div class="section-title">
                    <i class="bi bi-image"></i> Imagen
                </div>
                <img src="<%= request.getContextPath() %>/resources/img/<%= edicion.getImage() %>" 
                     alt="<%= edicion.getNombre() %>"
                     onerror="this.style.display='none'">
            </div>
            <%
            }
            %>
        </div>

        <a href="<%= request.getContextPath() %>/mobile/listar-ediciones?evento=<%= nombreEvento %>" 
           class="btn btn-secondary w-100 mb-2">
            <i class="bi bi-arrow-left"></i> Volver a Ediciones
        </a>
        
        <a href="<%= request.getContextPath() %>/mobile/home" class="btn btn-secondary w-100">
            <i class="bi bi-house"></i> Volver al Inicio
        </a>
        
        <%
        } else {
        %>
        <div class="alert alert-danger">
            <i class="bi bi-exclamation-triangle"></i> No se pudo cargar la edición.
        </div>
        <%
        }
        %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
