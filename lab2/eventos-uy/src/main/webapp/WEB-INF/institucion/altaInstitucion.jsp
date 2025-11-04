<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!doctype html>
<html>

<head>
<title>Eventos.uy - Alta de Institucion</title>
<jsp:include page="/WEB-INF/template/head.jsp" />
</head>

<body>
	<jsp:include page="/WEB-INF/template/header.jsp" />

	<div class="container-fluid">
		<div class="row">
			<jsp:include page="/WEB-INF/template/sidebar.jsp" />

			<div class="col-md-8">
				<%
				String error = (String) session.getAttribute("error");
				if (error != null) {
				%>
				<div>
					<h5 class="text-center" style="color: #dc3545;"><%=error%></h5>
				</div>
				<%
					session.setAttribute("error", null);
				}
				%>
			
				<div class="card mb-3 mt-3">
					<div class="card-body">
						<h5 class="card-title mb-3">Nueva Institución</h5>
						<form id="altaInstitucionForm" action="/eventos-uy-0.0.1-SNAPSHOT/altaInstitucion" method="POST">
							<div class="mb-3">
								<label for="nombre" class="form-label">Nombre <span
									class="text-danger">*</span>
								</label> <input type="text" class="form-control" id="nombre" name="nombre"
									value="${nombre != null ? nombre : ''}" placeholder="Nombre de la institucion en la plataforma"
									required />
								<div id="nombreError" class="text-danger mt-1"
									style="display: none;">Ya existe una institución con este
									nombre</div>
							</div>

							<div class="mb-3">
								<label for="descripcion" class="form-label">Descripción
									<span class="text-danger">*</span>
								</label>
								<textarea class="form-control" id="descripcion" name="descripcion" rows="4"
									 placeholder="Descripción de la institución" required>${descripcion != null ? descripcion : ''}</textarea>
							</div>

							<div class="mb-3">
								<label for="link" class="form-label">Sitio Web <span
									class="text-danger">*</span>
								</label>
								<textarea class="form-control" id="link" name="link" rows="4"
									placeholder="Link de la institucion" required>${link != null ? link : ''}</textarea>
							</div>

							<div class="mb-3">
								<label for="image" class="form-label">Logo (opcional)</label> <input
									class="form-control" type="file" id="image" accept="image/*" />
								<div class="form-text">Formatos soportados: JPG, PNG, GIF.
									Tamano maximo: 5MB</div>
							</div>

							<div class="d-flex justify-content-end gap-2">
								<a href="/eventos-uy-0.0.1-SNAPSHOT/home" type="reset"
									class="btn btn-outline-secondary"> Cancelar </a>
								<button type="submit" class="btn btn-primary" id="guardarBtn">
									Guardar Institución</button>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>

    <jsp:include page="/WEB-INF/template/footer.jsp" />
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
	</script>
</body>
</html>