package java.com.eventosuy.model.controladores;

import java.util.List;

import java.com.eventosuy.exceptions.AsistenteNoExiste;
import java.com.eventosuy.exceptions.EdicionNoExiste;
import java.com.eventosuy.exceptions.InstitucionNoExiste;
import java.com.eventosuy.exceptions.InstitucionYaExiste;
import java.com.eventosuy.exceptions.OrganizadorNoExiste;
import java.com.eventosuy.exceptions.RegistroNoExiste;
import java.com.eventosuy.exceptions.RegistroYaExiste;
import java.com.eventosuy.exceptions.TipoRegistroNoExiste;
import java.com.eventosuy.exceptions.TipoRegistroSinCupo;
import java.com.eventosuy.exceptions.UsuarioEmailRepetido;
import java.com.eventosuy.exceptions.UsuarioNicknameRepetido;
import java.com.eventosuy.exceptions.UsuarioNoExiste;
import java.com.eventosuy.model.datatypes.DTInstitucion;
import java.com.eventosuy.model.datatypes.DTOrganizador;
import java.com.eventosuy.model.datatypes.DTRegistro;
import java.com.eventosuy.model.datatypes.DTUsuario;

public abstract interface IControladorUsuarios {

    public void altaInstitucion(DTInstitucion institucion) throws InstitucionYaExiste;
    public void altaUsuario(DTUsuario usuario) throws UsuarioNicknameRepetido, UsuarioEmailRepetido, InstitucionNoExiste;

    public DTInstitucion getInstitucion(String nombre) throws InstitucionNoExiste;
    public DTOrganizador getOrganizador(String nickname) throws OrganizadorNoExiste;
    public DTUsuario getUsuario(String nickname) throws UsuarioNoExiste;
    public DTRegistro getRegistro(String asistente, String registro) throws UsuarioNoExiste, RegistroNoExiste;

    public List<String> listarAsistentes();
    public List<String> listarInstituciones();
    public List<String> listarOrganizadores();
    public List<String> listarUsuarios();
    public List<String> listarRegistrosDe(String nickname);

    public void registrarUsuarioAEvento(DTRegistro registro) throws EdicionNoExiste, TipoRegistroNoExiste, AsistenteNoExiste, RegistroYaExiste, TipoRegistroSinCupo;
    public void modificarUsuario(DTUsuario usuario);
}
