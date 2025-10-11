<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.eventosuy.model.datatypes.DTEdicion"%>
<%@page import="com.eventosuy.model.datatypes.DTAsistente"%>
<%@page import="com.eventosuy.model.datatypes.DTUsuario"%>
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
				DTUsuario user = (DTUsuario) session.getAttribute("usuario");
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
				if(user instanceof DTAsistente){
					List<DTEdicion> ediciones_edi = (List<DTEdicion>) request.getAttribute("regsitros_edi");
					if (ediciones_edi != null) {
						for (DTEdicion edicion : ediciones_edi) {
				%>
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
								<form action="consultaRegistro" method="GET">
									<input type="hidden" name="edicion"
										value="<%=edicion.getNombre()%>">
									<button type="submit" class="btn btn-link"
										style="text-align: left; padding-left: 0px;"><%=edicion.getNombre()%></button>
								</form>
							</div>
						</div>
					</div>
				</div>
				<%
						}
					}
				} else{
					List<DTAsistente> ediciones_asi = (List<DTAsistente>) request.getAttribute("registros_asi");
					String edicion = request.getParameter("nombre_edicion"); 
					if(ediciones_asi != null){
						for(DTAsistente asistente : ediciones_asi){
				%>
				<div class="flight-info card mb-3">
					<div class="row g-0">
						<div class="col-md-3">
							<img src=<%="resources/img/" + asistente.getImage()%>
								class="img-fluid rounded-start" alt=""
								onerror="this.src='resources/img/placeholderEdicion.jpeg';"
								style="width: 300px; height: 150px" />
						</div>
						<div class="col-md-8">
							<div class="card-body">
								<form action="consultaRegistro" method="GET">
									<input type="hidden" name="asistente"
										value="<%=asistente.getNickname()%>">
									<input type="hidden" name="edicion"
										value="<%=edicion %>">
									<button type="submit" class="btn btn-link"
										style="text-align: left; padding-left: 0px;"><%=asistente.getNickname()%></button>
								</form>
							</div>
						</div>
					</div>
				</div>
				<%
						}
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