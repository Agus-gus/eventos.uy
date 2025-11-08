<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="publicar.DtRegistro"%>
<%@page import="publicar.DtAsistente"%>
<%@page import="com.eventosuy.mobile.EstadoSesion"%>
<%@ page import="java.util.List"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mis Registros - EventosUY</title>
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
        
        .container {
            margin-top: 20px;
        }
        
        .page-title {
            background: white;
            border-radius: 15px;
            padding: 20px;
            margin-bottom: 20px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            text-align: center;
        }
        
        .page-title h1 {
            color: #4facfe;
            margin: 0;
            font-size: 1.8rem;
        }
        
        .registro-card {
            background: white;
            border-radius: 15px;
            padding: 20px;
            margin-bottom: 15px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            transition: transform 0.2s;
        }
        
        .registro-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 6px 20px rgba(0,0,0,0.15);
        }
        
        .registro-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 15px;
            padding-bottom: 15px;
            border-bottom: 2px solid #f0f0f0;
        }
        
        .registro-title {
            font-size: 1.2rem;
            font-weight: 600;
            color: #333;
        }
        
        .registro-costo {
            font-size: 1.3rem;
            font-weight: 700;
            color: #28a745;
        }
        
        .registro-info {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 15px;
            margin-bottom: 15px;
        }
        
        .info-item {
            display: flex;
            align-items: center;
            gap: 10px;
        }
        
        .info-item i {
            color: #4facfe;
            font-size: 1.2rem;
        }
        
        .info-label {
            font-size: 0.85rem;
            color: #666;
            margin-bottom: 2px;
        }
        
        .info-value {
            font-weight: 600;
            color: #333;
        }
        
        .patrocinio-badge {
            background: linear-gradient(135deg, #ffd700 0%, #ffed4e 100%);
            color: #333;
            padding: 8px 15px;
            border-radius: 20px;
            font-weight: 600;
            display: inline-block;
            margin-top: 10px;
        }
        
        .asistencia-badge {
            background: linear-gradient(135deg, #28a745 0%, #20c997 100%);
            color: white;
            padding: 8px 15px;
            border-radius: 20px;
            font-weight: 600;
            display: inline-block;
            margin-top: 10px;
            margin-left: 10px;
        }
        
        .no-registros {
            background: white;
            border-radius: 15px;
            padding: 40px;
            text-align: center;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }
        
        .no-registros i {
            font-size: 4rem;
            color: #ccc;
            margin-bottom: 20px;
        }
        
        .btn-ver-detalle {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            border: none;
            color: white;
            padding: 10px 20px;
            border-radius: 10px;
            font-weight: 600;
            transition: all 0.3s;
        }
        
        .btn-ver-detalle:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 10px rgba(79, 172, 254, 0.4);
            color: white;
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
                        <a class="nav-link active" href="<%= request.getContextPath() %>/mobile/mis-registros">
                            <i class="bi bi-ticket-perforated"></i> Mis Registros
                        </a>
                    </li>
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="userDropdown" role="button" 
                           data-bs-toggle="dropdown" aria-expanded="false">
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

    <div class="container">
        <div class="page-title">
            <h1><i class="bi bi-ticket-perforated"></i> Mis Registros</h1>
        </div>

        <%
        List<DtRegistro> registros = (List<DtRegistro>) request.getAttribute("registros");
        if (registros != null && !registros.isEmpty()) {
            for (DtRegistro registro : registros) {
        %>
        <div class="registro-card">
            <div class="registro-header">
                <div class="registro-title">
                    <i class="bi bi-calendar-event"></i> <%= registro.getEdicion() %>
                </div>
                <div class="registro-costo">
                    $<%= registro.getCosto() %>
                </div>
            </div>
            
            <div class="registro-info">
                <div class="info-item">
                    <i class="bi bi-tag"></i>
                    <div>
                        <div class="info-label">Tipo de Registro</div>
                        <div class="info-value"><%= registro.getTipoRegistro() %></div>
                    </div>
                </div>
                <div class="info-item">
                    <i class="bi bi-calendar-check"></i>
                    <div>
                        <div class="info-label">Fecha de Registro</div>
                        <div class="info-value"><%= registro.getFechaAlta() %></div>
                    </div>
                </div>
                <div class="info-item">
                    <i class="bi bi-hash"></i>
                    <div>
                        <div class="info-label">Código</div>
                        <div class="info-value">
                            <%= registro.getCodigo() != null ? registro.getCodigo() : "N/A" %>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="d-flex flex-wrap align-items-center gap-2">
                <% if (registro.getNombreInstitucion() != null && !registro.getNombreInstitucion().equals("-")) { %>
                <div class="patrocinio-badge">
                    <i class="bi bi-star-fill"></i> Patrocinado por <%= registro.getNombreInstitucion() %>
                </div>
                <% } %>
                
                <% if (registro.isAsistencia()) { %>
                <div class="asistencia-badge">
                    <i class="bi bi-check-circle-fill"></i> Asistió a esta edición
                </div>
                <% } %>
            </div>
            
            <div class="mt-3">
                <form action="<%= request.getContextPath() %>/mobile/consultar-edicion" method="GET" style="display: inline;">
                    <input type="hidden" name="edicion" value="<%= registro.getEdicion() %>">
                    <button type="submit" class="btn btn-ver-detalle">
                        <i class="bi bi-eye"></i> Ver Detalle de la Edición
                    </button>
                </form>
            </div>
        </div>
        <%
            }
        } else {
        %>
        <div class="no-registros">
            <i class="bi bi-inbox"></i>
            <h3>No tienes registros aún</h3>
            <p class="text-muted">Comienza a explorar eventos y regístrate en las ediciones que te interesen.</p>
            <a href="<%= request.getContextPath() %>/mobile/home" class="btn btn-primary mt-3">
                <i class="bi bi-search"></i> Explorar Eventos
            </a>
        </div>
        <%
        }
        %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
