<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="publicar.DtEvento" %>
<%@ page import="publicar.DtEdicion" %>
<!doctype html>
<html>
    <head>
        <title>Eventos.uy - Registro</title>
        <jsp:include page="/WEB-INF/template/head.jsp"/>
    </head>

    <body>
    	<jsp:include page="/WEB-INF/template/header.jsp"/>
		<%
			String error = (String) request.getAttribute("error");
			String mensajeExito = (String) session.getAttribute("mensaje_exito");
			if (mensajeExito != null) {
				session.removeAttribute("mensaje_exito");
			}
		%>

		<%
			String evento_param = request.getParameter("evento");
			String edicion_param = request.getParameter("edicion");

			List<String> eventos = (List<String>) request.getAttribute("lista_eventos");
			List<String> ediciones = (List<String>) request.getAttribute("lista_ediciones");
			List<String> tiposRegistro = (List<String>) request.getAttribute("lista_tipos_registro");
		%>
        <div class="container-fluid">
            <div class="row">
            	<jsp:include page="/WEB-INF/template/sidebar.jsp"/>

                <div class="col-md-8">
                    <div class="card mb-3 mt-3">
                        <div class="card-body">
                            <h5 class="card-title mb-3">Registro a Edición</h5>
							<% if (error != null) { %>
							<div class="container-fluid">
								<div class="row">
									<div class="col-md-10 offset-md-2">
										<div class="alert alert-danger alert-dismissible fade show mt-3" role="alert">
											<strong>Error:</strong> <%= error %>
										</div>
									</div>
								</div>
							</div>
							<% } %>
                            <form
                            	id="form"
                            	method="POST"
                            	action="/eventos-uy-0.0.1-SNAPSHOT/alta-registro"
                            >
                                <div class="mb-3">
                                    <label for="evento" class="form-label"
                                        >Evento
                                        <span class="text-danger"
                                            >*</span
                                        ></label
                                    >
                                    <select
                                        class="form-select"
                                        id="evento"
                                        name="evento"
                                        required
                                    >
                                        <option selected disabled value="">
                                            Seleccione un evento
                                        </option>
                                    <%
                                    	if (eventos != null) {
											for (String evento : eventos) {
												boolean isSelected = evento_param != null && evento_param.equals(evento);
                                    %>
                                    	<option <%= isSelected ? "selected" : "" %>><%= evento %></option>
                                   	<% 
                                   			}
                                    	}
                                   	%>
                                    </select>
                                    <% if (evento_param != null) { %>
									<input type="hidden" name="evento" value="<%= evento_param %>" />
                                   	<% } %>
                                </div>
                                <div class="mb-3">
                                    <label for="edicion" class="form-label"
                                        >Edición
                                        <span class="text-danger"
                                            >*</span
                                        ></label
                                    >
                                    <select
                                        class="form-select"
                                        id="edicion"
                                        name="edicion"
                                        required
                                    >
                                        <option selected disabled value="">
                                            Seleccione una edición
                                        </option>
                                    <%
                                    	if (ediciones != null) {
											for (String edicion : ediciones) {
												boolean isSelected = edicion_param != null && edicion_param.equals(edicion);
                                    %>
                                    	<option <%= isSelected ? "selected" : "" %>><%= edicion %></option>
                                   	<% 
                                   			}
                                    	}
                                   	%>
                                    </select>
                                    <% if (edicion_param != null) { %>
									<input type="hidden" name="edicion" value="<%= edicion_param %>" />
                                   	<% } %>
                                </div>
                                <div class="mb-3">
                                    <label for="tipoRegistro" class="form-label"
                                        >Tipo de registro
                                        <span class="text-danger">*</span>
                                    </label>
                                    <select
                                        class="form-select"
                                        id="tipoRegistro"
                                        name="tipoRegistro"
                                        required
                                    >
                                        <option selected disabled value="">
                                            Seleccione un tipo
                                        </option>
                                    <%
                                    	if (tiposRegistro != null) {
											for (String tipo : tiposRegistro) {
                                    %>
                                    	<option><%= tipo %></option>
                                   	<% 
                                   			}
                                    	}
                                   	%>
                                    </select>
                                </div>
                                <div class="mb-3">
                                    <label for="precio" class="form-label"
                                        >Precio</label
                                    >
                                    <input
                                        type="text"
                                        class="form-control"
                                        id="precio"
                                        name="precio"
                                        value="$ -"
                                        disabled
                                    />
                                </div>
                                <div class="mb-3">
                                    <label class="form-label"
                                        >Forma de registro
                                        <span class="text-danger"
                                            >*</span
                                        ></label
                                    >
                                    <div class="form-check">
                                        <input
                                            class="form-check-input"
                                            type="radio"
                                            name="formaRegistro"
                                            id="general"
                                            value="general"
                                            checked
                                            required
                                        />
                                        <label
                                            class="form-check-label"
                                            for="general"
                                            >General</label
                                        >
                                    </div>
                                    <div class="form-check">
                                        <input
                                            class="form-check-input"
                                            type="radio"
                                            name="formaRegistro"
                                            id="patrocinio"
                                            value="patrocinio"
                                        />
                                        <label
                                            class="form-check-label"
                                            for="patrocinio"
                                            >Patrocinio</label
                                        >
                                    </div>
                                </div>
                                <div 
                                	class="mb-3" 
                                	style="display: none;" 
                                	id="codigoContainer"
                                >
                                    <label for="codigo" class="form-label"
                                        >Código de patrocinio
                                        <span class="text-danger">*</span>
                                    </label>
                                    <input
                                        type="text"
                                        class="form-control"
                                        id="codigo"
                                        name="codigo"
                                        placeholder="Ingrese código de patrocinio"
                                    />
                                </div>
                                <div class="d-flex justify-content-end gap-2">
                                	<a
                                        href="<%=request.getContextPath()%>/home"
                                        class="btn btn-outline-secondary"
                                        >Cancelar</a
                                    >
                                    <button
                                        type="submit"
                                        class="btn btn-primary"
                                    >
                                        Confirmar Registro
                                    </button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>

		<jsp:include page="/WEB-INF/template/footer.jsp"/>
        <script src="js/bootstrap.bundle.min.js"></script>
		<script>
			document.addEventListener("DOMContentLoaded", function () {
				const eventoSelect = document.getElementById("evento");
				const edicionSelect = document.getElementById("edicion");
				const tipoRegistroSelect = document.getElementById("tipoRegistro");
				const precioInput = document.getElementById("precio");
				const generalRadio = document.getElementById("general");
				const patrocinioRadio = document.getElementById("patrocinio");
				const codigoContainer = document.getElementById("codigoContainer");
				const codigoInput = document.getElementById("codigo");
				const form = document.getElementById("form");

				// Check if parameters are set
				const eventoParam = "<%= evento_param != null ? evento_param : "" %>";
				const edicionParam = "<%= edicion_param != null ? edicion_param : "" %>";

				// Function to toggle codigo field
				function toggleCodigoField() {
					if (patrocinioRadio.checked) {
						codigoContainer.style.display = "block";
						codigoInput.setAttribute("required", "required");
						precioInput.value = "$ 0";
					} else {
						codigoContainer.style.display = "none";
						codigoInput.removeAttribute("required");
						codigoInput.value = "";
						const edicionValue = edicionSelect.value || edicionParam;
						const tipoRegistroValue = tipoRegistroSelect.value;
						if (edicionValue && tipoRegistroValue) {
							cargarPrecio(edicionValue, tipoRegistroValue);
						} else {
							precioInput.value = "$ -";
						}
					}
				}

				// AJAX function to load ediciones
				function cargarEdiciones(nombreEvento) {
					if (!nombreEvento) {
						edicionSelect.innerHTML = '<option selected disabled value="">Seleccione una edición</option>';
						tipoRegistroSelect.innerHTML = '<option selected disabled value="">Seleccione un tipo</option>';
						precioInput.value = "$ -";
						return;
					}

					edicionSelect.innerHTML = '<option selected disabled value="">Cargando...</option>';
					tipoRegistroSelect.innerHTML = '<option selected disabled value="">Seleccione un tipo</option>';
					precioInput.value = "$ -";

					const url = "/eventos-uy-0.0.1-SNAPSHOT/alta-registro?get_ediciones=" + encodeURIComponent(nombreEvento);
					
					fetch(url)
						.then(function(response) {
							return response.json();
						})
						.then(function(data) {
							edicionSelect.innerHTML = '<option selected disabled value="">Seleccione una edición</option>';
							
							if (data.ediciones && data.ediciones.length > 0) {
								data.ediciones.forEach(function(edicion) {
									const option = document.createElement("option");
									option.value = edicion;
									option.textContent = edicion;
									edicionSelect.appendChild(option);
								});
							} else {
								edicionSelect.innerHTML = '<option selected disabled value="">No hay ediciones disponibles</option>';
							}
						})
						.catch(function(error) {
							console.error("Error cargando ediciones:", error);
							edicionSelect.innerHTML = '<option selected disabled value="">Error al cargar ediciones</option>';
						});
				}

				// AJAX function to load tipos de registro
				function cargarTiposRegistro(nombreEdicion) {
					if (!nombreEdicion) {
						tipoRegistroSelect.innerHTML = '<option selected disabled value="">Seleccione un tipo</option>';
						precioInput.value = "$ -";
						return;
					}

					tipoRegistroSelect.innerHTML = '<option selected disabled value="">Cargando...</option>';
					precioInput.value = "$ -";

					const url = "/eventos-uy-0.0.1-SNAPSHOT/alta-registro?get_tipos_registro=" + encodeURIComponent(nombreEdicion);
					
					fetch(url)
						.then(function(response) {
							return response.json();
						})
						.then(function(data) {
							tipoRegistroSelect.innerHTML = '<option selected disabled value="">Seleccione un tipo</option>';
							
							if (data.tiposRegistro && data.tiposRegistro.length > 0) {
								data.tiposRegistro.forEach(function(tipo) {
									const option = document.createElement("option");
									option.value = tipo;
									option.textContent = tipo;
									tipoRegistroSelect.appendChild(option);
								});
							} else {
								tipoRegistroSelect.innerHTML = '<option selected disabled value="">No hay tipos de registro disponibles</option>';
							}
						})
						.catch(function(error) {
							console.error("Error cargando tipos de registro:", error);
							tipoRegistroSelect.innerHTML = '<option selected disabled value="">Error al cargar tipos de registro</option>';
						});
				}

				// AJAX function to load precio
				function cargarPrecio(nombreEdicion, nombreTipoRegistro) {
					if (!nombreEdicion || !nombreTipoRegistro) {
						precioInput.value = "$ -";
						return;
					}
					
					if (patrocinioRadio.checked) {
						precioInput.value = "$ 0";
						return;
					}

					precioInput.value = "Cargando...";

					const url = "/eventos-uy-0.0.1-SNAPSHOT/alta-registro?get_precio_edicion=" + encodeURIComponent(nombreEdicion) + 
								"&get_precio_tipo=" + encodeURIComponent(nombreTipoRegistro);
					
					fetch(url)
						.then(function(response) {
							return response.json();
						})
						.then(function(data) {
							if (data.precio !== null && data.precio !== undefined) {
								precioInput.value = "$ " + data.precio;
							} else {
								precioInput.value = "$ -";
							}
						})
						.catch(function(error) {
							console.error("Error cargando precio:", error);
							precioInput.value = "$ -";
						});
				}

				// Event listeners
				eventoSelect.addEventListener("change", function() {
					cargarEdiciones(this.value);
				});

				edicionSelect.addEventListener("change", function() {
					cargarTiposRegistro(this.value);
				});

				tipoRegistroSelect.addEventListener("change", function() {
					const edicionValue = edicionSelect.value || edicionParam;
					if (!patrocinioRadio.checked) {
						cargarPrecio(edicionValue, this.value);
					} else {
						precioInput.value = "$ 0";
					}
				});

				generalRadio.addEventListener("change", toggleCodigoField);
				patrocinioRadio.addEventListener("change", toggleCodigoField);

				// Initialize
				toggleCodigoField();

				// Form submission handler
				form.addEventListener("submit", function(e) {
					// No need to enable disabled selects anymore since they're never disabled
				});
			});
		</script>
    </body>
</html>