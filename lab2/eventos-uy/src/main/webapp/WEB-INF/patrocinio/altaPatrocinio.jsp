<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.eventosuy.model.datatypes.DTUsuario"%>
<%@page import="com.eventosuy.model.datatypes.DTAsistente"%>
<%@page import="com.eventosuy.model.datatypes.DTOrganizador"%>
<%@page import="com.eventosuy.model.datatypes.DTEvento"%>
<%@page import="com.eventosuy.model.datatypes.DTEdicion"%>
<%@page import="com.eventosuy.model.datatypes.DTPatrocinio"%>
<%@ page import="java.util.List"%>
<!doctype html>
<html>

<head>
    <title>Eventos.uy - Alta de Patrocinio</title>
    <jsp:include page="/WEB-INF/template/head.jsp"></jsp:include>
</head>

<body>
    <jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>

    <div class="container-fluid">
        <div class="row">
            <jsp:include page="/WEB-INF/template/sidebar.jsp"></jsp:include>

            <div class="col-md-8 mt-4">
                <h3>Alta de Patrocinio</h3>
                <!-- Para preservar datos en caso de que haya un error del 20% -->
                 <% DTPatrocinio patrocinio = (DTPatrocinio) request.getAttribute("patrocinio"); %>

                <!-- Mensajes de éxito o error -->
                <% if (request.getAttribute("exito") != null) { %>
                    <div class="alert alert-success">
                        <%= request.getAttribute("exito") %>
                    </div>
                    <script>
                        setTimeout(function () { window.location.href = "home";}, 3000); // redirige al home en 3 segundos
                    </script>
                <% } %>
                <% if (request.getAttribute("error") != null) { %>
                    <div class="alert alert-danger">
                        <%= request.getAttribute("error") %>
                    </div>
                <% } %>

                <% DTEvento evento = (DTEvento) request.getAttribute("evento"); %>
                <% DTEdicion edicion = (DTEdicion) request.getAttribute("edicion"); %>
                <% List<String> instituciones = (List<String>) request.getAttribute("instituciones"); %>
                <form action="altaPatrocinio" method="POST">
                    <input type="hidden" name="edicion" value="<%= edicion.getNombre() %>">
                    <!-- Dropdowns -->
                    <div class="mb-3">
                        <label for="institucion" class="form-label">Institución</label>
                        <select class="form-select" id="institucion" name="institucion" required>
                            <option value="" selected disabled>--- Seleccionar Institucion ---</option>
                            <% for (String inst : instituciones) { %>
                                <option value="<%= inst %>" <%= patrocinio != null && inst.equals(patrocinio.getInstitucion()) ? "selected" : "" %>>
                                <%= inst %>
                                </option>
                            <% } %>
                        </select>
                    </div>

                    
                    <div class="mb-3">
                        <label for="tipoRegistro" class="form-label">Tipo de Registro</label>
                        <select class="form-select" id="tipoRegistro" name="tipoRegistro" required>
                            <option value="" selected disabled>--- Seleccionar Tipo de Registro ---</option>
                            <% for (String tipo : edicion.getTiposRegistro()) { %>
                                <option value="<%= tipo %>" <%= patrocinio != null && tipo.equals(patrocinio.getTipoRegistro()) ? "selected" : "" %>>
                                <%= tipo %>
                                </option>
                            <% } %>
                        </select>
                    </div>

                    <!-- Text Inputs -->
                    <div class="mb-3">
                        <label for="cantidad" class="form-label">Cantidad de Registros</label>
                        <input type="number" class="form-control" id="cantidad" name="cantidadRegistros" placeholder="Ej: 100" required>
                    </div>

                    <div class="mb-3">
                        <label for="monto" class="form-label">Monto</label>
                        <input type="number" class="form-control" id="monto" name="monto" placeholder="Ej: 50000" required>
                    </div>

                    <!-- Botones Nivel de Patrocinio -->
                    <div class="mb-3">
                        <label class="form-label">Nivel de Patrocinio</label>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="nivelPatrocinio" id="bronce" value="Bronce"
                            <%= patrocinio != null && patrocinio.getNivelPatrocinio().name().equals("Bronce") ? "checked" : "" %> required>
                            <label class="form-check-label" for="bronce">Bronce</label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="nivelPatrocinio" id="plata" value="Plata"
                            <%= patrocinio != null && patrocinio.getNivelPatrocinio().name().equals("Plata") ? "checked" : "" %>>
                            <label class="form-check-label" for="plata">Plata</label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="nivelPatrocinio" id="oro" value="Oro"
                            <%= patrocinio != null && patrocinio.getNivelPatrocinio().name().equals("Oro") ? "checked" : "" %> required>
                            <label class="form-check-label" for="oro">Oro</label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="nivelPatrocinio" id="platino" value="Platino"
                            <%= patrocinio != null && patrocinio.getNivelPatrocinio().name().equals("Platino") ? "checked" : "" %>>
                            <label class="form-check-label" for="platino">Platino</label>
                        </div>
                    </div>

                    <!-- Código y Fecha -->
                    <div class="mb-3">
                        <label for="codigo" class="form-label">Código de Patrocinio</label>
                        <input type="text" class="form-control" id="codigo" name="codigo"
                        value="<%= patrocinio != null ? patrocinio.getCodigo() : "" %>"
                        placeholder="Ej: CODIGO300" required>

                    </div>

                    <div class="mb-3">
                        <label for="fechaAlta" class="form-label">Fecha de Alta</label>
                        <input type="date" class="form-control" id="fechaAlta" name="fechaAlta"
                        value="<%= patrocinio != null ? patrocinio.getFechaAlta() : "" %>" required>
                    </div>

                    <!-- Buttons -->
                    <div class="d-flex justify-content-end gap-2">
                        <button type="submit" class="btn btn-primary">Aceptar</button>
                        <button type="reset" class="btn btn-secondary">Cancelar</button>
                    </div>

                </form>
            </div>

        </div>
    </div>

    <jsp:include page="/WEB-INF/template/footer.jsp" />
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>