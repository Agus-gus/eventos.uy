<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="logica.enums.EstadoSesion"%>
<%@ page import="logica.datatypes.DTUsuario"%>
<%@ page import="logica.datatypes.DTPatrocinio"%>
<%@ page import="logica.datatypes.DTEvento"%>
<%@ page import="logica.datatypes.DTEdicion"%>
<%@ page import="java.util.List"%>
<!doctype html>
<html>

<head>
	<title>Eventos.uy - Consulta de Patrocinio</title>
	<jsp:include page="/WEB-INF/template/head.jsp"></jsp:include>
</head>


<body>
<jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>
<div class="container-fluid">
	<div class="row">
		<jsp:include page="/WEB-INF/template/sidebar.jsp"></jsp:include>

		<div class="container-fluid">
			<div class="row">
				<div id="sidebar-placeholder" class="col-md-2"></div>

				<div class="row">
					<div class="col-md-9 mt-3">

						<!-- Instituciones patrocinadoras -->
						<form action="consultaPatrocinio" method="GET">
                            <% DTEdicion edicion = (DTEdicion) request.getAttribute("edicion"); %>
                            <input type="hidden" name="edicion" value="<%= edicion.getNombre() %>">
                            <div class="mb-3">
                                <label for="institucion" class="form-label">Instituciones patrocinadoras</label>
                                <select class="form-select" id="institucion" name="institucion" required onchange="this.form.submit()">
                                    <option value="" selected disabled>--- Seleccionar Institucion ---</option>
                                    <% List<String> instituciones = (List<String>) request.getAttribute("instituciones"); %>
                                    <% if (instituciones != null) { %>
                                        <% for (String institucion : instituciones) { %>
                                            <option value="<%= institucion %>"
                                                <%= request.getParameter("institucion") != null && request.getParameter("institucion").equals(institucion) ? "selected" : "" %>>
                                                <%= institucion.split("-")[0] %>
                                            </option>
                                        <% } %>
                                    <% } else { %>
                                        <option value="" disabled>No hay instituciones disponibles</option>
                                    <% } %>
                                </select>
                            </div>
                        </form>

						<!-- Información de Patrocinio -->
                        <% DTPatrocinio patrocinio = (DTPatrocinio) request.getAttribute("patrocinio"); %>
                        <% if (patrocinio != null) { %>
						<div id="patrocinioCard" class="card mb-3 mt-3">
							<div class="card-body d-flex align-items-start">
								<div class="flex-grow-1">
									<h5 class="card-title mb-3">Información de Patrocinio</h5>
									<p class="card-text">
                                        <% if (patrocinio != null) { %>
                                            <strong>Institución:</strong> <%= patrocinio.getInstitucion() %> <br />
                                            <strong>Monto:</strong> <%= patrocinio.getMonto() %> <br />
                                            <strong>Cantidad:</strong> <%= patrocinio.getCantidadRegistros() %> <br />
                                            <strong>Nivel de Patrocinio:</strong> <%= patrocinio.getNivelPatrocinio().toString() %> <br />
                                            <strong>Tipo de Registro:</strong> <%= patrocinio.getTipoRegistro() %> <br />
                                            <strong>Código:</strong> <%= patrocinio.getCodigo() %> <br />
                                            <strong>Fecha de Alta:</strong> <%= patrocinio.getFechaAlta() %>
                                        <% } else { %>
                                            <div class="alert alert-warning">No se encontró información de patrocinio para la institución seleccionada.</div>
                                        <% } %>
                                    </p>
								</div>
							</div>
						</div>
                        <% } %>
						<a href="listarEventos?action=ConsultaPatrocinio" class="btn btn-outline-secondary"> ← Volver a Eventos </a>
					</div>

					<!-- Evento Card -->
					<div class="col-md-3 mt-3">
						<div class="card mb-3 h-100">
							<div class="card-header text-center">
								<h5 class="card-title mb-0">Evento</h5>
							</div>
                            <% DTEvento evento = (DTEvento) request.getAttribute("evento"); %>
							<div class="card-body text-center">
								<strong class="d-block mb-2"><%= evento.getNombre() %></strong> <img
									src="resources/img/<%= evento.getImage() %>" class="img-fluid rounded mb-2"
									alt="<%= evento.getNombre() %>" style="max-width: 80%;" 
                                    onerror="this.src='resources/img/placeholder.jpg';" /> <small class="text-muted d-block">
                                    <%= evento.getCategorias() != null ? evento.getCategorias().toString().replaceAll("[\\[\\]()]", "") : "" %> </small>
							</div>
						</div>
					</div>

				</div>

			</div>
		</div>

	</div>
</div>
<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>