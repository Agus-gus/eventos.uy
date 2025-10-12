<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="logica.datatypes.DTEvento"%>
<%@page import="logica.datatypes.DTEdicion"%>
<!doctype html>
<html lang="es">
<head>
	<jsp:include page="/WEB-INF/template/head.jsp" />
	<title>Eventos.uy - Alta de Tipo de Registro</title>
</head>

<body>
	<jsp:include page="/WEB-INF/template/header.jsp" />
	
	<div class="container-fluid">
		<div class="row">
			<jsp:include page="/WEB-INF/template/sidebar.jsp" />
			
			<%
				String evento = (String) request.getAttribute("evento");
				String edicion = (String) request.getAttribute("edicion");
				List<String> errores = (List<String>) request.getAttribute("errores");
				String errorNombre = (String) request.getAttribute("errorNombre");
				String errorGeneral = (String) request.getAttribute("errorGeneral");
				String errorEdicion = (String) request.getAttribute("errorEdicion");
				
				String nombre = (String) request.getAttribute("nombre");
				String descripcion = (String) request.getAttribute("descripcion");
				String costo = (String) request.getAttribute("costo");
				String cupos = (String) request.getAttribute("cupos");
				
				
				if (nombre == null) nombre = "";
				if (descripcion == null) descripcion = "";
				if (costo == null) costo = "";
				if (cupos == null) cupos = "";
			%>

			<div class="col-md-8">
				<!-- Mostrar errores generales -->
				<% if (errores != null && !errores.isEmpty()) { %>
					<div class="alert alert-danger alert-dismissible fade show mt-3" role="alert">
						<strong>Error:</strong> Por favor corrija los siguientes errores:
						<ul>
							<% for (String error : errores) { %>
								<li><%= error %></li>
							<% } %>
						</ul>
						<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				<% } %>
				
				<% if (errorGeneral != null) { %>
					<div class="alert alert-danger alert-dismissible fade show mt-3" role="alert">
						<%= errorGeneral %>
						<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				<% } %>
				
				<div class="card mb-3 mt-3">
					<div class="card-body">
						<h5 class="card-title mb-3">Nuevo Tipo de Registro</h5>
						<form id="altaTipoRegistroForm" action="<%=request.getContextPath()%>/altaTipoRegistro" method="POST" enctype="multipart/form-data">
							<!-- Evento -->
							<div class="mb-3">
								<label for="evento" class="form-label">
									Evento 
								</label>
								<input type="text" class="form-control form-control-lg" id="evento" name="evento" value="<%=evento %>" readonly />
							</div>
							<!-- Edicion -->
							<div class="mb-3">
								<label for="edicion" class="form-label">
									Edición
								</label>
								<input type="text" class="form-control form-control-lg" id="edicion" name="edicion" value="<%=edicion %>" readonly />
							</div>
							<!-- Nombre -->
							<div class="mb-3">
								<label for="nombre" class="form-label">
									Nombre <span class="text-danger">*</span>
								</label>
								<input type="text" class="form-control <%= errorNombre != null ? "is-invalid" : "" %>" 
									id="nombre" name="nombre" 
									placeholder="Nombre del Tipo de Registro (único en la edicion)"
									value="<%= nombre %>"
									required />
								<% if (errorNombre != null) { %>
									<div class="invalid-feedback d-block">
										<%= errorNombre %>
									</div>
								<% } %>
								<div id="nombreClientError" class="text-danger mt-1" style="display: none;">
									El nombre es obligatorio
								</div>
							</div>

							<!-- Descripción -->
							<div class="mb-3">
								<label for="descripcion" class="form-label">
									Descripción <span class="text-danger">*</span>
								</label>
								<textarea class="form-control" id="descripcion" name="descripcion" 
									rows="4" placeholder="Descripción del tipo de registro" 
									required><%= descripcion %></textarea>
								<div id="descripcionError" class="text-danger mt-1" style="display: none;">
									La descripción es obligatoria
								</div>
							</div>

							<!-- Costo -->
							<div class="mb-3">
								<label for="costo" class="form-label">
									Costo <span class="text-danger">*</span>
								</label>
								<input type="text" class="form-control" id="costo" name="costo" 
									placeholder="Costo del tipo de registro" value="<%= costo %>" 
									required />
								<div id="costoError" class="text-danger mt-1" style="display: none;">
									El Costo es obligatorio
								</div>
							</div>

							<!-- Cupos -->
							<div class="mb-3">
								<label for="cupos" class="form-label">
									Cupos <span class="text-danger">*</span>
								</label>
								<input type="text" class="form-control" id="cupos" name="cupos" 
									placeholder="Cupos del tipo de registro" value="<%= cupos %>" 
									required />
								<div id="cuposError" class="text-danger mt-1" style="display: none;">
									El campo Cupos es obligatorio
								</div>
							</div>

							<!-- Botones -->
							<div class="d-flex justify-content-end gap-2">
								<a href="<%=request.getContextPath()%>/home" 
									class="btn btn-outline-secondary">
									Cancelar
								</a>
								<button type="submit" class="btn btn-primary" id="guardarBtn">
									Guardar Tipo de Registro
								</button>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>

	<jsp:include page="/WEB-INF/template/footer.jsp" />

	<!-- Modal de confirmación -->
	<div class="modal fade" id="confirmacionModal" tabindex="-1" 
		aria-labelledby="confirmacionModalLabel" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="confirmacionModalLabel">
						Tipo de Registro creado exitosamente
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal" 
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p>El tipo de registro ha sido dado de alta correctamente.</p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-primary" data-bs-dismiss="modal">
						Aceptar
					</button>
				</div>
			</div>
		</div>
	</div>

	<script src="<%=request.getContextPath()%>/resources/js/bootstrap.bundle.min.js"></script>
	<script>
		// Validaciones del lado del cliente
		document.addEventListener('DOMContentLoaded', function () {
			const form = document.getElementById('altaTipoRegistroForm');
			const nombreInput = document.getElementById('nombre');
			const descripcionInput = document.getElementById('descripcion');
			const costoInput = document.getElementById('costo');
			const cuposInput = document.getElementById('cupos');
			
			const nombreClientError = document.getElementById('nombreClientError');
			const descripcionError = document.getElementById('descripcionError');
			const costoError = document.getElementById('costoError');
			const cuposError = document.getElementById('cuposError');


			// Limpiar errores al escribir
			nombreInput.addEventListener('input', function () {
				this.classList.remove('is-invalid');
				nombreClientError.style.display = 'none';
			});

			descripcionInput.addEventListener('input', function () {
				descripcionError.style.display = 'none';
			});

			costoInput.addEventListener('input', function () {
				costoError.style.display = 'none';
			});
			
			cuposInput.addEventListener('input', function (){
				cuposError.style.display = 'none';
			});

			// Validación al enviar el formulario
			form.addEventListener('submit', function (e) {
				let esValido = true;

				// Validar nombre
				const nombre = nombreInput.value.trim();
				if (!nombre) {
					nombreClientError.style.display = 'block';
					nombreInput.classList.add('is-invalid');
					esValido = false;
				} else {
					nombreClientError.style.display = 'none';
					nombreInput.classList.remove('is-invalid');
				}

				// Validar descripción
				if (!descripcionInput.value.trim()) {
					descripcionError.style.display = 'block';
					esValido = false;
				} else {
					descripcionError.style.display = 'none';
				}

				// Validar costo
				if (!costoInput.value.trim()) {
					costoError.style.display = 'block';
					esValido = false;
				} else {
					costoError.style.display = 'none';
				}

				// Validar cupos
				if (!cuposInput.value.trim()) {
					cuposError.style.display = 'block';
					esValido = false;
				} else {
					cuposError.style.display = 'none';
				}

			});

			// Mostrar modal si hay mensaje de éxito en sesión
			<% 
			String mensajeExito = (String) session.getAttribute("mensajeExito");
			if (mensajeExito != null) {
				session.removeAttribute("mensajeExito");
			%>
				const modal = new bootstrap.Modal(document.getElementById('confirmacionModal'));
				document.querySelector('#confirmacionModal .modal-body p').textContent = '<%= mensajeExito %>';
				modal.show();
			<% } %>
		});
	</script>
</body>
</html>