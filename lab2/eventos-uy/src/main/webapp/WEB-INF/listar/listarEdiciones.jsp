<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="publicar.DtEdicion"%>
<%@page import="publicar.DtUsuario"%>
<%@ page import="java.time.LocalDate"%>
<%@ page import="java.util.List"%>
<!doctype html>
<html lang="es">
<head>
	<jsp:include page="/WEB-INF/template/head.jsp" />
</head>

<body>
	<jsp:include page="/WEB-INF/template/header.jsp" />

	<div class="container-fluid">
		<div class="row">
			<jsp:include page="/WEB-INF/template/sidebar.jsp" />
			<%
				List<DtEdicion> ediciones = (List<DtEdicion>) request.getAttribute("ediciones");
				String action = (String) request.getAttribute("action");
				DtUsuario usuario = (DtUsuario) session.getAttribute("usuario");
			%>

			<div class="col-md-8 listings-container">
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
				<%
				if (ediciones != null) {
					for (DtEdicion edicion : ediciones) {
				
				if (!action.equals("AltaPatrocinio")){ %>
				<div class="flight-info card mb-3">
					<div class="row g-0">
						<div class="col-md-3">
							<img src=<%="resources/img/" + edicion.getImage()%>
								class="img-fluid rounded-start" alt=""
								onerror="this.src='resources/img/placeholderEdicion.jpeg';"
								style="width: 300px; height: 150px" />
						</div>
						<div class="col-md-8">
							<div class="card-body">
								<%
								if (action.equals("ConsultaTipoRegistro")){ 
								%>
								<form action="listarTiposRegistro" method="GET">
									<input type="hidden" name="edicion"
										value="<%=edicion.getNombre()%>">
									<input type="hidden" name="action"
										value="ConsultaTipoRegistro">
									<button type="submit" class="btn btn-link"
										style="text-align: left; padding-left: 0px;"><%=edicion.getNombre()%></button>
								</form>
								<%
								} else if(action.equals("AltaTipoRegistro")) {
								%>
								<form action="altaTipoRegistro" method="GET">
									<input type="hidden" name="edicion"
										value="<%=edicion.getNombre()%>">
									<button type="submit" class="btn btn-link"
										style="text-align: left; padding-left: 0px;"><%=edicion.getNombre()%></button>
								</form>
								<%
								} else if(action.equals("ConsultaEdicion")) {
								%>
								<form action="consulta-edicion" method="GET">
									<input 
										type="hidden" 
										name="nombre_edicion" 
										value="<%=edicion.getNombre()%>"
									>
									<button 
										type="submit" 
										class="btn btn-link" 
										style="text-align: left; padding-left: 0px;"
									>
										<%=edicion.getNombre()%>
									</button>
								</form>
								<%
								} else if(action.equals("ConsultarRegistro")){
								%>
								<form action="listarRegistro" method="GET">
									<input 
										type="hidden" 
										name="nombre_edicion" 
										value="<%=edicion.getNombre()%>"
									>
									<button 
										type="submit" 
										class="btn btn-link" 
										style="text-align: left; padding-left: 0px;"
									>
										<%=edicion.getNombre()%>
									</button>
								</form>
								<%
								} else if(action.equals("ConsultaPatrocinio")) {
								%>
								<form action="consultaPatrocinio" method="GET">
									<input type="hidden" name="edicion"
										value="<%=edicion.getNombre()%>">
									<button type="submit" class="btn btn-link"
										style="text-align: left; padding-left: 0px;"><%=edicion.getNombre()%></button>
								</form>
								<%
								} 
								%>
				<%	} else if(action.equals("AltaPatrocinio")&&edicion.getEstado().equals("Aceptada")&&edicion.getFechaFin()!=null && !edicion.getFechaFin().isEmpty() && java.time.LocalDate.parse(edicion.getFechaFin()).isAfter(java.time.LocalDate.now())){ %>
				<div class="flight-info card mb-3">
					<div class="row g-0">
						<div class="col-md-3">
							<img src=<%="resources/img/" + edicion.getImage()%>
								class="img-fluid rounded-start" alt=""
								onerror="this.src='resources/img/placeholderEdicion.jpeg';"
								style="width: 300px; height: 150px" />
						</div>
						<div class="col-md-8">
							<div class="card-body">

					<form action="altaPatrocinio" method="GET">
						<input type="hidden" name="edicion"
							value="<%=edicion.getNombre()%>">
						<button type="submit" class="btn btn-link"
							style="text-align: left; padding-left: 0px;"><%=edicion.getNombre()%></button>
					</form>
				<%	} %>
				
							</div>
						</div>
					</div>
				</div>
				<%
				}
				}
				%>
			</div>
		</div>
		<jsp:include page="/WEB-INF/template/footer.jsp" />
	</div>

	<script>
            function errorFunction(error){
                alert(error);
            }
    
            // Check if there is an error message and display it
            <%
              var errorMessage = request.getAttribute("error");
			  if (errorMessage != null) {
			%>
                errorFunction("<%=errorMessage%>");
			<%
			  }
			%>
	</script>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
		
	</script>
</body>
</html>
