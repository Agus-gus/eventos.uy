<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.eventosuy.model.EstadoSesion"%>
<%@ page import="com.eventosuy.model.datatypes.DTUsuario"%>
<%@ page import="java.util.List"%>
<!doctype html>
<html>

<head>
<title>Eventos.uy - Consulta de Usuario</title>
<jsp:include page="/WEB-INF/template/head.jsp"></jsp:include>
</head>

<body>
    <jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>

	<div class="container-fluid">
		<div class="row">
			<jsp:include page="/WEB-INF/template/sidebar.jsp"></jsp:include>

			<div class="col-md-8">
				<div class="card mb-4 mt-4">
					<div class="card-body pb-0">
                        <h5 class="card-title mb-3">Usuarios</h5>
                    </div>
					<ul class="list-group list-group-flush">
                    <% List<DTUsuario> usuarios = (List<DTUsuario>) request.getAttribute("usuarios");
                        for (DTUsuario usuario : usuarios) { %>
                            <li class="list-group-item">
                                <div class="row align-items-center">
                                    <div class="col-md-3 text-center">
                                        <img 
                                            src="resources/img/<%=usuario.getImage()%>"
                                            style="width: 200px; height: 200px"
                                            class="me-3"
                                            onerror="this.src='resources/img/placeholder.jpg';"
                                        />
                                    </div>
                                    <div class="col-md-8">
                                        <p class="card-text"> <%=usuario.getNombre()%> </p>
                                        <a class="nickname" href="perfil?nickname=<%=usuario.getNickname()%>"> <%=usuario.getNickname()%> </a>
                                        <p class=" email"> <%=usuario.getEmail()%> </p>
                                    </div>
                                </div>
                            </li>
                        <% } %>
					</ul>
				</div>
			</div>


		</div>
	</div>

	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
	<script src="js/bootstrap.bundle.min.js"></script>
</body>
</html>