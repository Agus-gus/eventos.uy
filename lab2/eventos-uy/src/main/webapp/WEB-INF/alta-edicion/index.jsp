<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!doctype html>
<html>
    <head>
        <title>Eventos.uy - Alta Edición de Evento</title>

		<jsp:include page="/WEB-INF/template/head.jsp"/>
    </head>

    <body>
		<jsp:include page="/WEB-INF/template/header.jsp"/>

        <div class="container-fluid">
            <div class="row">
				<jsp:include page="/WEB-INF/template/sidebar.jsp"/>

                <div class="col-md-8">
                    <div class="card mb-3 mt-3">
                        <div class="card-body">
                            <h5 class="card-title mb-3">Nueva Edición</h5>
                            <form 
                            	id="form"
                            	method="POST"
                            	action="/eventos-uy/alta-edicion"
                            	enctype="multipart/form-data"
                            >
                            	<input type="hidden" name="evento" id="evento" />
                                <div class="mb-3">
                                    <label for="nombre" class="form-label"
                                        >Nombre
                                        <span class="text-danger"
                                            >*</span
                                        ></label
                                    >
                                    <input
                                        type="text"
                                        class="form-control"
                                        id="nombre"
                                        name="nombre"
                                        placeholder="Nombre"
                                        required
                                    />
                                </div>
                                <div class="mb-3">
                                    <label for="sigla" class="form-label"
                                        >Sigla
                                        <span class="text-danger"
                                            >*</span
                                        ></label
                                    >
                                    <input
                                        type="text"
                                        class="form-control"
                                        id="sigla"
                                        name="sigla"
                                        placeholder="Sigla"
                                        required
                                    />
                                </div>
                                <div class="mb-3">
                                    <label for="ciudad" class="form-label"
                                        >Ciudad
                                        <span class="text-danger"
                                            >*</span
                                        ></label
                                    >
                                    <input
                                        type="text"
                                        class="form-control"
                                        id="ciudad"
                                        name="ciudad"
                                        placeholder="Ciudad"
                                        required
                                    />
                                </div>
                                <div class="mb-3">
                                    <label for="pais" class="form-label"
                                        >País
                                        <span class="text-danger"
                                            >*</span
                                        ></label
                                    >
                                    <input
                                        type="text"
                                        class="form-control"
                                        id="pais"
                                        name="pais"
                                        placeholder="Pais"
                                        required
                                    />
                                </div>
                                <div class="mb-3">
                                    <label for="fechaInicio" class="form-label"
                                        >Fecha de inicio
                                        <span class="text-danger">*</span>
                                    </label>
                                    <input
                                        type="date"
                                        class="form-control"
                                        id="fechaInicio"
                                        name="fechaInicio"
                                        required
                                    />
                                </div>
                                <div class="mb-3">
                                    <label for="fechaFin" class="form-label"
                                        >Fecha de fin
                                        <span class="text-danger"
                                            >*</span
                                        ></label
                                    >
                                    <input
                                        type="date"
                                        class="form-control"
                                        id="fechaFin"
                                        name="fechaFin"
                                        required
                                    />
                                </div>
                                <div class="mb-3">
                                    <label for="imagen" class="form-label"
                                        >Imagen (opcional)</label
                                    >
                                    <input
                                        class="form-control"
                                        type="file"
                                        id="imagen"
                                        name="imagen"
                                        accept="image/*"
                                    />
                                </div>
                                <div class="d-flex justify-content-end gap-2">
                                    <a
                                        href="./homeOrganizador.html"
                                        type="reset"
                                        class="btn btn-outline-secondary"
                                    >
                                        Cancelar
                                    </a>
                                    <button
                                        type="submit"
                                        class="btn btn-primary"
                                    >
                                        Guardar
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
				const form = document.getElementById("form");
				const fechaInicio = document.getElementById("fechaInicio");
				const fechaFin = document.getElementById("fechaFin");
			    const eventoInput = document.getElementById("evento");

				const errorMsg = document.createElement("div");
				errorMsg.className = "invalid-feedback";
				errorMsg.textContent = "La fecha de fin debe ser posterior a la fecha de inicio.";
				fechaFin.parentNode.appendChild(errorMsg);
				
			    const params = new URLSearchParams(window.location.search);
			    const eventoValue = params.get("evento");
			    if (eventoValue) {
			        eventoInput.value = eventoValue;
			    }

				form.addEventListener("submit", function (event) {
					const inicio = new Date(fechaInicio.value);
					const fin = new Date(fechaFin.value);

					fechaFin.classList.remove("is-invalid");

					if (fechaInicio.value && fechaFin.value && fin < inicio) {
						event.preventDefault();
						fechaFin.classList.add("is-invalid");
						fechaFin.focus();
					}
				});

				fechaFin.addEventListener("change", function () {
					const inicio = new Date(fechaInicio.value);
					const fin = new Date(fechaFin.value);
					fechaFin.classList.remove("is-invalid");

					if (fechaInicio.value && fechaFin.value && fin < inicio) {
						fechaFin.classList.add("is-invalid");
					}
				});
			});
		</script>
    </body>
</html>