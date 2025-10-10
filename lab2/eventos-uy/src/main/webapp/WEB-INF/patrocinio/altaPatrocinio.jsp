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
                <form>
                    

                    <!-- Dropdowns -->
                    <div class="mb-3">
                        <label for="evento" class="form-label">Eventos</label>
                        <select class="form-select" id="evento" required>
                            <option value="" selected disabled>--- Seleccionar Evento ---</option>
                            <option>Conferencia de Tecnología</option>
                            <option>Maratón de Montevideo</option>
                        </select>
                    </div>

                    <div class="mb-3">
                        <label for="edicion" class="form-label">Ediciones</label>
                        <select class="form-select" id="edicion" required>
                            <option value="" selected disabled>--- Seleccionar Edición ---</option>
                        </select>
                    </div>

                    <div class="mb-3">
                        <label for="institucion" class="form-label">Institución</label>
                        <select class="form-select" id="institucion" required>
                            <option value="" selected disabled>--- Seleccionar Institución ---</option>
                            <option>Facultad de Ingeniería</option>
                        </select>
                    </div>

                    <div class="mb-3">
                        <label for="tipoRegistro" class="form-label">Tipo de Registro</label>
                        <select class="form-select" id="tipoRegistro" required>
                            <option value="" selected disabled>--- Seleccionar Tipo ---</option>
                        </select>
                    </div>

                    <!-- Text Inputs -->
                    <div class="mb-3">
                        <label for="cantidad" class="form-label">Cantidad de Registros</label>
                        <input type="number" class="form-control" id="cantidad" placeholder="Ej: 100" required>
                    </div>

                    <div class="mb-3">
                        <label for="monto" class="form-label">Monto</label>
                        <input type="number" class="form-control" id="monto" placeholder="Ej: 50000" required>
                    </div>

                    <!-- Radio Buttons -->
                    <div class="mb-3">
                        <label class="form-label">Nivel de Patrocinio</label>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="nivel" id="bronce" required>
                            <label class="form-check-label" for="bronce">Bronce</label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="nivel" id="plata">
                            <label class="form-check-label" for="plata">Plata</label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="nivel" id="oro">
                            <label class="form-check-label" for="oro">Oro</label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="nivel" id="platino">
                            <label class="form-check-label" for="platino">Platino</label>
                        </div>
                    </div>

                    <!-- Código y Fecha -->
                    <div class="mb-3">
                        <label for="codigo" class="form-label">Código de Patrocinio</label>
                        <input type="text" class="form-control" id="codigo" placeholder="Ej: CODIGO300" required>
                    </div>

                    <div class="mb-3">
                        <label for="fechaAlta" class="form-label">Fecha de Alta</label>
                        <input type="date" class="form-control" id="fechaAlta" value="2000-01-01" required>
                    </div>

                    <!-- Buttons -->
                    <div class="d-flex justify-content-end gap-2">
                        <button type="submit" class="btn btn-primary">Aceptar</button>
                        <button type="reset" class="btn btn-secondary">Cancelar</button>
                    </div>


                </form>
            </div>

            <!-- Script dinámico -->
            <script>
                const edicionSelect = document.getElementById('edicion');
                const tipoRegistroSelect = document.getElementById('tipoRegistro');

                edicionSelect.addEventListener('change', function () {
                    const selected = this.value;
                    tipoRegistroSelect.innerHTML = ''; // Clear options

                    if (selected === 'Tecnología Punta del Este 2026') {
                        tipoRegistroSelect.disabled = false;
                        tipoRegistroSelect.innerHTML = `
                        <option value="" selected disabled>--- Seleccionar Tipo ---</option>
                        <option>Estudiante</option>
                        `;
                    } else if (selected === 'Mobile World Congress 2025') {
                        tipoRegistroSelect.disabled = false;
                        tipoRegistroSelect.innerHTML = `
                        <option value="" selected disabled>--- Seleccionar Tipo ---</option>
                        <option>Full</option>
                        `;
                    } else {
                        tipoRegistroSelect.disabled = true;
                        tipoRegistroSelect.innerHTML = `
                        <option value="" selected disabled>--- Seleccionar Tipo ---</option>
                        `;
                    }
                });
            </script>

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