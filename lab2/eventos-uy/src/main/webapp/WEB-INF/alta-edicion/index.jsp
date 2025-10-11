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
				const nombreInput = document.getElementById("nombre");

				// Get evento value from URL parameter
				const params = new URLSearchParams(window.location.search);
				const eventoValue = params.get("evento");
				if (eventoValue) {
					eventoInput.value = eventoValue;
				}

				// Error message for date validation
				const dateErrorMsg = document.createElement("div");
				dateErrorMsg.className = "invalid-feedback";
				dateErrorMsg.textContent = "La fecha de fin debe ser posterior a la fecha de inicio.";
				fechaFin.parentNode.appendChild(dateErrorMsg);

				// Error message for nombre validation
				const nombreErrorMsg = document.createElement("div");
				nombreErrorMsg.className = "invalid-feedback";
				nombreErrorMsg.id = "nombreAjaxError";
				nombreErrorMsg.textContent = "Ya existe una edición con este nombre para el evento seleccionado.";
				nombreInput.parentNode.appendChild(nombreErrorMsg);

				// AJAX validation for nombre field
				let checkTimeout;
				nombreInput.addEventListener("input", function () {
					clearTimeout(checkTimeout);
					
					// Reset validation state
					nombreInput.classList.remove("is-invalid", "is-valid");
					
					// Only check if both nombre and evento have values
					if (!nombreInput.value.trim() || !eventoInput.value) {
						return;
					}

					// Debounce the AJAX call (wait 500ms after user stops typing)
					checkTimeout = setTimeout(function () {
						const nombre = encodeURIComponent(nombreInput.value);
						const evento = encodeURIComponent(eventoInput.value);
						const url = "/eventos-uy/alta-edicion?check_nombre=true&nombre=" + nombre + "&evento=" + evento;
						
						fetch(url)
							.then(function(response) {
								return response.json();
							})
							.then(function(data) {
								nombreInput.classList.remove("is-invalid", "is-valid");
								if (data.exists) {
									nombreInput.classList.add("is-invalid");
								} else {
									nombreInput.classList.add("is-valid");
								}
							})
							.catch(function(error) {
								console.error("Error checking nombre:", error);
							});
					}, 500);
				});

				// Date validation on change
				fechaFin.addEventListener("change", function () {
					const inicio = new Date(fechaInicio.value);
					const fin = new Date(fechaFin.value);
					fechaFin.classList.remove("is-invalid");

					if (fechaInicio.value && fechaFin.value && fin < inicio) {
						fechaFin.classList.add("is-invalid");
					}
				});

				// Form submission validation
				form.addEventListener("submit", function (event) {
					let esValido = true;

					// Validate dates
					const inicio = new Date(fechaInicio.value);
					const fin = new Date(fechaFin.value);

					fechaFin.classList.remove("is-invalid");

					if (fechaInicio.value && fechaFin.value && fin < inicio) {
						event.preventDefault();
						fechaFin.classList.add("is-invalid");
						fechaFin.focus();
						esValido = false;
					}

					// Prevent submission if nombre is invalid
					if (nombreInput.classList.contains("is-invalid")) {
						event.preventDefault();
						nombreInput.focus();
						esValido = false;
					}

					if (!esValido) {
						// Scroll to first error
						const primerError = document.querySelector(".is-invalid");
						if (primerError) {
							primerError.scrollIntoView({ behavior: "smooth", block: "center" });
						}
					}
				});
			});
		</script>
    </body>
</html>