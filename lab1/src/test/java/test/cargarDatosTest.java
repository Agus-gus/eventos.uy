package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTInstitucion;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTTipoRegistro;
import logica.datatypes.DTUsuario;
import presentacion.CargarDatos;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Tag("Setup")
class cargarDatosTest {

    private static IControladorEventos ICE;
    private static IControladorUsuarios ICU;
    private static CargarDatos cargarDatos;

    @BeforeAll
    static void inicializar() {
        ICE = Factory.getIControladorEventos();
        ICU = Factory.getIControladorUsuarios();
        cargarDatos = new CargarDatos(ICE, ICU);
    }

    @Test
    @Order(1)
    void testCargarDatos() {
        try {
            cargarDatos.ejec();

            List<String> listarCats = ICE.listarCategorias();
            String[] cats = { "Tecnología", "Innovación", "Literatura", "Cultura", "Música", "Deporte", "Salud", "Entretenimiento", "Agro", "Negocios", "Moda", "Investigación"};


            List<String> missingCats = listarCats.stream()
                    .filter(item -> !Arrays.asList(cats).contains(item))
                    .collect(Collectors.toList());
            assertEquals(missingCats.size(), 0);

            String[] nombres_in = {
                    "Facultad de Ingeniería", "ORT Uruguay",
                    "Universidad Católica del Uruguay", "Antel",
                    "Agencia Nacional de Investigación e Innovación (ANII)",
            };

            String[] desc_in = {
                    "Facultad de Ingeniería de la Universidad de la República",
                    "Universidad privada enfocada en tecnología y gestión",
                    "Institución de educación superior privada",
                    "Empresa estatal de telecomunicaciones",
                    "Fomenta la investigación y la innovación en Uruguay",
            };

            String[] web_in = {
                    "https://www.fing.edu.uy", "https://ort.edu.uy",
                    "https://ucu.edu.uy", "https://antel.com.uy",
                    "https://anii.org.uy",
            };

            List<String> listarInst = ICU.listarInstituciones();

            for (String inst : listarInst) {
                DTInstitucion dt_inst = ICU.getInstitucion(inst);

                assertTrue(Arrays.asList(nombres_in).contains(dt_inst.getNombre()));
                String desco = dt_inst.getDescripcion();
                assertTrue(Arrays.asList(web_in).contains(dt_inst.getLink()));
            }

            String[] nicks_u = {
                    "atorres", "msilva", "sofirod",
                    "miseventos", "techcorp", "imm", "vale23",
                    "luciag", "andrearod", "udelar", "mec",
                    "AnaG", "JaviL", "MariR", "SofiM",
            };

            String[] nombres_u = {
                    "Ana", "Martin", "Sofia", "MisEventos",
                    "Corporación Tecnológica", "Intendencia de Montevideo", "Valentina", "Lucía",
                    "Andrea", "Universidad de la República",
                    "Ministerio de Educación y Cultura", "Ana",
                    "Javier", "María", "Sofía",
            };

            String[] emails_u = {
                    "atorres@gmail.com", "martin.silva@fing.edu.uy",
                    "srodriguez@outlook.com", "contacto@miseventos.com",
                    "info@techcorp.com", "contacto@imm.gub.uy",
                    "valentina.costa@mail.com", "lucia.garcia@mail.com",
                    "andrea.rod@mail.com", "contacto@udelar.edu.uy",
                    "mec@mec.gub.uy", "ana.gomez@hotmail.com",
                    "javier.lopez@outlook.com", "maria.rodriguez@gmail.com",
                    "sofia.martinez@yahoo.com",
            };

            List<String> listarUsuarios = ICU.listarUsuarios();
            for (String usuario : listarUsuarios) {
                DTUsuario dt_usuario = ICU.getUsuario(usuario);

                assertTrue(Arrays.asList(nicks_u).contains(dt_usuario.getNickname()));
                assertTrue(Arrays.asList(nombres_u).contains(dt_usuario.getNombre()));
                assertTrue(Arrays.asList(emails_u).contains(dt_usuario.getEmail()));
            }

            String[] nombre_ev = {
                    "Conferencia de Tecnología", "Feria del Libro", "Montevideo Rock",
                    "Maratón de Montevideo", "Montevideo Comics", "Expointer Uruguay",
                    "Montevideo Fashion Week", "Global",
            };

            String[] desc_ev = {
                    "Evento sobre innovación tecnológica", "Encuentro anual de literatura",
                    "Festival de rock con artistas nacionales e internacionales",
                    "Competencia deportiva anual en la capital", "Convención de historietas, cine y cultura geek",
                    "Exposición internacional agropecuaria y ganadera", "Pasarela de moda uruguaya e internacional",
                    "Aventureros en grupo",
            };

            String[] sigla_ev = {
                    "CONFTEC", "FERLIB", "MONROCK", "MARATON",
                    "COMICS", "EXPOAGRO", "MFASHION", "GBL",
            };

            String[] alta_ev = {
                    "2025-01-10", "2025-02-01", "2023-03-15", "2022-01-01",
                    "2024-04-10", "2024-12-12", "2025-07-20", "2025-01-01",
            };

            List<String> listarEventos = ICE.listarEventos();
            for (String evento : listarEventos) {
                DTEvento dt_evento = ICE.getEvento(evento);

                assertTrue(Arrays.asList(nombre_ev).contains(dt_evento.getNombre()));
                assertTrue(Arrays.asList(desc_ev).contains(dt_evento.getDescripcion()));
                assertTrue(Arrays.asList(sigla_ev).contains(dt_evento.getSigla()));
                assertTrue(Arrays.asList(alta_ev).contains(dt_evento.getFechaAlta().toString()));
            }

            String[] nombre_ed = {
                    "Montevideo Rock 2025", "Maratón de Montevideo 2025",
                    "Maratón de Montevideo 2024", "Maratón de Montevideo 2022",
                    "Montevideo Comics 2024", "Montevideo Comics 2025",
                    "Expointer Uruguay 2025", "Tecnología Punta del Este 2026",
                    "Mobile World Congress 2025", "Web Summit 2026", "Montevideo Fashion Week 2026",
                    "Descubre la Magia de Machu Picchu",
            };

            String[] sigla_ed = {
                    "MONROCK25", "MARATON25", "MARATON24", "MARATON22",
                    "COMICS24", "COMICS25", "EXPOAGRO25", "MAPI25",
                    "CONFTECH26", "MWC", "WS26", "MFW26",
            };

            String[] ciudad_ed = {
                    "Montevideo", "Montevideo", "Montevideo", "Montevideo",
                    "Montevideo", "Montevideo", "Durazno", "Cusco",
                    "Punta del Este", "Barcelona", "Lisboa", "Nueva York"
            };

            String[] pais_ed = {
                    "Uruguay", "Uruguay", "Uruguay", "Uruguay",
                    "Uruguay", "Uruguay", "Uruguay", "Perú",
                    "Uruguay", "España", "Portugal", "Estados Unidos"
            };

            String[] inicio_ed = {
                    "2025-09-14", "2024-09-14", "2022-09-14", "2024-07-18",
                    "2025-08-04", "2025-09-11", "2026-04-06", "2026-02-16",
                    "2025-12-12", "2026-01-13", "2025-11-20", "2025-11-10",
            };

            String[] fin_ed = {
                    "2025-11-22", "2025-09-14", "2024-09-14", "2022-09-14",
                    "2024-07-21", "2025-08-06", "2025-09-17", "2026-02-20",
                    "2026-04-10", "2025-12-15", "2026-02-01", "2025-11-30",
            };

            String[] alta_ed = {
                    "2025-03-12", "2025-02-05", "2024-04-21", "2022-05-21",
                    "2024-06-20", "2025-07-04", "2025-02-01", "2025-10-02",
                    "2025-08-01", "2025-08-21", "2025-06-04", "2025-08-07",
            };

            List<String> listarEdiciones = ICE.listarEdiciones();
            for (String edicion : listarEdiciones) {
                DTEdicion dt_edicion = ICE.getEdicion(edicion);

                assertTrue(Arrays.asList(nombre_ed).contains(dt_edicion.getNombre()));
                assertTrue(Arrays.asList(sigla_ed).contains(dt_edicion.getSigla()));
                assertTrue(Arrays.asList(ciudad_ed).contains(dt_edicion.getCiudad()));
                assertTrue(Arrays.asList(pais_ed).contains(dt_edicion.getPais()));
                assertTrue(Arrays.asList(inicio_ed).contains(dt_edicion.getFechaInicio().toString()));
                assertTrue(Arrays.asList(fin_ed).contains(dt_edicion.getFechaFin().toString()));
                assertTrue(Arrays.asList(alta_ed).contains(dt_edicion.getFechaAlta().toString()));
            }
	
            String[] nombre_tr = {
                    "General", "VIP", "Corredor 42K", "Corredor 21K", "Corredor 10K",
                    "Corredor 42K", "Corredor 21K", "Corredor 42K", "Corredor 21K", "Corredor 10K",
                    "General", "Cosplayer", "General", "Cosplayer", "General", "plus50",
                    "Empresarial", "Full", "General", "Estudiante", "Full", "Mayores",
                    "General", "Estudiante", "Full", "General", "Estudiante", "Visitante", "Full"
            };

            String[] desc_tr = {
                    "Acceso general a Montevideo Rock (2 días)", "Incluye backstage + acceso preferencial",
                    "Inscripción a la maratón completa", "Inscripción a la media maratón",
                    "Inscripción a la carrera 10K", "Viaje para personas con más de 50 años",
                    "Inscripción a la maratón completa", "Inscripción a la media maratón",
                    "Inscripción a la maratón completa", "Viaje para personas mayores de 18 años",
                    "Inscripción a la media maratón", "Inscripción a la carrera 10K",
                    "Entrada para los 4 días de Montevideo Comics",
                    "Entrada especial con acreditación para concurso cosplay",
                    "Entrada para los 4 días de Montevideo Comics",
                    "Entrada especial con acreditación para concurso cosplay", "Acceso a la exposición agropecuaria",
                    "Acceso para empresas + networking", "Acceso ilimitado + Cena de gala", "Acceso general",
                    "Acceso para estudiantes", "Acceso ilimitado + Cena de gala", "Acceso general",
                    "Acceso para estudiantes",
                    "Acceso ilimitado + Cena de gala", "Acceso general", "Acceso para estudiantes",
                    "Acceso parcial a los eventos de la semana", "Acceso a todos los eventos de la semana",
            };

            Float[] costo_tr = {
                    4000.0f, 1500.0f, 1200.0f, 800.0f, 500.0f,
                    1000.0f, 500.0f, 1100.0f, 900.0f, 650.0f,
                    600.0f, 300.0f, 800.0f, 500.0f, 300.0f, 250.0f,
                    2000.0f, 1800.0f, 1500.0f, 1000.0f, 750.0f, 300.0f,
                    500.0f, 250.0f, 650.0f, 300.0f, 900.0f, 150.0f, 450.0f,
            };

            Integer[] cupo_tr = {
                    2000, 200, 499, 700, 1000,
                    300, 500, 450, 750, 1400,
                    1500, 50, 1000, 100, 5000,
                    5, 300, 500, 50, 550, 10, 20,
                    400, 400, 30, 5, 1, 25, 50
            };

            List<DTTipoRegistro> tiposRegistros = new ArrayList<DTTipoRegistro>();
            for (String edicion : listarEdiciones) {
                DTEdicion dt_edicion = ICE.getEdicion(edicion);

                List<String> tRegs = dt_edicion.getTiposRegistro();

                for (String tReg : tRegs)
                    tiposRegistros.add(ICE.getTipoRegistro(edicion, tReg));
            }

            for (DTTipoRegistro tipoRegistro : tiposRegistros) {
                assertTrue(Arrays.asList(nombre_tr).contains(tipoRegistro.getNombre()));
                assertTrue(Arrays.asList(desc_tr).contains(tipoRegistro.getDescripcion()));
                assertTrue(Arrays.asList(costo_tr).contains(tipoRegistro.getCosto()));
                assertTrue(Arrays.asList(cupo_tr).contains(tipoRegistro.getCupos()));
            }

            String[] alta_re = {
                    "2025-05-14", "2024-07-30", "2025-08-21",
                    "2025-03-03", "2025-08-22", "2025-04-09",
                    "2025-04-10", "2025-08-03", "2024-07-16",
            };

            Float[] costo_re = {
                    4000.0f, 500.0f, 300.0f,
                    1200.0f, 750.0f, 500.0f,
                    800.0f, 500.0f, 600.0f,
            };

            /*
             * NOTE: estos datos estan al pedo, los pongo para ocupar memoria de la misma
             * forma que esta gente los puso para romper las bolas
            String[] inicio_re = {
                    "2025-11-20", "2024-09-14", "2026-01-13",
                    "2025-09-14", "2025-12-12", "2025-09-14",
                    "2025-09-14", "2025-08-04", "2024-07-18",
            };
             */

            String[] asists_re = {
                    "sofirod", "andrearod", "vale23", "AnaG",
                    "JaviL", "MariR", "SofiM",
            };

            String[] ediciones_re = {
                    "Montevideo Rock 2025", "Maratón de Montevideo 2024", "Maratón de Montevideo 2025",
                    "Web Summit 2026", "Mobile World Congress 2025", "Montevideo Comics 2025", "Montevideo Comics 2024",
            };

            String[] tiposReg_re = {
                "VIP", "Corredor 21K", "Estudiante", "Corredor 42K", "Full",
                "Corredor 10K", "Corredor 21K", "Cosplayer", "General",
            };

            List<DTRegistro> registros = new ArrayList<DTRegistro>();
            registros.add(ICU.getRegistro("sofirod", "Montevideo Rock 2025"));
            registros.add(ICU.getRegistro("sofirod", "Maratón de Montevideo 2024"));
            registros.add(ICU.getRegistro("andrearod", "Web Summit 2026"));
            registros.add(ICU.getRegistro("sofirod", "Maratón de Montevideo 2025"));
            registros.add(ICU.getRegistro("vale23", "Mobile World Congress 2025"));
            registros.add(ICU.getRegistro("AnaG", "Maratón de Montevideo 2025"));
            registros.add(ICU.getRegistro("JaviL", "Maratón de Montevideo 2025"));
            registros.add(ICU.getRegistro("MariR", "Montevideo Comics 2025"));
            registros.add(ICU.getRegistro("SofiM", "Montevideo Comics 2024"));

            for (DTRegistro dt_reg : registros) {
                assertTrue(Arrays.asList(alta_re).contains(dt_reg.getFechaReg().toString()));
                assertTrue(Arrays.asList(costo_re).contains(dt_reg.getCosto()));
                assertTrue(Arrays.asList(nombre_ed).contains(dt_reg.getEdicion()));
                assertTrue(Arrays.asList(asists_re).contains(dt_reg.getAsistente()));
                assertTrue(Arrays.asList(ediciones_re).contains(dt_reg.getEdicion()));
                assertTrue(Arrays.asList(tiposReg_re).contains(dt_reg.getTipoRegistro()));
            }

        } catch (Exception e) {
        }
    }
}
