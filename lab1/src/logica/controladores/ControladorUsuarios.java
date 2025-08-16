package logica.controladores;

import java.util.ArrayList;
import java.util.List;

import excepciones.UsuarioNoExiste;
import excepciones.UsuarioNicknameRepetido;
import excepciones.UsuarioEmailRepetido;
import excepciones.InstitucionYaExiste;
import excepciones.InstitucionNoExiste;

import logica.ManejadorUsuarios;
import logica.Usuario;
import logica.Asistente;
import logica.Organizador;
import logica.Institucion;

import logica.datatypes.DTUsuario;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTInstitucion;

public class ControladorUsuarios implements IControladorUsuarios {
    public ControladorUsuarios() {
    }

    public void altaUsuario(DTUsuario usuario) throws UsuarioNicknameRepetido, UsuarioEmailRepetido {
        ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
        try {
            DTUsuario nicknameRepetido = getUsuario(usuario.getNickname());
            if (nicknameRepetido != null) {
                throw new UsuarioNicknameRepetido(usuario.getNickname());
            }
        } catch (UsuarioNoExiste e) {}
        try {
            DTUsuario emailRepetido = getUsuarioConEmail(usuario.getEmail());
            if (emailRepetido != null) {
                throw new UsuarioEmailRepetido(usuario.getEmail());
            }
        } catch (UsuarioNoExiste e) {}
        // Ni el nickname ni el email están en uso, podemos dar de alta al usuario
        if (usuario instanceof DTAsistente) {
            manejadorUsuarios.addAsistente(new Asistente((DTAsistente) usuario));
        } else if (usuario instanceof DTOrganizador) {
            manejadorUsuarios.addOrganizador(new Organizador((DTOrganizador) usuario));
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
        if (usuarios == null) {
            return ret;
        }
        for (Asistente asistente : usuarios) {
            ret.add(asistente.getNickname());
        }

        Organizador[] organizadores = manejadorUsuarios.getOrganizadores();
        for (Organizador organizador : organizadores) {
            ret.add(organizador.getNickname());
        }
        return ret;
    }

    /*
    public List<DTUsuario> getDTUsuarios() {
        //TODO
    }
    */
    
    public void altaInstitucion(DTInstitucion institucion) throws InstitucionYaExiste {
    	ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
    	Institucion institucionExistente = manejadorUsuarios.getInstitucion(institucion.getNombre());
    	if(institucionExistente != null) {
    		throw new InstitucionYaExiste(institucion.getNombre());
    	}
    	
    	manejadorUsuarios.addInstitucion(new Institucion(institucion));
    }
    
    public DTInstitucion getInstitucion(String nombre) throws InstitucionNoExiste {
    	ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
    	Institucion institucion = manejadorUsuarios.getInstitucion(nombre);
    	if(institucion == null) {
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
        for (Institucion institucion: instituciones) {
            ret.add(institucion.getNombre());
        }
        return ret;
    }
}