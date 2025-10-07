<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.eventosuy.model.EstadoSesion" %>
<!doctype html>
<html lang="es">
    <head>
        <title>Eventos.uy - Login</title>
        <jsp:include page="/WEB-INF/template/head.jsp"></jsp:include>
        <style>
            body {
                margin: 0;
                min-height: 100vh;
                position: relative;
            }

            .login-wrapper {
                position: absolute;
                top: 0;
                left: 0;
                right: 0;
                bottom: 0;
                display: flex;
                justify-content: center;
                align-items: center;
                padding: 20px;
                pointer-events: none;
            }

            .login-container {
                background: #fff;
                padding: 2.5rem;
                border-radius: 12px;
                box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
                width: 100%;
                max-width: 400px;
                transform: translateY(-20px);
                pointer-events: auto;
            }

            .login-container h3 {
                text-align: center;
                margin-bottom: 25px;
                color: #333;
            }

            .form-label {
                font-weight: 600;
                margin-bottom: 8px;
                display: block;
                color: #444;
            }

            .form-control {
                width: 100%;
                border: 1px solid #ddd;
                border-radius: 6px;
                font-size: 16px;
                transition: border-color 0.3s;
            }

            .form-control:focus {
                border-color: #007bff;
                outline: none;
                box-shadow: 0 0 0 3px rgba(0, 123, 255, 0.1);
            }

            .input-error {
                border-color: #dc3545;
            }

            .btn-primary {
                background-color: #007bff;
                color: white;
                border: none;
                padding: 12px 20px;
                border-radius: 6px;
                font-weight: 600;
                cursor: pointer;
                transition: background-color 0.3s;
                width: 100%;
            }

            .btn-primary:hover {
                background-color: #0069d9;
            }

            .register-link {
                display: flex;
                flex-direction: column;
                align-items: center;
                gap: 15px;
                margin-top: 20px;
            }

            .register-link a {
                text-decoration: none;
                color: #007bff;
                font-weight: 500;
            }

            .register-link a:hover {
                text-decoration: underline;
            }

            .error-message {
                color: #dc3545;
                font-size: 14px;
                margin-top: 5px;
                display: none;
            }

            @media (max-width: 480px) {
                .login-container {
                    padding: 1.5rem;
                }
            }

			.alert {
				margin-bottom: 20px;
				padding: 12px;
				border-radius: 6px;
				font-size: 15px;
				text-align: center;
			}

			.alert-error {
				background-color: #f8d7da;
				color: #842029;
				border: 1px solid #f5c2c7;
			}

            .align-items-end {
                align-items: center !important;
                text-align: center;
            }
        </style>
    </head>

    <body>
    	<jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>

        <div class="login-wrapper">
            <div class="login-container">
                <h3>Iniciar Sesión</h3>
                
                <%
                	String error = (String) request.getAttribute("error");
                	if (error != null) {
                %>
                <div class="alert alert-error">
                	<%
                		if (error.equals("UsuarioNoExiste")) {
                	%>
                		El usuario ingresado no existe. Intentelo de nuevo.
                	<%
                		} else if(error.equals("ContrasenaIncorrecta")) {
                	%>
                		Contrasena Incorrecta. Intentelo de nuevo.
                	<% } %>
                </div>
                <% } %>
                
                <form action="login" method="POST">
                    <div class="mb-3">
                        <label for="login" class="form-label">
                            Correo Electrónico o Nickname
                        </label>
                        <input
                            type="text"
                            class="form-control"
                            id="login"
                            name="login"
                            placeholder="name@example.com / Nickname"
                            required
                        />
                        <div class="error-message" id="login-error">
                            Por favor ingrese un email o nickname válido
                        </div>
                    </div>
                    <div class="mb-3">
                        <label for="password" class="form-label"
                            >Contraseña</label
                        >
                        <% 
							EstadoSesion estado = (EstadoSesion) request.getAttribute("estado_sesion");
							if (estado != null && !estado.equals(EstadoSesion.LOGIN_INCORRECTO)) {
                        %>
							<input
								type="password"
								class="form-control"
								id="passwd"
								name="passwd"
								placeholder="**********"
								required
							/>
                        <% } else { %>
							<input
								type="password"
								class="form-control"
								id="passwd"
								name="passwd"
								placeholder="Queso"
								required
							/>
                        <% } %>
						<div class="error-message" id="password-error">
							La contraseña es requerida
						</div>
                    </div>
                    <div class="register-link">
                        <button type="submit" class="btn btn-primary">
                            Iniciar Sesión
                        </button>
                    </div>
                    <div class="register-link">
                        <div class="d-flex flex-column align-items-end">
                            <a href="./signup.html">Regístrate aquí</a>
                        </div>
                    </div>
                </form>
            </div>
        </div>
        <script src="./js/bootstrap.bundle.min.js"></script>
    </body>
</html>
