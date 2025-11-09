<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="publicar.DtUsuario"%>
<%@page import="publicar.DtAsistente"%>
<%@page import="publicar.DtOrganizador"%>

<!-- Sidebar Template-->
<%
Boolean esAsistente = false;
Boolean esOrganizador = false;
DtUsuario usr = (DtUsuario) session.getAttribute("usuario");
if (usr != null) {
    if (usr instanceof DtAsistente) {
        esAsistente = true;
    } else if (usr instanceof DtOrganizador) {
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
						<a href="/eventos-uy-0.0.1-SNAPSHOT/usuarios"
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
						<a href="/eventos-uy-0.0.1-SNAPSHOT/listarEventos?action=ConsultaEdicion"
							>Consulta de Edición de Evento</a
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
							<a href="/eventos-uy-0.0.1-SNAPSHOT/listarEventos?action=AltaEdicion"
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
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="./listarEventos?organizador=<%=usr.getNickname()%>&action=FinalizarEvento"
								>Finalizar Evento</a
							>
						</li>
					<% }  else if (esAsistente) {%>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="/eventos-uy-0.0.1-SNAPSHOT/alta-registro"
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
						<a href="/eventos-uy-0.0.1-SNAPSHOT/listarEventos?action=ConsultaPatrocinio"
							>Consulta de Patrocinio</a
						>
					</li>
					<% if (esOrganizador) { %>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="/eventos-uy-0.0.1-SNAPSHOT/altaInstitucion">Alta de Institución</a>
						</li>
						<li
							class="list-group-item list-group-item-action list-group-flush"
						>
							<a href="/eventos-uy-0.0.1-SNAPSHOT/listarEventos?action=AltaPatrocinio">Alta de Patrocinio</a>
						</li>
					<% } %>
				</ul>
			</div>
		</div>
	</div>
</div>
<!-- End Sidebar Template-->
