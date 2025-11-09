<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!doctype html>
<html>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="java.time.LocalDate"%>
<%@page import="publicar.DtUsuario"%>
<%@page import="publicar.DtAsistente"%>
<%@page import="publicar.DtOrganizador"%>
<%@page import="publicar.DtRegistro"%>
<%@page import="publicar.DtEdicion"%>

<head>
<% DtUsuario usuario = (DtUsuario) request.getAttribute("usuario"); %>
<% DtUsuario usr = (DtUsuario) session.getAttribute("usuario"); %>
<title>Eventos.uy - <%=usuario.getNombre()%></title>
<jsp:include page="/WEB-INF/template/head.jsp"></jsp:include>
</head>

<body>
	<jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>


	<div class="container-fluid">
		<div class="row">
			<jsp:include page="/WEB-INF/template/sidebar.jsp"></jsp:include>

			<div class="col-md-10 mt-3">
				<div class="d-flex align-items-center flex-wrap">
					<!-- Profile Image -->
					<div class="me-4">
						<img
						  src="${pageContext.request.contextPath}/images/<%= usuario.getImage() %>"
						  class="img-fluid rounded-start"
						  alt=""
						  style="width: 300px; height: 150px"
						/>

					</div>

					<!-- Profile Info -->
					<div>
						<h2><%=usuario.getNombre()%></h2>
						<p class="email"><%=usuario.getEmail()%></p>
					</div>
				</div>

				<!-- Pestañas -->
				<ul class="nav nav-tabs mt-4" id="profileTabs" role="tablist">
					<li class="nav-item" role="presentation">
						<button class="nav-link active" id="profile-tab"
							data-bs-toggle="tab" data-bs-target="#profile" type="button"
							role="tab" aria-controls="profile" aria-selected="true">
							Perfil</button>
					</li>
					<% if (usuario instanceof DtAsistente && usr != null && usr.getNickname().equals(usuario.getNickname())) { %>
						<li class="nav-item" role="presentation">
							<button class="nav-link" id="reservas-tab" data-bs-toggle="tab" data-bs-target="#reservas"
								type="button" role="tab" aria-controls="reservas" aria-selected="false">
								Registros</button>
						</li>
					<% } else if (usuario instanceof DtOrganizador) { %>
						<li class="nav-item" role="presentation">
							<button class="nav-link" id="ediciones-tab" data-bs-toggle="tab" data-bs-target="#ediciones"
								type="button" role="tab" aria-controls="ediciones" aria-selected="false">
								Ediciones</button>
						</li>
					<% } %>
					<% if (usr != null && usr.getNickname().equals(usuario.getNickname())) { %>
						<li class="nav-item" role="presentation">
							<button class="nav-link" id="edit-tab" data-bs-toggle="tab" data-bs-target="#edit" type="button"
								role="tab" aria-controls="edit" aria-selected="false">
								Editar Perfil</button>
						</li>
					<% } %>
				</ul>

				<div class="tab-content mt-3" id="profileTabsContent">

					<!-- Perfil -->
					<div class="tab-pane fade show active" id="profile" role="tabpanel"
						aria-labelledby="profile-tab">
						<p>
							<strong>Nickname: </strong><%=usuario.getNickname()%>
						</p>
						<p>
							<strong>Correo Electrónico: </strong><%=usuario.getEmail()%>
						</p>
						<!-- Campos de Asistente -->
						<% if (usuario instanceof DtAsistente) { %>
							<div class="d-flex align-items-center">
								<p>
									<strong>Apellido: </strong><%=((DtAsistente) usuario).getApellido()%>
								</p>
							</div>
							<div class="d-flex align-items-center">
								<p>
									<strong>Fecha de Nacimiento: </strong><%=((DtAsistente) usuario).getFechaNacimiento()%>
								</p>
							</div>
							<div class="d-flex align-items-center">
								<p>
									<strong>Institución: </strong>
									<%= ((DtAsistente) usuario).getInstitucion() != null ? ((DtAsistente) usuario).getInstitucion() : "No tiene" %>
								</p>
							</div>
						<!-- Campos de Organizador -->
						<% } else if (usuario instanceof DtOrganizador) { %>
							<div class="d-flex align-items-center">
								<p>
									<strong>Descripción: </strong><%=((DtOrganizador) usuario).getDescripcion()%>
								</p>
							</div>
							<div class="d-flex align-items-center">
								<p>
									<strong>Sitio Web: </strong><%=((DtOrganizador) usuario).getLink()%>
								</p>
							</div>
						<% } %>
					</div>

					<!-- Reservas/Registros -->
					<% if (usuario instanceof DtAsistente && usr != null && usr.getNickname().equals(usuario.getNickname())) { %>
					<div class="tab-pane fade" id="reservas" role="tabpanel" aria-labelledby="reservas-tab">
						<div class="row">
							<div class="col-12">
								<% Map<DtRegistro, DtEdicion> reservas = (Map<DtRegistro, DtEdicion>) request.getAttribute("reservas");
								for (Map.Entry<DtRegistro, DtEdicion> entry : reservas.entrySet()) {
									DtRegistro reg = entry.getKey();
									DtEdicion edi = entry.getValue(); %>
									<div class="d-flex align-items-center mb-3">
										<img src="resources/img/<%=edi.getImage()%>" class="img-fluid" alt="" style="width: 150px; height: auto" />
										<div class="ms-3">
											<a href="consultaRegistro?edicion=<%=edi.getNombre()%>" class="btn btn-link p-0">
												<%= edi.getNombre() %>
											</a>
											<p class="mb-0"><%= reg.getTipoRegistro() %>, costo <%= reg.getCosto() %></p>
										</div>
									</div>
								<% } if (reservas.isEmpty()) { %>
									<p>No tienes registros.</p>
								<% } %>
							</div>
						</div>
					</div>
					<% } %>

					<!-- Ediciones -->
					<% if (usuario instanceof DtOrganizador) { %>
					<div class="tab-pane fade" id="ediciones" role="tabpanel" aria-labelledby="ediciones-tab">
						<div class="row">
							<div class="col-12">
								<% List<DtEdicion> ediciones = (List<DtEdicion>) request.getAttribute("ediciones"); %>
								<% for (DtEdicion edicion : ediciones) { %>
									<% if (usr != null && usuario.getNickname().equals(usr.getNickname())) { %>
										<div class="d-flex align-items-center mb-3">
											<img src="${pageContext.request.contextPath}/images/<%= edicion.getImage() %>"
  												class="img-fluid rounded-start"
				  								alt=""
				  								style="width: 300px; height: 150px"
											/>
											<a href="/eventos-uy-0.0.1-SNAPSHOT/consulta-edicion?nombre_edicion=<%=edicion.getNombre() %>"  class="btn btn-link ms-3"> <%= edicion.getNombre() %> </a>
											<span class="text-muted">(<%= edicion.getEstado() %>)</span>
										</div>
									<% } else if (edicion.getEstado().name().equalsIgnoreCase("Aceptada")) { %>
										<div class="d-flex align-items-center mb-3">
											<img src="resources/img/<%=edicion.getImage()%>" class="img-fluid" alt="" style="width: 150px; height: auto" />
											<a href="/eventos-uy-0.0.1-SNAPSHOT/consulta-edicion?nombre_edicion=<%=edicion.getNombre() %>" class="btn btn-link ms-3"> <%= edicion.getNombre() %> </a>
										</div>
									<% } %>
								<% } if (ediciones.isEmpty()) { %>
									<p>No dispone de ediciones.</p>
								<% } %>
							</div>
						</div>
					</div>
					<% } %>

					<!-- Editar Perfil -->
					<% if (usr != null && usr.getNickname().equals(usuario.getNickname())) { %>
					<div class="tab-pane fade" id="edit" role="tabpanel" aria-labelledby="edit-tab">
					<form id="editProfileForm" method="POST" action="perfil">
						<div class="mb-3">
							<label for="imagen" class="form-label">Imagen</label>
							<input class="form-control mb-2" type="file" id="imagen" accept="image/*"/>
							<div>
								<button type="button" class="btn btn-danger">Borrar Imagen</button>
							</div>
						</div>

						<div class="mb-3">
							<label for="nombre" class="form-label">Nombre</label>
							<input type="text" class="form-control" id="nombre" name="nombre" value= "<%= usuario.getNombre() %>" required>
						</div>
						
						<%if (usuario instanceof DtAsistente) {
						%>
						<div class="mb-3">
							<label for="apellido" class="form-label">Apellido</label>
							<input type="text" class="form-control" id="apellido" name="apellido" value="<%=((DtAsistente) usuario).getApellido() %>" required />
						</div>
						<div class="mb-3">
							<label for="fechaNacimiento" class="form-label">Fecha de Nacimiento</label>
							<input type="date" class="form-control" id="fechaNacimiento" name="fechaNacimiento" value="<%= ((DtAsistente) usuario).getFechaNacimiento() %>" required>
						</div>
						
						<%} else {%>
						
						<div class="mb-3">
							<label for="descripcion" class="form-label">Descripción</label>
							<input type="text" class="form-control" id="descripcion" name="descripcion" value= "<%= ((DtOrganizador) usuario).getDescripcion() %>" required>
						</div>
						<div class="mb-3">
							<label for="link" class="form-label">Link</label>
							<input type="text" class="form-control" id="link" name="link" value="<%= ((DtOrganizador) usuario).getLink() %>">
						</div>
					
						<%} %>
						<div class="mb-3">
							<label for="password" class="form-label">Nueva Contraseña</label>
							<input type="password" class="form-control" id="password" name="password" placeholder="">
						</div>
						
						<div class="mb-3">
							<label for="confirmarPassword" class="form-label">Confirmar Contraseña</label>
							<input type="password" class="form-control" id="confirmarPassword" placeholder="">
						</div>

						<button type="submit" class="btn btn-primary">Guardar Cambios</button>
						<button type="reset" class="btn btn-secondary">Cancelar</button>
					</form>
					</div>
					<% } %>
				</div>

			</div>
		</div>
	</div>

	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
	
	Copy

	<script>
	  document.addEventListener('DOMContentLoaded', function() {
		document.getElementById('editProfileForm').addEventListener('submit', function(e) {
		  const password = document.getElementById('password').value;
		  const confirmPassword = document.getElementById('confirmarPassword').value;

		  if (password !== confirmPassword) {
			e.preventDefault();
			alert('Las contrase�as no coinciden. Por favor, verifica.');
		  }
		});
	  });
	</script>

	
	
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
	</script>
</body>

</html>