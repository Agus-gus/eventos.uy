<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.eventosuy.model.datatypes.DTEvento"%>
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
				List<DTEvento> eventos = (List<DTEvento>) request.getAttribute("eventos");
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
				if (eventos != null) {
					for (DTEvento evento : eventos) {
				%>
				<div class="flight-info card mb-3">
					<div class="row g-0">
						<div class="col-md-3">
							<img src=<%="resources/img/" + evento.getImage()%>
								class="img-fluid rounded-start" alt=""
								onerror="this.src='resources/img/placeholderEvento.jpeg';"
								style="width: 300px; height: 150px" />
						</div>
						<div class="col-md-8">
							<div class="card-body">
							<%
							if(action.equals("ConsultaTipoRegistro") || action.equals("ConsultaEdicion")){
							%>
								<form action="listarEdiciones" method="GET">
									<input type="hidden" name="evento"
										value="<%=evento.getNombre()%>">
									<input type="hidden" name="action"
										value="<%= action %>">
									<button type="submit" class="btn btn-link"
										style="text-align: left; padding-left: 0px;"><%=evento.getNombre()%></button>
								</form>
							<%
							} else if(action.equals("AltaEdicion")){
							%>
								<form action="alta-edicion" method="GET">
									<input type="hidden" name="evento"
										value="<%=evento.getNombre()%>">
									<button type="submit" class="btn btn-link"
										style="text-align: left; padding-left: 0px;"><%=evento.getNombre()%></button>
								</form>
							<%
							} else if (action.equals("AltaPatrocinio")){
							%>
								<form action="alta-patrocinio" method="GET">
									<input type="hidden" name="evento"
										value="<%=evento.getNombre()%>">
									<button type="submit" class="btn btn-link"
										style="text-align: left; padding-left: 0px;"><%=evento.getNombre()%></button>
								</form>
							<% } %>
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


