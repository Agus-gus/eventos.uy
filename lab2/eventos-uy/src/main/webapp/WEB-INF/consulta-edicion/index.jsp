<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="publicar.DtEvento"%>
<%@page import="publicar.DtEdicion"%>
<%@page import="publicar.DtOrganizador"%>
<%@page import="publicar.DtUsuario"%>
<%@page import="publicar.DtRegistro"%>
<%@page import="publicar.EstadoEdicion"%>
<%@page import="java.util.Map"%>
<!doctype html>
<html>

<head>
<title>Eventos.uy - Consulta de Edición de Evento</title>

<jsp:include page="/WEB-INF/template/head.jsp" />
</head>

<body>
	<%
		DtEdicion edicion = (DtEdicion) request.getAttribute("edicion");
		Map<String, Boolean> asistencias = (Map<String, Boolean>) request.getAttribute("asistencias");
		DtEvento evento = (DtEvento) request.getAttribute("evento");
		DtOrganizador organizador = (DtOrganizador) request.getAttribute("organizador_edicion");
		DtUsuario usuario = (DtUsuario) session.getAttribute("usuario");

	    boolean esOrganizador = false;
	    if (usuario != null && organizador != null) {
	        esOrganizador = usuario.getNickname().equals(organizador.getNickname());
	    }
	%>
	<jsp:include page="/WEB-INF/template/header.jsp" />
	<div class="container-fluid">
		<div class="row">
			<jsp:include page="/WEB-INF/template/sidebar.jsp" />

			<div class="col-md-8">
				<div class="card mb-3 mt-3">
					<img src="${pageContext.request.contextPath}/images/<%= edicion.getImage() %>"
  						class="img-fluid rounded-start"
  						alt=""
  						style="width: 300px; height: 150px"
					/>
					<div class="card-body d-flex align-items-end">
						<h5 class="card-title mb-0"><%= edicion.getNombre() %></h5>
					</div>
					<div class="card-body">
						<p class="card-text">
							<% 
								if (edicion.getEstado().equals("Aceptada")) {
							%>
								<strong>Estado:</strong>
								<span class="fw-bold text-success"><%= edicion.getEstado() %></span><br />
							<%
								} else if (edicion.getEstado().equals("Ingresada")) {
							%>
								<strong>Estado:</strong>
								<span class="fw-bold text-warning"><%= edicion.getEstado() %></span><br />
							<%
								} else {
							%>
								<strong>Estado:</strong>
								<span class="fw-bold text-danger"><%= edicion.getEstado() %></span><br />
							<% } %>
							<strong>Ciudad:</strong> <%= edicion.getCiudad() %><br />
							<strong>Pais:</strong> <%= edicion.getPais() %><br />
							<strong>Sigla:</strong> <%= edicion.getSigla() %><br />
							<strong>Fecha Inicio:</strong> <%= edicion.getFechaInicio() %><br />
							<strong>Fecha Fin:</strong> <%= edicion.getFechaFin() %><br />
							<strong>Fecha Alta:</strong> <%= edicion.getFechaAlta() %>
						</p>
					</div>
					<div class="card-body">
						<h5 class="card-title mb-0">Asistencia</h5>
						<p class="card-text">
							<% 
							for (Map.Entry<String, Boolean> entry : asistencias.entrySet()) {
								String nickname = entry.getKey();
								Boolean asistio = entry.getValue(); %>
								<p>
									<strong>Nickname:</strong> <%= nickname %> — 
									<span style="color: <%= asistio ? "green" : "red" %>;">
										<%= asistio ? "asistencia confirmada" : "no confirmó asistencia" %>
									</span>
								</p>
						<% } if (asistencias.isEmpty()) { %>
							<p>No existen registros.</p>
						<% } %>
					</div>
				</div>

				<%
					DtRegistro registro = (DtRegistro) request.getAttribute("registro");
				
					if (registro != null) {
				%>
				<!-- Información del registro -->
				<div class="card mb-3 mt-3">
					<div class="card-body d-flex align-items-start">
						<div class="flex-grow-1">
							<h5 class="card-title mb-3">
								Registro	
							</h5>
							<p class="card-text">
								<strong>Fecha de Registro:</strong>
								<%=registro.getFechaAlta() %><br />
								<strong>Costo:</strong> <%=registro.getCosto() %><br />
								<%
								if (registro.getNombreInstitucion() == null){
								%>
								<strong>Patrocinador:</strong> No se utilizó
								codigo de patrocinio.<br />
								<strong>Código:</strong> No se utilizó
								codigo de patrocinio.<br />
								<%
								} else{
								%>
								<strong>Patrocinador:</strong> <%=registro.getNombreInstitucion() %><br />
								<strong>Código:</strong> <%=registro.getCodigo() %><br />
								<%
								}
								%>
								<strong>Tipo de Registro:</strong>
								<a href="consultaTipoRegistro?edicion=<%=edicion.getNombre()%>&tipoRegistro=<%=registro.getTipoRegistro()%>">
								<%=registro.getTipoRegistro()%></a
								><br />
							</p>
						</div>
					</div>
				</div>
				<%
					}
				%>
			</div>

			<div class="col-md-2">
				<div class="card mb-3 mt-3">
					<div class="card-body">
						<h5 class="card-title">Evento</h5>
					</div>
					<ul class="list-group list-group-flush">
						<li class="list-group-item p-0">
							<a
								class="list-group-item list-group-item-action list-group-flush"
								href="/eventos-uy-0.0.1-SNAPSHOT/consultaEvento?evento=<%=java.net.URLEncoder.encode(edicion.getEvento(), "UTF-8") %>"
								>
								<img
									src="resources/img/<%= evento.getImage() %>"
									onerror="resources/img/placeholder.jpg"
									class="img-fluid mb-2"
									alt="Maratón 2022" 
									style="max-width: 60%"
								/>
								<br /> <%= edicion.getEvento() %>
							</a>
						</li>
					</ul>
				</div>

				<div class="card mb-3 mt-3">
					<div class="card-body">
						<h5 class="card-title">Organizador</h5>
					</div>
					<ul class="list-group list-group-flush">
						<li class="list-group-item p-0">
							<a
								class="list-group-item list-group-item-action list-group-flush"
								href="/eventos-uy-0.0.1-SNAPSHOT/perfil?nickname=<%= java.net.URLEncoder.encode(edicion.getOrganizador(), "UTF-8") %>"
							>
								<img
									src="resources/img/<%= organizador.getImage() %>"
									onerror="resources/img/placeholder.jpg"
									class="img-fluid mb-2" 
									alt="<%= organizador.getNombre() %>" 
									style="max-width: 60%" 
								/> <br />
								<%= organizador.getNombre() %>
							</a>
						</li>
					</ul>
				</div>

				<div class="card mb-3 mt-3">
					<div class="card-body">
						<h5 class="card-title">Tipos Registro</h5>
					</div>
					<ul class="list-group list-group-flush">
					<%
						for (String tipoRegistro : edicion.getTiposRegistro()) {
					%>
						<li class="list-group-item list-group-item-action list-group-flush">
							<a	
								class="text-decoration-none text-dark"
								href="/eventos-uy-0.0.1-SNAPSHOT/consultaTipoRegistro?edicion=<%= java.net.URLEncoder.encode(edicion.getNombre(), "UTF-8")%>&tipoRegistro=<%= java.net.URLEncoder.encode(tipoRegistro, "UTF-8") %>"
							>
								<%= tipoRegistro %>
							</a>
						</li>
					<% } %>
					<% if (esOrganizador && !evento.isFinalizado()) { %>
						<li class="list-group-item list-group-item-action list-group-flush">
							<a	
								class="text-decoration-none text-primary"
								href="/eventos-uy-0.0.1-SNAPSHOT/alta-tipo-registro?edicion=<%= java.net.URLEncoder.encode(edicion.getNombre(), "UTF-8") %>"
							>
								<i class="bi bi-plus-circle"></i> Agregar tipo de registro...
							</a>
						</li>
					<% } %>
					</ul>
				</div>
				<div class="card mb-3 mt-3">
					<div class="card-body">
						<h5 class="card-title">Patrocinios</h5>
					</div>
					<ul class="list-group list-group-flush">
					<%
						if (edicion.getPatrocinios().size() != 0) {
							for (String patrocinio : edicion.getPatrocinios()) {
					%>
						<li class="list-group-item list-group-item-action list-group-flush">
							<a	
								class="text-decoration-none text-dark"
								href="/eventos-uy-0.0.1-SNAPSHOT/consultaPatrocinio?edicion=<%= java.net.URLEncoder.encode(edicion.getNombre(), "UTF-8") %>"
							>
								<%= patrocinio %>
							</a>
						</li>
					<% 
							}
						} else {
					%>
						<li class="list-group-item list-group-flush">
							N/C
						</li>
					<% } %>
					<% if (esOrganizador && organizador.getNickname().equals(edicion.getOrganizador()) && !evento.isFinalizado()) { %>
						<li class="list-group-item list-group-item-action list-group-flush">
							<a	
								class="text-decoration-none text-primary"
								href="/eventos-uy-0.0.1-SNAPSHOT/altaPatrocinio?edicion=<%= java.net.URLEncoder.encode(edicion.getNombre(), "UTF-8") %>"
							>
								<i class="bi bi-plus-circle"></i> Agregar patrocinio...
							</a>
						</li>
					<% } %>
					</ul>
				</div>
			</div>
		</div>
	</div>
	<jsp:include page="/WEB-INF/template/footer.jsp" />
	<script src="js/bootstrap.bundle.min.js"></script>
</body>
</html>