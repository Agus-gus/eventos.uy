<%@page contentType="text/html" pageEncoding="UTF-8"%>
<<<<<<< HEAD
<%@page import="logica.datatypes.DTEvento"%>
=======
<%@page import="com.eventosuy.model.datatypes.DTEvento"%>
<%@page import="com.eventosuy.model.datatypes.DTEdicion"%>
>>>>>>> ccafa13 (PMD y Ceckstyle)
<%@ page import="java.util.List"%>
<!doctype html>
<html lang="es">
<head>
	<jsp:include page="/WEB-INF/template/head.jsp" />
	<title>Eventos.uy - Consulta de Evento</title>
</head>

<body>
	<jsp:include page="/WEB-INF/template/header.jsp" />
	
	<div class="container-fluid">
		<div class="row">
			<jsp:include page="/WEB-INF/template/sidebar.jsp" />
			
			<%
				Boolean modoDetalle = (Boolean) request.getAttribute("modoDetalle");
				DTEvento evento = (DTEvento) request.getAttribute("evento");
				List<DTEvento> eventos = (List<DTEvento>) request.getAttribute("eventos");
				String error = (String) request.getAttribute("error");
				
				if (modoDetalle == null) modoDetalle = false;
			%>

			<!-- Mostrar errores si existen -->
			<% if (error != null) { %>
				<div class="col-md-10">
					<div class="alert alert-danger alert-dismissible fade show mt-3" role="alert">
						<%= error %>
						<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				</div>
			<% } %>

			<% if (modoDetalle && evento != null) { %>
				<!-- MODO DETALLE: Mostrar información del evento específico -->
				<div class="col-md-8">
					<div class="card mb-3 mt-3">
						<div class="card-body d-flex align-items-start">
							<% if (evento.getImage() != null && !evento.getImage().isEmpty()) { %>
								<img src="<%=request.getContextPath()%>/resources/img/<%= evento.getImage() %>"
									alt="<%= evento.getNombre() %>" 
									style="width: 160px; height: auto"
									class="me-3"
									onerror="this.src='<%=request.getContextPath()%>/resources/img/placeholderEvento.jpeg';" />
							<% } else { %>
								<img src="<%=request.getContextPath()%>/resources/img/placeholderEvento.jpeg"
									alt="<%= evento.getNombre() %>" 
									style="width: 160px; height: auto"
									class="me-3" />
							<% } %>
							
							<div class="flex-grow-1">
								<h5 class="card-title mb-3"><%= evento.getNombre() %></h5>
								<p class="card-text">
									<strong>Descripción:</strong><br>
									<%= evento.getDescripcion() %>
								</p>
								<p class="card-text">
									<strong>Sigla:</strong> <%= evento.getSigla() %><br>
									<strong>Categorías:</strong> 
									<%
										List<String> categorias = evento.getCategorias();
										if (categorias != null && !categorias.isEmpty()) {
											for (int i = 0; i < categorias.size(); i++) {
												out.print(categorias.get(i));
												if (i < categorias.size() - 1) out.print(", ");
											}
										} else {
											out.print("Sin categorías");
										}
									%>
									<br>
									<strong>Fecha de Alta:</strong> <%= evento.getFechaAlta() %>
								</p>
							</div>
						</div>
					</div>
				</div>

				<div class="col-md-2">
					<!-- Ediciones Confirmadas -->
					<div class="card mb-3 mt-3">
						<div class="card-body">
							<h5 class="card-title">Ediciones</h5>
						</div>
						<%
							List<DTEdicion> edicionesConfirmadas = (List<DTEdicion>) request.getAttribute("edicionesConfirmadas");
							if (edicionesConfirmadas != null && !edicionesConfirmadas.isEmpty()) {
						%>
							<ul class="list-group list-group-flush">
								<% for (DTEdicion edicion : edicionesConfirmadas) { %>
									<li class="list-group-item list-group-item-action edicion-item"
										style="cursor: pointer;" 
										data-edicion="<%= edicion.getNombre() %>">
										<strong><%= edicion.getNombre() %></strong>
										<br>
										<small class="text-muted">
											<%= edicion.getFechaInicio() %>
										</small>
									</li>
								<% } %>
							</ul>
						<% } else { %>
							<div class="card-body">
								<p class="text-muted mb-0">No hay ediciones confirmadas</p>
							</div>
						<% } %>
					</div>
				</div>

			<% } else { %>
				<!-- MODO LISTA: Mostrar lista de eventos -->
				<div class="col-md-8">
					<div class="card mb-3 mt-3">
						<div class="card-body">
							<h5 class="card-title mb-3">Eventos Disponibles</h5>
							<p class="text-muted">Seleccione un evento para ver su información detallada</p>
						</div>
					</div>

					<%
						if (eventos != null && !eventos.isEmpty()) {
							for (DTEvento evt : eventos) {
					%>
						<div class="card mb-3 evento-card" style="cursor: pointer;" 
							onclick="window.location.href='<%=request.getContextPath()%>/consultaEvento?evento=<%=evt.getNombre()%>'">
							<div class="row g-0">
								<div class="col-md-3">
									<% if (evt.getImage() != null && !evt.getImage().isEmpty()) { %>
										<img src="<%=request.getContextPath()%>/resources/img/<%= evt.getImage() %>"
											class="img-fluid rounded-start" 
											alt="<%= evt.getNombre() %>"
											onerror="this.src='<%=request.getContextPath()%>/resources/img/placeholderEvento.jpeg';"
											style="width: 100%; height: 150px; object-fit: cover;" />
									<% } else { %>
										<img src="<%=request.getContextPath()%>/resources/img/placeholderEvento.jpeg"
											class="img-fluid rounded-start" 
											alt="<%= evt.getNombre() %>"
											style="width: 100%; height: 150px; object-fit: cover;" />
									<% } %>
								</div>
								<div class="col-md-9">
									<div class="card-body">
										<h5 class="card-title"><%= evt.getNombre() %></h5>
										<p class="card-text">
											<%= evt.getDescripcion().length() > 150 
												? evt.getDescripcion().substring(0, 150) + "..." 
												: evt.getDescripcion() %>
										</p>
										<p class="card-text">
											<small class="text-muted">
												<strong>Sigla:</strong> <%= evt.getSigla() %> | 
												<strong>Fecha Alta:</strong> <%= evt.getFechaAlta() %>
												<% if (evt.getEdiciones() != null && !evt.getEdiciones().isEmpty()) { %>
													| <strong>Ediciones:</strong> <%= evt.getEdiciones().size() %>
												<% } %>
											</small>
										</p>
										<% if (evt.getCategorias() != null && !evt.getCategorias().isEmpty()) { %>
											<div class="mt-2">
												<% for (String cat : evt.getCategorias()) { %>
													<span class="badge bg-primary me-1"><%= cat %></span>
												<% } %>
											</div>
										<% } %>
									</div>
								</div>
							</div>
						</div>
					<%
							}
						} else {
					%>
						<div class="card mb-3">
							<div class="card-body text-center">
								<p class="text-muted mb-0">No hay eventos disponibles</p>
							</div>
						</div>
					<%
						}
					%>
				</div>
			<% } %>
		</div>
	</div>

	<jsp:include page="/WEB-INF/template/footer.jsp" />

	<script src="<%=request.getContextPath()%>/resources/js/bootstrap.bundle.min.js"></script>
	<script>
		document.addEventListener('DOMContentLoaded', function () {
			// Hover effect para las tarjetas de eventos
			const eventoCards = document.querySelectorAll('.evento-card');
			eventoCards.forEach(card => {
				card.addEventListener('mouseenter', function() {
					this.style.boxShadow = '0 4px 8px rgba(0,0,0,0.2)';
					this.style.transform = 'translateY(-2px)';
					this.style.transition = 'all 0.3s ease';
				});
				card.addEventListener('mouseleave', function() {
					this.style.boxShadow = '';
					this.style.transform = '';
				});
			});

			// Navegación a ediciones
			const edicionesItems = document.querySelectorAll('.edicion-item');
			edicionesItems.forEach(item => {
				item.addEventListener('click', function () {
					const edicionNombre = this.dataset.edicion;
					// Redirigir a consulta de edición de evento
					window.location.href = '<%=request.getContextPath()%>/consulta-edicion?nombre_edicion=' + encodeURIComponent(edicionNombre);
				});
			});

			// Hover effect para items de edición
			edicionesItems.forEach(item => {
				item.addEventListener('mouseenter', function() {
					this.style.backgroundColor = '#f8f9fa';
				});
				item.addEventListener('mouseleave', function() {
					this.style.backgroundColor = '';
				});
			});
		});
	</script>

	<style>
		.evento-card {
			transition: all 0.3s ease;
		}
		
		.evento-card:hover {
			box-shadow: 0 4px 8px rgba(0,0,0,0.2);
			transform: translateY(-2px);
		}

		.edicion-item:hover {
			background-color: #f8f9fa !important;
		}
	</style>
</body>
</html>
