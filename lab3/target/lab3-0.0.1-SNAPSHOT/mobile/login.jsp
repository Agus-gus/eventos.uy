<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Iniciar Sesión - EventosUY Mobile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        body {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
        }
        
        .login-card {
            background: white;
            border-radius: 20px;
            box-shadow: 0 10px 40px rgba(0,0,0,0.2);
            padding: 40px;
            max-width: 450px;
            width: 100%;
        }
        
        .login-header {
            text-align: center;
            margin-bottom: 30px;
        }
        
        .login-header h1 {
            color: #4facfe;
            font-weight: 700;
            margin-bottom: 10px;
        }
        
        .login-header p {
            color: #6c757d;
            margin: 0;
        }
        
        .form-control {
            border-radius: 10px;
            padding: 12px;
            border: 2px solid #e9ecef;
        }
        
        .form-control:focus {
            border-color: #4facfe;
            box-shadow: 0 0 0 0.2rem rgba(79, 172, 254, 0.25);
        }
        
        .btn-login {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            border: none;
            border-radius: 10px;
            padding: 12px;
            font-weight: 600;
            width: 100%;
            color: white;
        }
        
        .btn-login:hover {
            background: linear-gradient(135deg, #00f2fe 0%, #4facfe 100%);
            color: white;
        }
        
        .btn-back {
            background: #6c757d;
            border: none;
            border-radius: 10px;
            padding: 12px;
            font-weight: 600;
            width: 100%;
            color: white;
        }
        
        .btn-back:hover {
            background: #5a6268;
            color: white;
        }
        
        .alert {
            border-radius: 10px;
            margin-bottom: 20px;
        }
        
        .form-label {
            font-weight: 600;
            color: #495057;
        }
    </style>
</head>
<body>
    <div class="login-card">
        <div class="login-header">
            <h1><i class="bi bi-calendar-event"></i> EventosUY</h1>
            <p>Iniciar Sesión - Dispositivo Móvil</p>
        </div>
        
        <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
            String mensajeError = "";
            if (error.equals("UsuarioNoExiste")) {
                mensajeError = "El usuario ingresado no existe.";
            } else if (error.equals("ContrasenaIncorrecta")) {
                mensajeError = "La contraseña es incorrecta.";
            } else if (error.equals("NoEsAsistente")) {
                mensajeError = "Solo los asistentes pueden iniciar sesión desde dispositivos móviles.";
            } else {
                mensajeError = "Error al iniciar sesión. Por favor, intente nuevamente.";
            }
        %>
        <div class="alert alert-danger" role="alert">
            <i class="bi bi-exclamation-triangle"></i> <%= mensajeError %>
        </div>
        <%
        }
        %>
        
        <form action="<%= request.getContextPath() %>/mobile/login" method="POST">
            <div class="mb-3">
                <label for="login" class="form-label">
                    <i class="bi bi-person"></i> Email o Nickname
                </label>
                <input type="text" class="form-control" id="login" name="login" 
                       placeholder="Ingrese su email o nickname" required autofocus>
            </div>
            
            <div class="mb-4">
                <label for="passwd" class="form-label">
                    <i class="bi bi-lock"></i> Contraseña
                </label>
                <input type="password" class="form-control" id="passwd" name="passwd" 
                       placeholder="Ingrese su contraseña" required>
            </div>
            
            <button type="submit" class="btn btn-login mb-3">
                <i class="bi bi-box-arrow-in-right"></i> Iniciar Sesión
            </button>
            
            <a href="<%= request.getContextPath() %>/mobile/home" class="btn btn-back">
                <i class="bi bi-arrow-left"></i> Volver al Inicio
            </a>
        </form>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
