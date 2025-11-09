<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="publicar.DtEvento"%>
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
				List<DtEvento> eventos = (List<DtEvento>) request.getAttribute("eventos");
			%>

			<div class="col-md-8 listings-container mt-3">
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
				if (eventos != null) {
					for (DtEvento evento : eventos) {
						//if (evento.getEdiciones().size() != 0) {
							if (!evento.isFinalizado()){
				%>
				<div class="flight-info card mb-3">
					<div class="row g-0">
						<div class="col-md-3">
							<img 
								src="<%="resources/img/" + evento.getImage()%>"
								class="img-fluid rounded-start" alt=""
								onerror="this.src='resources/img/placeholder.jpg';"
								style="width: 300px; height: 150px" />
						</div>
						<div class="col-md-8">
							<div class="card-body">
								<h5 class="card-title">
									<%=evento.getNombre()%>
								</h5>
								<p class="card-text">
									<%=evento.getDescripcion()%>
								</p>
								<form action="<%=request.getContextPath()%>/consultaEvento" method="GET">
									<input type="hidden" name="evento"
										value="<%=evento.getNombre()%>">
									<button type="submit" class="btn btn-primary">
										Leer más
									</button>
								</form>
							</div>
						</div>
					</div>
				</div>
				<%
						//}
					}}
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
