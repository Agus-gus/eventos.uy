<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.eventosuy.controllers.EstadoSesion"%>
<%@ page import="publicar.DtUsuario"%>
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
                    <% List<DtUsuario> usuarios = (List<DtUsuario>) request.getAttribute("usuarios");
                        for (DtUsuario usuario : usuarios) { %>
                            <li class="list-group-item">
                                <div class="row align-items-center">
                                    <div class="col-md-3 text-center">
                                        <img
										  src="${pageContext.request.contextPath}/images/<%= usuario.getImage() %>"
										  class="img-fluid rounded-start"
										  alt=""
										  style="width: 300px; height: 150px"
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