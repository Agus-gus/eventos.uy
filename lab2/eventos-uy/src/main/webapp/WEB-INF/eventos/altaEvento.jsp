<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<!doctype html>
<html lang="es">
<head>
	<jsp:include page="/WEB-INF/template/head.jsp" />
	<title>Eventos.uy - Alta de Evento</title>
</head>

<body>
	<jsp:include page="/WEB-INF/template/header.jsp" />
	
	<div class="container-fluid">
		<div class="row">
			<jsp:include page="/WEB-INF/template/sidebar.jsp" />
			
			<%
				List<String> categorias = (List<String>) request.getAttribute("categorias");
				List<String> errores = (List<String>) request.getAttribute("errores");
				String errorNombre = (String) request.getAttribute("errorNombre");
				String errorGeneral = (String) request.getAttribute("errorGeneral");
				
				String nombre = (String) request.getAttribute("nombre");
				String descripcion = (String) request.getAttribute("descripcion");
				String sigla = (String) request.getAttribute("sigla");
				
				if (nombre == null) nombre = "";
				if (descripcion == null) descripcion = "";
				if (sigla == null) sigla = "";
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
						<h5 class="card-title mb-3">Nuevo Evento</h5>
						<form id="altaEventoForm" action="<%=request.getContextPath()%>/altaEvento" method="POST" enctype="multipart/form-data">
							<!-- Nombre -->
							<div class="mb-3">
								<label for="nombre" class="form-label">
									Nombre <span class="text-danger">*</span>
								</label>
								<input type="text" class="form-control <%= errorNombre != null ? "is-invalid" : "" %>" 
									id="nombre" name="nombre" 
									placeholder="Nombre del evento (único en la plataforma)"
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
									rows="4" placeholder="Descripción del evento" 
									required><%= descripcion %></textarea>
								<div id="descripcionError" class="text-danger mt-1" style="display: none;">
									La descripción es obligatoria
								</div>
							</div>

							<!-- Sigla -->
							<div class="mb-3">
								<label for="sigla" class="form-label">
									Sigla <span class="text-danger">*</span>
								</label>
								<input type="text" class="form-control" id="sigla" name="sigla" 
									placeholder="Sigla del evento" value="<%= sigla %>" 
									required />
								<div id="siglaError" class="text-danger mt-1" style="display: none;">
									La sigla es obligatoria
								</div>
							</div>

							<!-- Categorías -->
							<div class="mb-3">
								<label for="categorias" class="form-label">
									Categorías <span class="text-danger">*</span>
								</label>
								<div class="form-check-container" 
									style="max-height: 200px; overflow-y: auto; border: 1px solid #ced4da; border-radius: 0.375rem; padding: 10px;">
									<%
									if (categorias != null) {
										for (String categoria : categorias) {
											String catId = "cat-" + categoria.toLowerCase().replaceAll("\\s+", "-");
									%>
											<div class="form-check">
												<input class="form-check-input categoria-check" 
													type="checkbox" name="categorias[]" 
													value="<%= categoria %>" id="<%= catId %>">
												<label class="form-check-label" for="<%= catId %>">
													<%= categoria %>
												</label>
											</div>
									<%
										}
									}
									%>
								</div>
								<div id="categoriasError" class="text-danger mt-1" style="display: none;">
									Debe seleccionar al menos una categoría
								</div>
							</div>

							<!-- Imagen (opcional) -->
							<div class="mb-3">
								<label for="imagen" class="form-label">Imagen (opcional)</label>
								<input class="form-control" type="file" id="imagen" name="imagen" 
									accept="image/*" />
								<div class="form-text">
									Formatos soportados: JPG, PNG, GIF. Tamaño máximo: 5MB
								</div>
								<div id="imagenError" class="text-danger mt-1" style="display: none;">
									El archivo debe ser una imagen válida y no superar los 5MB
								</div>
							</div>

							<!-- Fecha de alta -->
							<div class="mb-3">
								<div class="form-text">
									<strong>Fecha de alta:</strong> Se registrará automáticamente la fecha actual
								</div>
							</div>

							<!-- Botones -->
							<div class="d-flex justify-content-end gap-2">
								<a href="<%=request.getContextPath()%>/home" 
									class="btn btn-outline-secondary">
									Cancelar
								</a>
								<button type="submit" class="btn btn-primary" id="guardarBtn">
									Guardar Evento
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
						Evento creado exitosamente
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal" 
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p>El evento ha sido dado de alta correctamente.</p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-primary" data-bs-dismiss="modal">
						Aceptar
					</button>
				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
	</script>
	<script>
		// Validaciones del lado del cliente
		document.addEventListener('DOMContentLoaded', function () {
			const form = document.getElementById('altaEventoForm');
			const nombreInput = document.getElementById('nombre');
			const descripcionInput = document.getElementById('descripcion');
			const siglaInput = document.getElementById('sigla');
			const imagenInput = document.getElementById('imagen');
			const categoriasCheckboxes = document.querySelectorAll('.categoria-check');
			
			const nombreClientError = document.getElementById('nombreClientError');
			const descripcionError = document.getElementById('descripcionError');
			const siglaError = document.getElementById('siglaError');
			const categoriasError = document.getElementById('categoriasError');
			const imagenError = document.getElementById('imagenError');

			// Función para validar categorías
			function validarCategorias() {
				const algunaSeleccionada = Array.from(categoriasCheckboxes).some(cb => cb.checked);
				if (!algunaSeleccionada) {
					categoriasError.style.display = 'block';
					return false;
				} else {
					categoriasError.style.display = 'none';
					return true;
				}
			}

			// Función para validar imagen
			function validarImagen() {
				const archivo = imagenInput.files[0];
				if (archivo) {
					// Validar tamaño (5MB máximo)
					if (archivo.size > 5 * 1024 * 1024) {
						imagenError.textContent = 'El archivo no debe superar los 5MB';
						imagenError.style.display = 'block';
						return false;
					}
					
					// Validar tipo de archivo
					const tiposPermitidos = ['image/jpeg', 'image/png', 'image/gif'];
					if (!tiposPermitidos.includes(archivo.type)) {
						imagenError.textContent = 'Solo se permiten archivos JPG, PNG o GIF';
						imagenError.style.display = 'block';
						return false;
					}
					
					imagenError.style.display = 'none';
					return true;
				}
				imagenError.style.display = 'none';
				return true; // Es opcional, así que es válido si no hay archivo
			}

			// Listeners para validación en tiempo real
			categoriasCheckboxes.forEach(checkbox => {
				checkbox.addEventListener('change', validarCategorias);
			});

			imagenInput.addEventListener('change', validarImagen);

			// Limpiar errores al escribir
			nombreInput.addEventListener('input', function () {
				this.classList.remove('is-invalid');
				nombreClientError.style.display = 'none';
			});

			descripcionInput.addEventListener('input', function () {
				descripcionError.style.display = 'none';
			});

			siglaInput.addEventListener('input', function () {
				siglaError.style.display = 'none';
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

				// Validar sigla
				if (!siglaInput.value.trim()) {
					siglaError.style.display = 'block';
					esValido = false;
				} else {
					siglaError.style.display = 'none';
				}

				// Validar categorías
				if (!validarCategorias()) {
					esValido = false;
				}

				// Validar imagen
				if (!validarImagen()) {
					esValido = false;
				}

				if (!esValido) {
					e.preventDefault();
					// Scroll al primer error
					const primerError = document.querySelector('.text-danger[style*="display: block"]');
					if (primerError) {
						primerError.scrollIntoView({ behavior: 'smooth', block: 'center' });
					}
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
