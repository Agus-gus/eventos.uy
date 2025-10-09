<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.eventosuy.model.datatypes.DTTipoRegistro"%>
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
				DTTipoRegistro tipoRegistro = (DTTipoRegistro) request.getAttribute("tipoRegistro");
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
				if (tipoRegistro != null){
				%>
				<div class="flight-info card mb-3">
					<div class="row g-0">
						<div class="col-md-8">
							<div class="card-body">
								<h5 class="card-title"> <%=tipoRegistro.getNombre()%> </h5>
								<p class="card-text"><strong>Descripcion:</strong><br> <%=tipoRegistro.getDescripcion() %></p>
								<p class="card-text"><Strong>Costo:$</Strong> <%=tipoRegistro.getCosto() %><br>
								<Strong>Cupos:</Strong> <%=tipoRegistro.getCupos()%> <br> </p>
							</div>
						</div>
					</div>
				</div>
				<%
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