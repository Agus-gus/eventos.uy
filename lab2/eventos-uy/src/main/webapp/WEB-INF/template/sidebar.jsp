<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.eventosuy.model.datatypes.DTUsuario"%>
<%@page import="com.eventosuy.model.datatypes.DTAsistente"%>
<%@page import="com.eventosuy.model.datatypes.DTOrganizador"%>

<!-- Sidebar Template-->
<%
Boolean esAsistente = false;
Boolean esOrganizador = false;
DTUsuario usr = (DTUsuario) session.getAttribute("usuario");
if (usr != null) {
    if (usr instanceof DTAsistente) {
        esAsistente = true;
    } else if (usr instanceof DTOrganizador) {
        esOrganizador = true;
    }
}%>
<div class="col-md-2">
	<div class="card mb-3 mt-3">
		<div class="col-md-12">
			<div class="card-body">
				<h5 class="card-title">Usuarios</h5>
				<ul class="list-group list-group-flush">
					<li
						class="list-group-item list-group-item-action list-group-flush"
					>
						<a href="/eventos-uy/usuarios"
							>Consulta de Usuario</a
						>
					</li>
				</ul>
			</div>
		</div>
	</div>

	<div class="card mb-3 mt-3">
		<div class="col-md-12">
			<div class="card-body">
				<h5 class="card-title">Eventos</h5>
				<ul class="list-group list-group-flush">
					<li
						class="list-group-item list-group-item-action list-group-flush"
					>
						<a href="/eventos-uy/listarEventos?action=ConsultaEdicion"
							>Consulta de Edicion de Evento</a
						>
					</li>
					<li
						class="list-group-item list-group-item-action list-group-flush"
					>
						<a href="./listarEventos?action=ConsultaTipoRegistro"
							>Consulta de Tipo de Registro</a
						>
					</li>
					<% if (esOrganizador) { %>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="<%=request.getContextPath()%>/altaEvento">Alta de Evento</a>
						</li>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="/eventos-uy/listarEventos?action=AltaEdicion"
								>Alta de Edición de Evento</a
							>
						</li>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="./listarEdiciones?organizador=<%=usr.getNickname()%>&action=AltaTipoRegistro"
								>Alta de Tipo de Registro</a
							>
						</li>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="./listarEdiciones?organizador=<%=usr.getNickname()%>&action=ConsultarRegistro"
								>Consulta de Registro a Edición de Evento</a
							>
						</li>
					<% }  else if (esAsistente) {%>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="./registroEdicionDeEvento.html"
								>Registro a Edición de Evento</a
							>
						</li>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="./listarRegistro"
								>Consulta de Registro a Edición de Evento</a
							>
						</li>
					<% } %>
				</ul>
			</div>
		</div>
	</div>

	<div class="card mb-3 mt-3">
		<div class="col-md-12">
			<div class="card-body">
				<h5 class="card-title">Patrocinios</h5>
				<ul class="list-group list-group-flush">
					<li
						class="list-group-item list-group-item-action list-group-flush"
					>
						<a href="/eventos-uy/consultaPatrocinio1"
							>Consulta de Patrocinio</a
						>
					</li>
					<% if (esOrganizador) { %>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="/eventos-uy/altaInstitucion">Alta de Institución</a>
						</li>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="/eventos-uy/listarEventos?action=AltaPatrocinio">Alta de Patrocinio</a>
						</li>
					<% } %>
				</ul>
			</div>
		</div>
	</div>
</div>
<!-- End Sidebar Template-->
