package com.eventosuy.model.controladores;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.eventosuy.exceptions.AsistenteNoExiste;
import com.eventosuy.exceptions.CodigoIncorrecto;
import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.exceptions.InstitucionNoExiste;
import com.eventosuy.exceptions.InstitucionYaExiste;
import com.eventosuy.exceptions.OrganizadorNoExiste;
import com.eventosuy.exceptions.PatrocinioNoExiste;
import com.eventosuy.exceptions.RegistroNoExiste;
import com.eventosuy.exceptions.RegistroYaExiste;
import com.eventosuy.exceptions.TipoRegistroNoExiste;
import com.eventosuy.exceptions.TipoRegistroSinCupo;
import com.eventosuy.exceptions.UsuarioEmailRepetido;
import com.eventosuy.exceptions.UsuarioNicknameRepetido;
import com.eventosuy.exceptions.UsuarioNoExiste;

import com.eventosuy.model.Asistente;
import com.eventosuy.model.Edicion;
import com.eventosuy.model.Institucion;
import com.eventosuy.model.ManejadorEventos;
import com.eventosuy.model.ManejadorUsuarios;
import com.eventosuy.model.Organizador;
import com.eventosuy.model.Patrocinio;
import com.eventosuy.model.Registro;
import com.eventosuy.model.TipoRegistro;
import com.eventosuy.model.Usuario;

import com.eventosuy.model.datatypes.DTAsistente;
import com.eventosuy.model.datatypes.DTInstitucion;
import com.eventosuy.model.datatypes.DTOrganizador;
import com.eventosuy.model.datatypes.DTRegistro;
import com.eventosuy.model.datatypes.DTUsuario;

public class ControladorUsuarios implements IControladorUsuarios {
    public ControladorUsuarios() {
    }

    public void altaUsuario(DTUsuario usuario) throws UsuarioNicknameRepetido, UsuarioEmailRepetido, InstitucionNoExiste {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        try {
            DTUsuario nicknameRepetido = getUsuario(usuario.getNickname());
            if (nicknameRepetido != null) {
                throw new UsuarioNicknameRepetido(usuario.getNickname());
            }
        } catch (UsuarioNoExiste e) {
        }
        try {
            DTUsuario emailRepetido = getUsuarioConEmail(usuario.getEmail());
            if (emailRepetido != null) {
                throw new UsuarioEmailRepetido(usuario.getEmail());
            }
        } catch (UsuarioNoExiste e) {
        }
        // Ni el nickname ni el email están en uso, podemos dar de alta al usuario
        if (usuario instanceof DTAsistente) {
        	String nomInstitucion = ((DTAsistente) usuario).getInstitucion();
        	if (nomInstitucion != null) {
				Institucion institucion = manejadorUsuarios.getInstitucion(nomInstitucion);
				if (institucion == null)
					throw new InstitucionNoExiste(nomInstitucion);
        	}
        	Asistente asistente = new Asistente((DTAsistente) usuario);
            manejadorUsuarios.addAsistente(asistente);
        } else if (usuario instanceof DTOrganizador) {
        	Organizador organizador = new Organizador((DTOrganizador) usuario);
            manejadorUsuarios.addOrganizador(organizador);
        }
    }

    public DTUsuario getUsuario(String nickname) throws UsuarioNoExiste {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Usuario usuario = manejadorUsuarios.getAsistente(nickname);
        if (usuario == null) {
            usuario = manejadorUsuarios.getOrganizador(nickname);
        }
        if (usuario == null) {
            throw new UsuarioNoExiste(nickname);
        }
        return usuario.getDT();
    }

    public DTUsuario getUsuarioConEmail(String email) throws UsuarioNoExiste {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Usuario usuario = manejadorUsuarios.getAsistenteConEmail(email);
        if (usuario == null) {
            usuario = manejadorUsuarios.getOrganizadorConEmail(email);
        }
        if (usuario == null) {
            throw new UsuarioNoExiste(email);
        }
        return usuario.getDT();
    }

    public List<String> listarUsuarios() {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();

        Asistente[] usuarios = manejadorUsuarios.getAsistentes();
        List<String> ret = new ArrayList<>();
        if (usuarios != null) {
            for (Asistente asistente : usuarios) {
                ret.add(asistente.getNickname());
            }
        }

        Organizador[] organizadores = manejadorUsuarios.getOrganizadores();
        if (organizadores != null) {
            for (Organizador organizador : organizadores) {
                ret.add(organizador.getNickname());
            }
        }
        return ret;
    }

    public List<DTUsuario> listarDTUsuarios() {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();

        Asistente[] usuarios = manejadorUsuarios.getAsistentes();
        List<DTUsuario> ret = new ArrayList<>();
        if (usuarios != null) {
            for (Asistente asistente : usuarios) {
                ret.add(asistente.getDT());
            }
        }

        Organizador[] organizadores = manejadorUsuarios.getOrganizadores();
        if (organizadores != null) {
            for (Organizador organizador : organizadores) {
                ret.add(organizador.getDT());
            }
        }
        return ret;
    }

    public void altaInstitucion(DTInstitucion institucion) throws InstitucionYaExiste {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Institucion institucionExistente = manejadorUsuarios.getInstitucion(institucion.getNombre());
        if (institucionExistente != null) {
            throw new InstitucionYaExiste(institucion.getNombre());
        }

        manejadorUsuarios.addInstitucion(new Institucion(institucion));
    }

    public DTInstitucion getInstitucion(String nombre) throws InstitucionNoExiste {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Institucion institucion = manejadorUsuarios.getInstitucion(nombre);
        if (institucion == null) {
            throw new InstitucionNoExiste(nombre);
        }

        return institucion.getDT();
    }

    public List<String> listarInstituciones() {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Institucion[] instituciones = manejadorUsuarios.getInstituciones();
        List<String> ret = new ArrayList<>();
        if (instituciones == null) {
            return ret;
        }
        for (Institucion institucion : instituciones) {
            ret.add(institucion.getNombre());
        }
        return ret;
    }

    public List<String> listarOrganizadores() {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Organizador[] organizadores = manejadorUsuarios.getOrganizadores();
        List<String> ret = new ArrayList<>();
        if (organizadores == null)
            return ret;

        for (Organizador organizador : organizadores)
            ret.add(organizador.getNickname());

        return ret;
    }

    public List<String> listarAsistentes() {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Asistente[] asistentes = manejadorUsuarios.getAsistentes();
        List<String> ret = new ArrayList<>();
        if (asistentes == null)
            return ret;

        for (Asistente asistente : asistentes)
            ret.add(asistente.getNickname());

        return ret;
    }

    public List<String> listarRegistrosDe(String nickname) {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Asistente asistente = manejadorUsuarios.getAsistente(nickname);
        if (asistente == null)
            return new ArrayList<>();

        return new ArrayList<>(asistente.getRegistros().keySet());
    }

    public DTOrganizador getOrganizador(String nickname) throws OrganizadorNoExiste {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Organizador organizador = manejadorUsuarios.getOrganizador(nickname);

        return organizador != null ? organizador.getDT() : null;
    }

    public DTRegistro getRegistro(String nickname, String nombreEdicion) throws UsuarioNoExiste, RegistroNoExiste {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Asistente asistente = manejadorUsuarios.getAsistente(nickname);
        if (asistente == null)
            throw new UsuarioNoExiste(nickname);

        DTRegistro reg = asistente.getDTRegistro(nombreEdicion);
        if (reg == null){
            throw new RegistroNoExiste(nickname, nombreEdicion);
        }
        return reg;
    }

    public void registrarUsuarioAEvento(DTRegistro registro)
            throws EdicionNoExiste, TipoRegistroNoExiste, AsistenteNoExiste, RegistroYaExiste, TipoRegistroSinCupo, PatrocinioNoExiste, CodigoIncorrecto {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        ManejadorEventos manejadorEventos = ManejadorEventos.getInstancia();
        
        String asistente = registro.getAsistente();
        String edicion = registro.getEdicion();
        String tipoRegistro = registro.getTipoRegistro();

        Asistente asistente_obj = manejadorUsuarios.getAsistente(asistente);
        if (asistente_obj == null)
            throw new AsistenteNoExiste(asistente);

        Edicion edicion_obj = manejadorEventos.getEdicion(edicion);
        if (edicion_obj == null)
            throw new EdicionNoExiste(edicion);

        TipoRegistro tipoRegistro_obj = edicion_obj.getTipoRegistroObj(tipoRegistro);
        if (tipoRegistro_obj == null)
            throw new TipoRegistroNoExiste(tipoRegistro);
        if (tipoRegistro_obj.getAnotados() >= tipoRegistro_obj.getCupo())
        	throw new TipoRegistroSinCupo(tipoRegistro, edicion);

        Patrocinio patrocinio_obj = null;
        if (registro.getNombreInstitucion() != null) {
			patrocinio_obj = tipoRegistro_obj.getPatrocinio(registro.getNombreInstitucion());
			if (patrocinio_obj == null) {
				throw new PatrocinioNoExiste(registro.getNombreInstitucion(), tipoRegistro_obj.getNombre());
			}
			if (!patrocinio_obj.getCodigo().equals(registro.getCodigo())) {
				throw new CodigoIncorrecto(registro.getTipoRegistro(), registro.getCodigo());
			}
        }

        Set<String> ediciones = asistente_obj.getRegistros().keySet();
        Set<String> asistentes = edicion_obj.getRegistros().keySet();

        for (String nomEdicion : ediciones)
            if (nomEdicion.equals(edicion))
                throw new RegistroYaExiste(edicion, asistente);

        for (String nickAsist : asistentes)
            if (nickAsist.equals(asistente))
                throw new RegistroYaExiste(edicion, asistente);

        Registro registro_obj = new Registro(registro);

        asistente_obj.addRegistro(registro_obj);
        edicion_obj.addRegistro(registro_obj);
        tipoRegistro_obj.addRegistro(registro_obj);
        if (patrocinio_obj != null) {
			patrocinio_obj.addRegistro(registro_obj);
        }
    }

    public void modificarUsuario(DTUsuario usuario) {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        Usuario usuario_obj = null;
        if (usuario instanceof DTAsistente) {
            usuario_obj = manejadorUsuarios.getAsistente(usuario.getNickname());
            if (usuario_obj != null) {
                usuario_obj = (Asistente) usuario_obj;
                ((Asistente) usuario_obj).modificar((DTAsistente) usuario);
            }
        } else if (usuario instanceof DTOrganizador) {
            usuario_obj = manejadorUsuarios.getOrganizador(usuario.getNickname());
            if (usuario_obj != null) {
                usuario_obj = (Organizador) usuario_obj;
                ((Organizador) usuario_obj).modificar((DTOrganizador) usuario);
            }
        }
    }
}
