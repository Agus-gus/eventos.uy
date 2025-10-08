<!doctype html>
<html lang="es">
<head>
<!-- Head Template-->
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<meta http-equiv="Content-type" content="text/html; charset=utf-8" />
<meta http-equiv="Content-language" content="es" />
<link rel="stylesheet" href="templates/style.css" />
<link rel="stylesheet" href="css/bootstrap.min.css">
<!-- End Head Template-->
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
	<!-- Header Template-->
	<nav class="navbar navbar-light" id="header">
		<div class="container-fluid">
			<a class="navbar-brand btn-link" href="home.html">
				Eventos.uy </a>
			<form class="d-flex w-50" role="search">
				<input class="form-control me-2" type="search"
					placeholder="Usuario, Evento, Edición" aria-label="Search" />
				<button class="btn btn-outline-primary" type="submit">
					Buscar</button>
			</form>
			<div class="d-flex">
				<a href="login.html" class="btn btn-link">
					Iniciar Sesión </a> <a href="signup.html"
					class="btn btn-link"> Registrarme </a>
			</div>
		</div>
	</nav>
	<!-- End Header Template-->

	<div class="sign-up-wrapper">
		<div class="sign-up-container">
			<h3>Registrar Usuario</h3>
			<form action="sign-up" method="POST">

				<div class="mb-3">
					<label for="nickname" class="form-label"> Nickname </label> <input
						type="text" class="form-control" id="nickname" name="nickname"
						placeholder="Nickname" required />
					<div class="error-message" id="sign-up-error">Por favor
						ingrese un nickname</div>
				</div>

				<div class="mb-3">
					<label for="email" class="form-label"> Email </label> <input
						type="text" class="form-control" id="email" name="email"
						placeholder="name@example.com" required />
					<div class="error-message" id="sign-up-error">Por favor
						ingrese un email</div>
				</div>

				<div class="mb-3">
					<label for="nombre" class="form-label"> Nombre </label> <input
						type="text" class="form-control" id="nombre" name="nombre"
						placeholder="Nombre" required />
					<div class="error-message" id="sign-up-error">Por favor
						ingrese un nombre</div>
				</div>

				<div class="mb-3">
					<label for="imagen" class="form-label">Imagen (opcional)</label> <input
						class="form-control" type="file" id="imagen" accept="image/*" />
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
							id="rolAsistente" value="asistente" required /> <label
							class="form-check-label" for="rolAsistente">Asistente</label>
					</div>

					<div class="form-check form-check-inline">
						<input class="form-check-input" type="radio" name="rol"
							id="rolOrganizador" value="organizador" required /> <label
							class="form-check-label" for="rolOrganizador">Organizador</label>
					</div>
				</div>

				<!-- Campos específicos para Asistente -->
				<div id="asistente-form" class="role-form" style="display: none;">
					<div class="mb-3">
						<label for="apellido" class="form-label">Apellido</label> <input
							type="text" class="form-control" id="apellido" name="apellido"
							placeholder="Apellido" required />
					</div>
					<div class="error-message" id="sign-up-error">Por favor
						ingrese un apellido</div>

					<div class="mb-3">
						<label for="nacimiento" class="form-label">Fecha de Nacimiento
							<span class="text-danger">*</span>
						</label> <input type="date" class="form-control" id="nacimiento" required />
						<div class="error-message" id="sign-up-error">Por favor
							ingrese la fecha de nacimiento</div>
					</div>

					<div class="mb-3">
						<label for="institucion" class="form-label">Institución</label> <select
							class="form-control" id="institucion" name="institucion" required>
							<option value="">Seleccione una institución</option>
							<option value="Facultad de Ingeniería">Facultad de
								Ingeniería</option>
							<option value="ORT Uruguay">ORT Uruguay</option>
							<option value="Universidad Católica del Uruguay">Universidad
								Católica del Uruguay</option>
							<option value="Antel">Antel</option>
							<option
								value="Agencia Nacional de Investigación e Innovación (ANII)">Agencia
								Nacional de Investigación e Innovación (ANII)</option>
						</select>
					</div>
				</div>

				<!-- Campos específicos para Organizador -->
				<div id="organizador-form" class="role-form" style="display: none;">
					<div class="mb-3">
						<label for="descripcion" class="form-label">Descripción</label> <input
							type="text" class="form-control" id="descripcion"
							name="descripcion" placeholder="Descripción" required />
					</div>
					<div class="error-message" id="sign-up-error">Por favor
						ingrese una descripción</div>

					<div class="mb-3">
						<label for="link" class="form-label">Link</label> <input
							type="text" class="form-control" id="link" name="link"
							placeholder="www.organizador.com" />
					</div>
				</div>

				<div class="login-link">
					<button type="submit" class="btn btn-primary">Aceptar</button>
				</div>
				<div class="login-link">
					<div class="d-flex flex-column align-items-end">
						<a href="/eventos-uy/login">Ya estas registrado?</a>
					</div>
				</div>
			</form>
		</div>
	</div>
	<script>
	    	const roleRadios = document.querySelectorAll('input[name="rol"]');
	    	const asistenteForm = document.getElementById('asistente-form');
	    	const organizadorForm = document.getElementById('organizador-form');

			roleRadios.forEach(radio => {
			  radio.addEventListener('change', function () {
				if (this.value === 'asistente') {
				  asistenteForm.style.display = 'block';
				  organizadorForm.style.display = 'none';
				} else if (this.value === 'organizador') {
				  asistenteForm.style.display = 'none';
				  organizadorForm.style.display = 'block';
				}
			  });
			});
	    </script>
	<script src="js/bootstrap.bundle.min.js"></script>
</body>
</html>