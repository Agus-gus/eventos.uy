<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="publicar.DtTipoRegistro"%>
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
				List<DtTipoRegistro> tiposRegistro = (List<DtTipoRegistro>) request.getAttribute("tiposRegistro");
				String action = (String) request.getAttribute("action");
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
				if (tiposRegistro != null) {
					for (DtTipoRegistro tipoRegistro : tiposRegistro) {
				%>
				<div class="flight-info card mb-3">
					<div class="row g-0">
						<div class="col-md-8">
							<div class="card-body">
							<%
							if(action.equals("ConsultaTipoRegistro")){ 
							%>
								<form action="consultaTipoRegistro" method="GET">
									<input type="hidden" name="tipoRegistro"
										value="<%=tipoRegistro.getNombre()%>">
									<input type="hidden" name="edicion"
										value="<%=tipoRegistro.getEdicion()%>">
									<button type="submit" class="btn btn-link"
										style="text-align: left; padding-left: 0px;"><%=tipoRegistro.getNombre()%></button>
								</form>
							<%
							}
							%>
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