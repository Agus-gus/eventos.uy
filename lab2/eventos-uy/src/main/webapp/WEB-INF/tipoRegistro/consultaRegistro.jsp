<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.eventosuy.model.datatypes.DTRegistro"%>
<%@page import="com.eventosuy.model.datatypes.DTEdicion"%>

<!doctype html>
<html>
    <head>
        <jsp:include page="/WEB-INF/template/head.jsp" />
    </head>

    <body>
        <jsp:include page="/WEB-INF/template/header.jsp" />
        <div class="container-fluid">
            <div class="row">
                <jsp:include page="/WEB-INF/template/sidebar.jsp" />
                <%
                DTRegistro registro = (DTRegistro) request.getAttribute("registro");
                DTEdicion edicion = (DTEdicion) request.getAttribute("edicion");
                %>
                <div class="col-md-8">
                    <!-- Información del registro -->
                    <div class="card mb-3 mt-3">
                        <div class="card-body d-flex align-items-start">
                            <img src=<%="resources/img/" + edicion.getImage()%>
								class="img-fluid rounded-start" alt=""
								onerror="this.src='resources/img/placeholderEdicion.jpeg';"
								style="width: 300px; height: 150px" />
                            <div class="flex-grow-1">
                                <h5 class="card-title mb-3">
                                    <%=edicion.getNombre() %>
                                </h5>
                                <p class="card-text">
                                    <strong>Fecha de Registro:</strong>
                                    <%=registro.getFechaReg() %><br />
                                    <strong>Costo:</strong> <%=registro.getCosto() %><br />
                                    <%
                                    if (registro.getNombreInstitucion() == null){
                                    %>
                                    <strong>Patrocinador:</strong> No se utilizó
                                    codigo de patrocinio.<br />
                                    <strong>Código:</strong> No se utilizó
                                    codigo de patrocinio.<br />
                                    <%
                                    } else{
                                    %>
                                    <strong>Patrocinador:</strong> <%=registro.getNombreInstitucion() %><br />
                                    <strong>Código:</strong> <%=registro.getCodigo() %><br />
                                    <%
                                    }
                                    %>
                                    <strong>Tipo de Registro:</strong>
                                    <a href="consultaTipoRegistro?edicion=<%=edicion.getNombre()%>&tipoRegistro=<%=registro.getTipoRegistro()%>">
                                    <%=registro.getTipoRegistro()%></a
                                    ><br />
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Footer Template-->
        <footer class="footer text-center">
            <p>&copy; 2025 Eventos.uy - Todos los derechos reservados</p>
        </footer>
        <!-- End Footer Template-->
        <script src="js/bootstrap.bundle.min.js"></script>
    </body>
</html>