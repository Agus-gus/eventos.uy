<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!doctype html>
<%@ page import="java.util.List"%>
<html lang="es">
<head>
<jsp:include page="/WEB-INF/template/head.jsp" />
<title>Eventos.uy - Sign-up</title>
<style>
body {
	margin: 0;
	min-height: 100vh;
	position: relative;
}

.sign-up-wrapper {
	flex: 1;
	display: flex;
	justify-content: center;
	align-items: center;
	padding: 20px;
}

.sign-up-container {
	background: #fff;
	padding: 2.5rem;
	border-radius: 12px;
	box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
	width: 100%;
	max-width: 400px;
	transform: translateY(-20px);
	pointer-events: auto;
	padding: 15px;
}

.sign-up-container h3 {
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

.login-link {
	display: flex;
	flex-direction: column;
	align-items: center;
	gap: 15px;
	margin-top: 20px;
}

.login-link a {
	text-decoration: none;
	color: #007bff;
	font-weight: 500;
}

.login-link a:hover {
	text-decoration: underline;
}

.error-message {
	color: #dc3545;
	font-size: 14px;
	margin-top: 5px;
	display: none;
}

@media ( max-width : 480px) {
	.sign-up-container {
		padding: 1.5rem;
	}
}

.align-items-end {
	align-items: center !important;
	text-align: center;
}
</style>
</head>

<body>
	<jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>

	<div class="sign-up-wrapper">
		<div class="sign-up-container">
			<h3>Registrar Usuario</h3>
			
			  <%
                	String error = (String) request.getAttribute("error");
                	if (error != null) {
                %>
                <div class="alert alert-error">
					<h5 class="text-center" style="color: #dc3545;"><%=error%></h5>
                </div>
                <% }
                	session.setAttribute("error", null);
                	%>
			
			<form action="sign-up" method="POST" id='editProfileForm' enctype="multipart/form-data">
				<div class="mb-3">
					<label for="nickname" class="form-label"> Nickname </label> <input
						type="text" class="form-control" id="nickname" name="nickname"
						value= "${nickname != null ? nickname : ''}" placeholder="Nickname" required />
					<div class="error-message" id="sign-up-error">Por favor
						ingrese un nickname</div>
				</div>

				<div class="mb-3">
					<label for="email" class="form-label"> Email </label> <input
						type="text" class="form-control" id="email" name="email"
						value="${email != null ? email : ''}" placeholder="name@example.com" required />
					<div class="error-message" id="sign-up-error">Por favor
						ingrese un email</div>
				</div>

				<div class="mb-3">
					<label for="nombre" class="form-label"> Nombre </label> <input
						type="text" class="form-control" id="nombre" name="nombre"
						value="${nombre != null ? nombre : ''}" placeholder="Nombre" required />
					<div class="error-message" id="sign-up-error">Por favor
						ingrese un nombre</div>
				</div>

				<div class="mb-3">
					<label for="imagen" class="form-label">Imagen (opcional)</label> <input
						class="form-control" type="file" id="imagen" name="imagen" accept="image/*" />
				</div>

				<div class="mb-3">
					<label for="password" class="form-label"> Contraseña </label> <input
						type="password" class="form-control" id="password" name="password"
						placeholder="**********" required />
					<div class="error-message" id="password-error">La contraseña
						es requerida</div>
				</div>
				<div class="mb-3">
					<label for="confirmPassword" class="form-label"> Confirme
						la contraseña </label> <input type="password" class="form-control"
						id="confirmPassword" name="confirmPassword"
						placeholder="**********" required />
					<div class="error-message" id="password-error">Se debe
						confirmar la contraseña</div>
				</div>

				<div class="mb-3">
					<label class="form-label d-block">Tipo de Usuario</label>
					<div class="form-check form-check-inline">
						<input class="form-check-input" type="radio" name="rol"
							id="rolAsistente" value="asistente" value="asistente" 
       						${rol == 'asistente' ? 'checked' : ''} required /> <label
							class="form-check-label" for="rolAsistente">Asistente</label>
					</div>

					<div class="form-check form-check-inline">
						<input class="form-check-input" type="radio" name="rol"
							id="rolOrganizador" value="organizador"
       						${rol == 'organizador' ? 'checked' : ''} required /> <label
							class="form-check-label" for="rolOrganizador">Organizador</label>
					</div>
				</div>

				<!-- Campos específicos para Asistente -->
				<div id="asistente-form" class="role-form" style="display: none;">
					<div class="mb-3">
						<label for="apellido" class="form-label">Apellido</label> <input
							type="text" class="form-control" id="apellido" name="apellido"
							value="${apellido != null ? apellido : ''}" placeholder="Apellido" required />
					</div>
					<div class="error-message" id="sign-up-error">Por favor
						ingrese un apellido</div>

					<div class="mb-3">
						<label for="nacimiento" class="form-label">Fecha de Nacimiento
							<span class="text-danger">*</span>
						</label> <input type="date" class="form-control" id="nacimiento" name="nacimiento" value="${nacimiento != null ? nacimiento : ''}" required/>
						<div class="error-message" id="sign-up-error">Por favor
							ingrese la fecha de nacimiento</div>
					</div>

					<div class="mb-3">
						<label for="institucion" class="form-label">Institución</label> <select
							class="form-control" id="institucion" name="institucion">
							<option value="">Seleccione una institución</option>
							<%
							List<String> instituciones = (List<String>) request.getAttribute("instituciones");
							if (instituciones != null) {
								for (String institucion: instituciones) {
							%>
							<option value="<%=institucion%>"><%=institucion%></option>
							<%}}%>
						</select>
					</div>
				</div>

				<!-- Campos específicos para Organizador -->
				<div id="organizador-form" class="role-form" style="display: none;">
					<div class="mb-3">
						<label for="descripcion" class="form-label">Descripción</label> <input
							type="text" class="form-control" id="descripcion"
							name="descripcion" value="${descripcion != null ? descripcion : ''}" placeholder="Descripción" required />
					</div>
					<div class="error-message" id="sign-up-error">Por favor
						ingrese una descripción</div>

					<div class="mb-3">
						<label for="link" class="form-label">Link</label> <input
							type="text" class="form-control" id="link" name="link"
							value="${link != null ? link : ''}" placeholder="www.organizador.com" />
					</div>
				</div>

				<div class="login-link">
					<button type="submit" class="btn btn-primary">Aceptar</button>
				</div>
				<div class="login-link">
					<div class="d-flex flex-column align-items-end">
						<a href="/eventos-uy-0.0.1-SNAPSHOT/login">Ya estas registrado?</a>
					</div>
				</div>
			</form>
		</div>
	</div>

	<script>
		document.addEventListener('DOMContentLoaded', function() {
		  const form = document.getElementById('editProfileForm');
		  const nicknameInput = document.getElementById('nickname');
		  const emailInput = document.getElementById('email');

		  let nicknameAvailable = false;
		  let emailAvailable = false;
		  let checkingNickname = false;
		  let checkingEmail = false;
		  let nicknameTimeout, emailTimeout;

		  // === Helper to toggle valid/invalid states ===
		  function setValidationState(input, isValid) {
			input.classList.remove("is-valid", "is-invalid");
			if (isValid === true) input.classList.add("is-valid");
			if (isValid === false) input.classList.add("is-invalid");
		  }

		  // === Nickname live check ===
		  nicknameInput.addEventListener("input", function () {
			clearTimeout(nicknameTimeout);
			nicknameAvailable = false;
			setValidationState(nicknameInput, null);

			if (!nicknameInput.value || nicknameInput.value.trim() === '') return;

			nicknameTimeout = setTimeout(() => {
			  const nickname = encodeURIComponent(nicknameInput.value);
			  const url = "/eventos-uy-0.0.1-SNAPSHOT/sign-up?checkNickname=" + nickname;
			  checkingNickname = true;

			  fetch(url)
				.then(res => res.json())
				.then(data => {
				  checkingNickname = false;
				  nicknameAvailable = !!data.available;
				  setValidationState(nicknameInput, data.available);
				})
				.catch(err => {
				  console.error("Error checking nickname:", err);
				  checkingNickname = false;
				  nicknameAvailable = false;
				  setValidationState(nicknameInput, false);
				});
			}, 500);
		  });

		  // === Email live check ===
		  emailInput.addEventListener("input", function () {
			clearTimeout(emailTimeout);
			emailAvailable = false;
			setValidationState(emailInput, null);

			if (!emailInput.value || emailInput.value.trim() === '') return;

			emailTimeout = setTimeout(() => {
			  const email = encodeURIComponent(emailInput.value);
			  const url = "/eventos-uy-0.0.1-SNAPSHOT/sign-up?checkEmail=" + email;
			  checkingEmail = true;

			  fetch(url)
				.then(res => res.json())
				.then(data => {
				  checkingEmail = false;
				  emailAvailable = !!data.available;
				  setValidationState(emailInput, data.available);
				})
				.catch(err => {
				  console.error("Error checking email:", err);
				  checkingEmail = false;
				  emailAvailable = false;
				  setValidationState(emailInput, false);
				});
			}, 500);
		  });

		  // === Form submission check ===
		  form.addEventListener('submit', function(e) {
			const password = document.getElementById('password').value;
			const confirmPassword = document.getElementById('confirmPassword').value;

			// prevent submit if validation checks are pending or invalid
			if (checkingNickname || checkingEmail || !nicknameAvailable || !emailAvailable) {
			  e.preventDefault();
			  return;
			}

			if (password !== confirmPassword) {
			  e.preventDefault();
			  alert('Las contraseñas no coinciden. Por favor, verifica.');
			}
		  });
		});
	</script>

	<script>
		document.addEventListener("DOMContentLoaded", () => {
			  const rolAsistente = document.getElementById("rolAsistente");
			  const rolOrganizador = document.getElementById("rolOrganizador");
			  const formAsistente = document.getElementById("asistente-form");
			  const formOrganizador = document.getElementById("organizador-form");

			  function toggleForms() {
				if (rolAsistente.checked) {
				  formAsistente.style.display = "block";
				  formOrganizador.style.display = "none";
				  const apellido = document.getElementById("apellido");
				  const fechaNacimiento = document.getElementById("nacimiento");
				  apellido.required = true;
				  fechaNacimiento.required = true;

				  formOrganizador.querySelectorAll("[name]").forEach(el => el.required = false);
				} 
				else if (rolOrganizador.checked) {
				  formOrganizador.style.display = "block";
				  formAsistente.style.display = "none";
				  
				  const descripcion = document.getElementById("descripcion");
			      const link = document.getElementById("link");

			      descripcion.required = true;
			      link.required = false;

				  formAsistente.querySelectorAll("[name]").forEach(el => el.required = false);
				}
			  }

			  rolAsistente.addEventListener("change", toggleForms);
			  rolOrganizador.addEventListener("change", toggleForms);

			  toggleForms();
		});
	</script>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
	</script>
</body>
</html>