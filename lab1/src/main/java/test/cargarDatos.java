package test;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTInstitucion;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTPatrocinio;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTTipoRegistro;
import logica.enums.NivelPatrocinio;
import reader.fileReader;

public class cargarDatos {

    private IControladorUsuarios ICU;
    private IControladorEventos ICE;

    public static final String sep = ";";
    public static final String datosCSV = "/datosCSV";

    public static final int ref = 0;

    // Tabla Instituciones
    public static final int nombre_in = 1;
    public static final int descripcion_in = 2;
    public static final int sitioWeb_in = 3;

    // Tabla Usuarios
    public static final int tipo_u = 1;
    public static final int nickname_u = 2;
    public static final int nombre_u = 3;
    public static final int correo_u = 4;
    public static final int passwd_u = 5;
    public static final int imagen_u = 6;

    // Tabla Usuarios-Asistentes
    public static final int apellido_a = 1;
    public static final int feachaNac_a = 2;
    public static final int institucion_a = 3;

    // Tabla Usuarios-Organizadores
    public static final int descripcion_o = 1;
    public static final int sitioWeb_o = 2;
    
    // Tabla Seguidores-Seguidos
    public static final int refSeguidor_o = 1;
    public static final int nicknameSeguidor_o = 2;
    public static final int refSeguido_o = 3;
    public static final int nicknameSeguido_o = 4;

    // Tabla Eventos
    public static final int nombre_ev = 1;
    public static final int descripcion_ev = 2;
    public static final int sigla_ev = 3;
    public static final int fechaAlta_ev = 4;
    public static final int categorias_ev = 5;
    public static final int imagen_ev = 6;
    public static final int finalizado_ev = 7;
    public static final int visitas_ev = 8;


    // Tabla Ediciones de Eventos
    public static final int evento_ed = 1;
    public static final int organizador_ed = 2;
    public static final int nombre_ed = 3;
    public static final int sigla_ed = 4;
    public static final int ciudad_ed = 5;
    public static final int pais_ed = 6;
    public static final int fechaInicio_ed = 7;
    public static final int fechaFin_ed = 8;
    public static final int fechaAlta_ed = 9;
    public static final int estado_ed = 10;
    public static final int imagen_ed = 11;
    public static final int video_ed = 12;

    // Tabla Tipos de Registro
    public static final int edicionEvento_tr = 1;
    public static final int nombre_tr = 2;
    public static final int descripcion_tr = 3;
    public static final int costo_tr = 4;
    public static final int cupo_tr = 5;

    // Tabla Regisros
    public static final int usuario_re = 1;
    public static final int edicionEvento_re = 2;
    public static final int tipoRegistro_re = 3;
    public static final int fechaRegistro_re = 4;
    public static final int costo_re = 5;
    public static final int patrocinio_re = 6;
    public static final int asiste_re = 7;

    // Tabla Patrocinios
    public static final int edicionEvento_p = 1;
    public static final int institucion_p = 2;
    public static final int nivel_p = 3;
    public static final int tipoRegistro_p = 4;
    public static final int aporte_p = 5;
    public static final int fechaPatrocinio_p = 6;
    public static final int cantidadRegistros_p = 7;
    public static final int codigoPatrocinio_p = 8;

    public cargarDatos(IControladorUsuarios ICU, IControladorEventos ICE) {
        this.ICU = ICU;
        this.ICE = ICE;
    }

    public int buscarRef(String arg, String[][] obj) {
        int i = 0;

        for (i = 1; i < obj.length && !obj[i][ref].equals(arg); ++i) {
        }

        return i;
    }

    public LocalDate stoLocalDate(String arg) {
        String[] parts = arg.split("/");
        int[] fecha = new int[3];

        for (int i = 0; i < 3; i++)
            fecha[i] = Integer.parseInt(parts[i]);

        return LocalDate.of(fecha[2], fecha[1], fecha[0]);
    }

    public void ejec() {
        try {
            InputStream inputInstituciones = getClass()
                    .getResourceAsStream("/datosCSV/2025Instituciones.csv");
            if (inputInstituciones == null) {
                System.out.println("No se encontro el archivo 2025Usuarios.csv");
                return;
            }
            fileReader reader = new fileReader(inputInstituciones);
            String[][] csv_instituciones = reader.loadFile(sep);
            int instituciones_row = reader.cantLineas();

            for (int i = 1; i < instituciones_row; i++) {
                String[] line = csv_instituciones[i];
                DTInstitucion dt_institucion = new DTInstitucion();

                dt_institucion.setNombre(line[nombre_in]);
                dt_institucion.setDescripcion(line[descripcion_in]);
                dt_institucion.setLink(line[sitioWeb_in]);

                ICU.altaInstitucion(dt_institucion);
            }

            InputStream inputUsuario = getClass()
                    .getResourceAsStream("/datosCSV/2025Usuarios.csv");
            if (inputUsuario == null) {
                System.out.println("No se encontro el archivo 2025Usuarios.csv");
                return;
            }
            reader.setFile(inputUsuario);
            String[][] csv_usuarios = reader.loadFile(sep);
            int usuarios_row = reader.cantLineas();

            InputStream inputAsistente = getClass()
                    .getResourceAsStream("/datosCSV/2025Usuarios-Asistentes.csv");
            if (inputAsistente == null) {
                System.out.println("No se encontro el archivo 2025Usuarios-Asistentes.csv");
                return;
            }
            reader.setFile(inputAsistente);
            String[][] csv_asistente = reader.loadFile(sep);

            InputStream inputOrganizador = getClass()
                    .getResourceAsStream("/datosCSV/2025Usuarios-Organizadores.csv");
            if (inputOrganizador == null) {
                System.out.println("No se encontro el archivo 2025Usuarios-Organizadores.csv");
                return;
            }
            reader.setFile(inputOrganizador);
            String[][] csv_organizador = reader.loadFile(sep);

            for (int i = 1; i < usuarios_row; i++) {
                String[] line = csv_usuarios[i];
                
                switch (line[tipo_u]) {
                    case "A": {
                        int ref_as = buscarRef(line[ref], csv_asistente);

                        String[] dat = csv_asistente[ref_as];

                        DTAsistente dt_asistente = new DTAsistente();

                        dt_asistente.setNickname(csv_usuarios[i][nickname_u]);
                        dt_asistente.setEmail(csv_usuarios[i][correo_u]);
                        dt_asistente.setNombre(csv_usuarios[i][nombre_u]);
                        dt_asistente.setPassword(csv_usuarios[i][passwd_u]);
                        String img_path = csv_usuarios[i][imagen_u].equals("-") ? "placeholder.jpg" : csv_usuarios[i][imagen_u];
                        dt_asistente.setImage(img_path);

                        dt_asistente.setApellido(dat[apellido_a]);

                        String ref_inst = dat[institucion_a];
                        if (ref_inst != null && !ref_inst.equals("null")) {
                            int inst = buscarRef(ref_inst, csv_instituciones);
                            dt_asistente.setInstitucion(csv_instituciones[inst][nombre_in]);
                        }

                        LocalDate fechaNac = stoLocalDate(dat[feachaNac_a]);
                        dt_asistente.setFechaNacimiento(fechaNac);

                        ICU.altaUsuario(dt_asistente);
                    }
                        break;

                    case "O": {
                        int ref_or = buscarRef(line[ref], csv_organizador);

                        String[] dat = csv_organizador[ref_or];

                        DTOrganizador dt_organizador = new DTOrganizador();

                        dt_organizador.setNickname(csv_usuarios[i][nickname_u]);
                        dt_organizador.setEmail(csv_usuarios[i][correo_u]);
                        dt_organizador.setNombre(csv_usuarios[i][nombre_u]);
                        dt_organizador.setPassword(csv_usuarios[i][passwd_u]);
                        String img_path = csv_usuarios[i][imagen_u].equals("-") ? "placeholder.jpg" : csv_usuarios[i][imagen_u];
                        dt_organizador.setImage(img_path);

                        dt_organizador.setDescripcion(dat[descripcion_o]);
                        dt_organizador.setLink(dat[sitioWeb_o]);

                        ICU.altaUsuario(dt_organizador);
                    }
                        break;
                }
            }
            
            InputStream inputSeguidoresSeguidos = getClass()
            		.getResourceAsStream("/datosCSV/2025SeguidoresSeguidos.csv");
            if (inputSeguidoresSeguidos == null) {
                System.out.println("No se encontro el archivo 2025SeguidoresSeguidos.csv");
                return;
            }
            reader.setFile(inputSeguidoresSeguidos);
            String[][] csv_seguidores = reader.loadFile(sep);
            int seguidores_row = reader.cantLineas();
            for (int i = 1; i < seguidores_row; ++i) {
            	String[] line = csv_seguidores[i];
            	
            	String seguidor = line[nicknameSeguidor_o];
            	String seguido = line[nicknameSeguido_o];
            	
            	ICU.seguir(seguidor, seguido);
            }
            
            InputStream inputEventos = getClass()
                    .getResourceAsStream("/datosCSV/2025Eventos.csv");
            if (inputEventos == null) {
                System.out.println("No se encontro el archivo 2025Eventos.csv");
                return;
            }
            reader.setFile(inputEventos);
            String[][] csv_eventos = reader.loadFile(sep);
            int eventos_row = reader.cantLineas();

            InputStream inputCategorias = getClass()
                    .getResourceAsStream("/datosCSV/2025Categorias.csv");
            if (inputCategorias == null) {
                System.out.println("No se encontro el archivo 2025Categorias.csv");
                return;
            }
            reader.setFile(inputCategorias);
            String[][] csv_categorias = reader.loadFile(sep);

            for (int i = 1; i < eventos_row; i++) {
                String[] line = csv_eventos[i];

                DTEvento dt_evento = new DTEvento();

                dt_evento.setNombre(line[nombre_ev]);
                dt_evento.setDescripcion(line[descripcion_ev]);
                dt_evento.setSigla(line[sigla_ev]);
                dt_evento.setFechaAlta(stoLocalDate(line[fechaAlta_ev]));
                String img_path = line[imagen_ev].equals("-") ? "placeholder.jpg" : line[imagen_ev];
                dt_evento.setImage(img_path);
                dt_evento.setVisitas(Integer.parseInt(line[visitas_ev]));

                String[] ref_cats = line[categorias_ev].split(", ");
                List<String> cats = new ArrayList<String>();
                for (String ref_cat : ref_cats) {
                    int idx_cat = buscarRef(ref_cat, csv_categorias);
                    cats.add(csv_categorias[idx_cat][1]);
                }

                dt_evento.setCategorias(cats);

                ICE.altaEvento(dt_evento);
                
                if (line[finalizado_ev].equals("Si"))
                	ICE.finalizarEvento(line[nombre_ev]);
            }

            InputStream inputEdicion = getClass()
                    .getResourceAsStream("/datosCSV/2025EdicionesEventos.csv");
            if (inputEdicion == null) {
                System.out.println("No se encontro el archivo 2025EdicionesEventos.csv");
                return;
            }
            reader.setFile(inputEdicion);
            String[][] csv_edicion = reader.loadFile(sep);
            int edicion_row = reader.cantLineas();

            for (int i = 1; i < edicion_row; ++i) {
                String[] line = csv_edicion[i];
                DTEdicion dt_edicion = new DTEdicion();

                int ref_ev = buscarRef(line[evento_ed], csv_eventos);
                dt_edicion.setEvento(csv_eventos[ref_ev][nombre_ev]);

                int ref_org = buscarRef(line[organizador_ed], csv_usuarios);
                dt_edicion.setOrganizador(csv_usuarios[ref_org][nickname_u]);
                // System.out.println(dt_edicion.getOrganizador());

                dt_edicion.setNombre(line[nombre_ed]);
                dt_edicion.setSigla(line[sigla_ed]);
                dt_edicion.setCiudad(line[ciudad_ed]);
                dt_edicion.setPais(line[pais_ed]);

                LocalDate fechaInicio = stoLocalDate(line[fechaInicio_ed]);
                dt_edicion.setFechaInicio(fechaInicio);

                LocalDate fechaFin = stoLocalDate(line[fechaFin_ed]);
                dt_edicion.setFechaFin(fechaFin);

                LocalDate fechaAlta = stoLocalDate(line[fechaAlta_ed]);
                dt_edicion.setFechaAlta(fechaAlta);
                
                dt_edicion.setEstado(line[estado_ed]);
                String img_path = line[imagen_ed].equals("-") ? "placeholder.jpg" : line[imagen_ed];
                dt_edicion.setImage(img_path);
                String video = line[video_ed].equals("-") ? null : line[imagen_ed];

                ICE.altaEdicion(dt_edicion);
            }

            InputStream inputTipoRegistro = getClass()
                    .getResourceAsStream("/datosCSV/2025TipoRegistro.csv");
            if (inputTipoRegistro == null) {
                System.out.println("No se encontro el archivo 2025TipoRegistro.csv");
                return;
            }
            reader.setFile(inputTipoRegistro);
            String[][] csv_tipoRegistro = reader.loadFile(sep);
            int tipoRegistro_row = reader.cantLineas();

            for (int i = 1; i < tipoRegistro_row; ++i) {
                String[] line = csv_tipoRegistro[i];

                DTTipoRegistro dt_tipoRegistro = new DTTipoRegistro();

                String ref_ed = line[edicionEvento_tr];
                int ref = buscarRef(ref_ed, csv_edicion);
                dt_tipoRegistro.setEdicion(csv_edicion[ref][nombre_ed]);

                dt_tipoRegistro.setNombre(line[nombre_tr]);
                dt_tipoRegistro.setDescripcion(line[descripcion_tr]);
                dt_tipoRegistro.setCosto(Float.parseFloat(line[costo_tr]));
                dt_tipoRegistro.setCupo(Integer.parseInt(line[cupo_tr]));

                ICE.altaTipoRegistro(dt_tipoRegistro);
            }

            InputStream inputPatrocinios = getClass().getResourceAsStream("/datosCSV/2025Patrocinios.csv");
            if (inputPatrocinios == null) {
                System.out.println("No se encontro el archivo 2025Patrocinios.csv");
                return;
            }
            reader.setFile(inputPatrocinios);
            String[][] csv_patrocinios = reader.loadFile(sep);
            int patrocinios_row = reader.cantLineas();

            for (int i = 1; i < patrocinios_row; ++i) {
                String[] line = csv_patrocinios[i];

                DTPatrocinio dt_patrocinio = new DTPatrocinio();

                int idx_ed = buscarRef(line[edicionEvento_p], csv_edicion);
                dt_patrocinio.setEdicion(csv_edicion[idx_ed][nombre_ed]);

                int idx_in = buscarRef(line[institucion_p], csv_instituciones);
                dt_patrocinio.setInstitucion(csv_instituciones[idx_in][nombre_in]);

                NivelPatrocinio nivel = NivelPatrocinio.parseNivel(line[nivel_p]);
                dt_patrocinio.setNivelPatrocinio(nivel);

                int idx_tr = buscarRef(line[tipoRegistro_p], csv_tipoRegistro);
                dt_patrocinio.setTipoRegistro(csv_tipoRegistro[idx_tr][nombre_tr]);

                LocalDate fechaAlta = stoLocalDate(line[fechaPatrocinio_p]);
                dt_patrocinio.setFechaAlta(fechaAlta);

                dt_patrocinio.setMonto(Float.parseFloat(line[aporte_p]));
                dt_patrocinio.setCantidadRegistros(Integer.parseInt(line[cantidadRegistros_p]));
                dt_patrocinio.setCodigo(line[codigoPatrocinio_p]);
                
                ICE.altaPatrocinio(dt_patrocinio);
            }

            InputStream inputRegistros = getClass().getResourceAsStream("/datosCSV/2025Registros.csv");
            if (inputRegistros == null) {
                System.out.println("No se encontro el archivo 2025Registros.csv");
                return;
            }
            reader.setFile(inputRegistros);
            String[][] csv_registros = reader.loadFile(sep);
            int registros_row = reader.cantLineas();

            for (int i = 1; i < registros_row; ++i) {
                String[] line = csv_registros[i];

                DTRegistro dt_registro = new DTRegistro();

                String ref_ed = line[edicionEvento_re];
                int idx_ed = buscarRef(ref_ed, csv_edicion);
                String edicion = csv_edicion[idx_ed][nombre_ed];
                dt_registro.setEdicion(edicion);

                String ref_as = line[usuario_re];
                int idx_as = buscarRef(ref_as, csv_usuarios);
                String asistente = csv_usuarios[idx_as][nickname_u];
                dt_registro.setAsistente(asistente);

                String ref_tr = line[tipoRegistro_re];
                int idx_tr = buscarRef(ref_tr, csv_tipoRegistro);
                String tipoRegistro = csv_tipoRegistro[idx_tr][nombre_tr];
                dt_registro.setTipoRegistro(tipoRegistro);

                LocalDate fechaAlta = stoLocalDate(line[fechaRegistro_re]);
                dt_registro.setFechaAlta(fechaAlta);

                dt_registro.setCosto(Float.parseFloat(line[costo_re]));
                
                String ref_pat = line[patrocinio_re];
                if (ref_pat != null && !ref_pat.equals("")) {
					String ref_ins = csv_patrocinios[buscarRef(ref_pat, csv_patrocinios)][institucion_p];
					String nombre_ins = csv_instituciones[buscarRef(ref_ins, csv_instituciones)][nombre_in];
					dt_registro.setNombreInstitucion(nombre_ins);
					dt_registro.setCodigo(csv_patrocinios[buscarRef(ref_pat, csv_patrocinios)][codigoPatrocinio_p]);
                }

                ICU.registrarUsuarioAEvento(dt_registro);
                
                if (line[asiste_re].equals("S"))
                	ICU.confirmarAsistencia(asistente, edicion);
            }

            inputInstituciones.close();
            inputUsuario.close();
            inputAsistente.close();
            inputOrganizador.close();
            inputEventos.close();
            inputCategorias.close();
            inputEdicion.close();
            inputTipoRegistro.close();
            inputRegistros.close();
            inputPatrocinios.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cargarCats() {
        try {
            InputStream inputCategorias = getClass()
                    .getResourceAsStream("/datosCSV/2025Categorias.csv");
            if (inputCategorias == null) {
                System.out.println("No se encontro el archivo 2025Categorias.csv");
                return;
            }
            fileReader reader = new fileReader(inputCategorias);
            String[][] csv_categorias = reader.loadFile(sep);
            int categorias_row = reader.cantLineas();

            for (int i = 1; i < categorias_row; i++)
                ICE.altaCategoria(csv_categorias[i][1]);

            inputCategorias.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}