<!doctype html>
<html>
    <head>
        <title>Eventos.uy - Consulta de Usuario</title>
        <!-- Head Template-->
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <meta http-equiv="Content-type" content="text/html; charset=utf-8" />
        <meta http-equiv="Content-language" content="es" />
        <link rel="stylesheet" href="templates/style.css" />
        <link rel="stylesheet" href="css/bootstrap.min.css" />
        <!-- End Head Template-->
    </head>

    <body>
        <jsp:include page="/WEB-INF/template/header.jsp" />
        <div class="container-fluid">
            <div class="row">
                <div id="sidebar-placeholder" class="col-md-2">
                    <!-- Sidebar Template-->
                    <div class="card mb-3 mt-3">
                        <div class="col-md-12">
                            <div class="card-body">
                                <h5 class="card-title">Usuarios</h5>
                                <ul class="list-group list-group-flush">
                                    <li
                                        class="list-group-item list-group-item-action list-group-flush"
                                    >
                                        <a href="./consultaUsuarioLista.html"
                                            >Consulta de Usuario</a
                                        >
                                    </li>
                                </ul>
                            </div>
                        </div>
                    </div>

                    <div class="card mb-3 mt-3">
                        <div class="col-md-12">
                            <div class="card-body">
                                <h5 class="card-title">Eventos</h5>
                                <ul class="list-group list-group-flush">
                                    <li
                                        class="list-group-item list-group-item-action list-group-flush"
                                    >
                                        <a href="./consultaEdicionDeEventoLista.html"
                                            >Consulta de Edición de Evento</a
                                        >
                                    </li>
                                    <li
                                        class="list-group-item list-group-item-action list-group-flush"
                                    >
                                        <a href="./TRListarEventos.html"
                                            >Consulta de Tipo de Registro</a
                                        >
                                    </li>
                                </ul>
                            </div>
                        </div>
                    </div>

                    <div class="card mb-3 mt-3">
                        <div class="col-md-12">
                            <div class="card-body">
                                <h5 class="card-title">Patrocinios</h5>
                                <ul class="list-group list-group-flush">
                                    <li
                                        class="list-group-item list-group-item-action list-group-flush"
                                    >
                                        <a href="./consultaPatrocinio1.html"
                                            >Consulta de Patrocinio</a
                                        >
                                    </li>
                                </ul>
                            </div>
                        </div>
                    </div>
                    <!-- End Sidebar Template-->
                </div>

                <div class="col-md-8">
                    <div class="card mb-3 mt-3">
                        <h5 class="card-title">Eventos</h5>
                        <ul class="list-group list-group-flush">
                            <li
                                class="list-group-item list-group-item-action list-group-flush"
                            >
                                <a href="TRListarEdicionesEV01.html"
                                    >Conferencia de Tecnología</a
                                >
                            </li>
                            <li
                                class="list-group-item list-group-item-action list-group-flush"
                            >
                                <a href="TRListarEdicionesEV04.html"
                                    >Maratón de Montevideo</a
                                >
                            </li>
                        </ul>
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

