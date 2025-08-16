package logica.controladores;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import excepciones.UsuarioNoExiste;
import excepciones.UsuarioNicknameRepetido;
import excepciones.UsuarioEmailRepetido;

public class ControladorUsuarios implements IControladorUsuarios {
    public ControladorUsuarios() {
    }

    public void altaUsuario(DTUsuario usuario) throws UsuarioNicknameRepetido, UsuarioEmailRepetido {
        ManejadorUsuarios manejadorUsuarios = new ManejadorUsuarios();
        try {
            Usuario nicknameRepetido = getUsuario(usuario.getNickname());
            if (nicknameRepetido != null) {
                throw new UsuarioNicknameRepetido();
            }
        } catch (UsuarioNoExiste e) {}
        try {
            Usuario emailRepetido = getUsuarioConEmail(usuario.getEmail());
            if (emailRepetido != null) {
                throw new UsuarioEmailRepetido();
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
        ManejadorUsuarios manejadorUsuarios = new ManejadorUsuarios();
        Usuario usuario = manejadorUsuarios.getAsistente(nickname);
        if (usuario == null) {
            usuario = manejadorUsuarios.getOrganizador(nickname);
        }
        if (usuario == null) {
            throw new UsuarioNoExiste();
        }
        return usuario.getDT();
    }

    public DTUsuario getUsuarioConEmail(String email) throws UsuarioNoExiste {
        ManejadorUsuarios manejadorUsuarios = new ManejadorUsuarios();
        Usuario usuario = manejadorUsuarios.getAsistenteConEmail(email);
        if (usuario == null) {
            usuario = manejadorUsuarios.getOrganizadorConEmail(email);
        }
        if (usuario == null) {
            throw new UsuarioNoExiste();
        }
        return usuario.getDT();
    }

    public List<String> listarUsuarios() {
        ManejadorUsuarios manejadorUsuarios = new ManejadorUsuarios();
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

    public List<DTUsuario> getDTUsuarios() {
        //TODO
    }
}