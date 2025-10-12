<!doctype html>
<html>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="java.time.LocalDate"%>
<%@page import="logica.datatypes.DTUsuario"%>
<%@page import="logica.datatypes.DTAsistente"%>
<%@page import="logica.datatypes.DTOrganizador"%>
<%@page import="logica.datatypes.DTRegistro"%>
<%@page import="logica.datatypes.DTEdicion"%>

<head>
<% DTUsuario usuario = (DTUsuario) request.getAttribute("usuario"); %>
<% DTUsuario usr = (DTUsuario) session.getAttribute("usuario"); %>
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
						<img src="resources/img/<%=usuario.getImage()%>" alt="Profile Image"
							class="profile-img" style="width: 150px; height: auto" />
					</div>

					<!-- Profile Info -->
					<div>
						<h2><%=usuario.getNombre()%></h2>
						<p class="email"><%=usuario.getEmail()%></p>
					</div>
				</div>

				<!-- PestaÃ±as -->
				<ul class="nav nav-tabs mt-4" id="profileTabs" role="tablist">
					<li class="nav-item" role="presentation">
						<button class="nav-link active" id="profile-tab"
							data-bs-toggle="tab" data-bs-target="#profile" type="button"
							role="tab" aria-controls="profile" aria-selected="true">
							Perfil</button>
					</li>
					<% if (usuario instanceof DTAsistente && usr != null && usr.getNickname().equals(usuario.getNickname())) { %>
						<li class="nav-item" role="presentation">
							<button class="nav-link" id="reservas-tab" data-bs-toggle="tab" data-bs-target="#reservas"
								type="button" role="tab" aria-controls="reservas" aria-selected="false">
								Registros</button>
						</li>
					<% } else if (usuario instanceof DTOrganizador) { %>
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
							<strong>Correo Electronico: </strong><%=usuario.getEmail()%>
						</p>
						<!-- Campos de Asistente -->
						<% if (usuario instanceof DTAsistente) { %>
							<div class="d-flex align-items-center">
								<p>
									<strong>Apellido: </strong><%=((DTAsistente) usuario).getApellido()%>
								</p>
							</div>
							<div class="d-flex align-items-center">
								<p>
									<strong>Fecha de Nacimiento: </strong><%=((DTAsistente) usuario).getFechaNacimiento()%>
								</p>
							</div>
							<div class="d-flex align-items-center">
								<p>
									<strong>Institucion: </strong>
									<%= ((DTAsistente) usuario).getInstitucion() != null ? ((DTAsistente) usuario).getInstitucion() : "No tiene" %>
								</p>
							</div>
						<!-- Campos de Organizador -->
						<% } else if (usuario instanceof DTOrganizador) { %>
							<div class="d-flex align-items-center">
								<p>
									<strong>Descripcion: </strong><%=((DTOrganizador) usuario).getDescripcion()%>
								</p>
							</div>
							<div class="d-flex align-items-center">
								<p>
									<strong>Sitio Web: </strong><%=((DTOrganizador) usuario).getLink()%>
								</p>
							</div>
						<% } %>
					</div>

					<!-- Reservas/Registros -->
					<% if (usuario instanceof DTAsistente && usr != null && usr.getNickname().equals(usuario.getNickname())) { %>
					<div class="tab-pane fade" id="reservas" role="tabpanel" aria-labelledby="reservas-tab">
						<div class="row">
							<div class="col-12">
								<% Map<DTRegistro, DTEdicion> reservas = (Map<DTRegistro, DTEdicion>) request.getAttribute("reservas");
								for (Map.Entry<DTRegistro, DTEdicion> entry : reservas.entrySet()) {
									DTRegistro reg = entry.getKey();
									DTEdicion edi = entry.getValue(); %>
									<div class="d-flex align-items-center mb-3">
										<img src="resources/img/<%=edi.getImage()%>" class="img-fluid" alt="" style="width: 150px; height: auto" />
										<div class="ms-3">
											<a href="consultaTipoRegistro?edicion=<%=edi.getNombre()%>&tipoRegistro=<%=reg.getTipoRegistro()%>" class="btn btn-link p-0">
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
					<% if (usuario instanceof DTOrganizador) { %>
					<div class="tab-pane fade" id="ediciones" role="tabpanel" aria-labelledby="ediciones-tab">
						<div class="row">
							<div class="col-12">
								<% List<DTEdicion> ediciones = (List<DTEdicion>) request.getAttribute("ediciones"); %>
								<% for (DTEdicion edicion : ediciones) { %>
									<% if (usr != null && usuario.getNickname().equals(usr.getNickname())) { %>
										<div class="d-flex align-items-center mb-3">
											<img src="resources/img/<%=edicion.getImage()%>" class="img-fluid" alt="" style="width: 150px; height: auto" />
											<a href="/eventos-uy/consulta-edicion?nombre_edicion=<%=edicion.getNombre() %>"  class="btn btn-link ms-3"> <%= edicion.getNombre() %> </a>
											<span class="text-muted">(<%= edicion.getEstado() %>)</span>
										</div>
									<% } else if (edicion.getEstado().equals("Aceptada")) { %>
										<div class="d-flex align-items-center mb-3">
											<img src="resources/img/<%=edicion.getImage()%>" class="img-fluid" alt="" style="width: 150px; height: auto" />
											<a href="/eventos-uy/consulta-edicion?nombre_edicion=<%=edicion.getNombre() %>" class="btn btn-link ms-3"> <%= edicion.getNombre() %> </a>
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
							<label for="nickname" class="form-label">Nickname</label>
							<input type="text" class="form-control" id="nickname" name="nickname" value= "<%= usuario.getNickname() %>" readonly required disabled>
						</div>

						<div class="mb-3">
							<label for="nombre" class="form-label">Nombre</label>
							<input type="text" class="form-control" id="nombre" name="nombre" value= "<%= usuario.getNombre() %>" required>
						</div>
						
						<%if (usuario instanceof DTAsistente) {
						%>
						<div class="mb-3">
							<label for="apellido" class="form-label">Apellido</label>
							<input type="text" class="form-control" id="apellido" name="apellido" value="<%=((DTAsistente) usuario).getApellido() %>" required />
						</div>
						<div class="mb-3">
							<label for="fechaNacimiento" class="form-label">Fecha de Nacimiento</label>
							<input type="date" class="form-control" id="fechaNacimiento" name="fechaNacimiento" value="<%= ((DTAsistente) usuario).getFechaNacimiento() %>" required>
						</div>
						
						<%} else {%>
						
						<div class="mb-3">
							<label for="descripcion" class="form-label">Descripcion</label>
							<input type="text" class="form-control" id="descripcion" name="descripcion" value= "<%= ((DTOrganizador) usuario).getDescripcion() %>" required>
						</div>
						<div class="mb-3">
							<label for="link" class="form-label">Link</label>
							<input type="text" class="form-control" id="link" name="link" value="<%= ((DTOrganizador) usuario).getLink() %>">
						</div>
					
						<%} %>
						<div class="mb-3">
							<label for="password" class="form-label">Nueva Contrasena</label>
							<input type="password" class="form-control" id="password" name="password" placeholder="">
						</div>
						
						<div class="mb-3">
							<label for="confirmarPassword" class="form-label">Confirmar Contrasena</label>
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
			alert('Las contraseñas no coinciden. Por favor, verifica.');
		  }
		});
	  });
	</script>

	
	
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
	</script>
</body>

</html>