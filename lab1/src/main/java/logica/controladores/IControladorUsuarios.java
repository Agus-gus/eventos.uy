package logica.controladores;

import java.util.List;

import excepciones.AsistenteNoExiste;
import excepciones.CodigoIncorrecto;
import excepciones.EdicionNoExiste;
import excepciones.InstitucionNoExiste;
import excepciones.InstitucionYaExiste;
import excepciones.OrganizadorNoExiste;
import excepciones.PatrocinioNoExiste;
import excepciones.RegistroNoExiste;
import excepciones.RegistroYaExiste;
import excepciones.TipoRegistroNoExiste;
import excepciones.TipoRegistroSinCupo;
import excepciones.UsuarioEmailRepetido;
import excepciones.UsuarioNicknameRepetido;
import excepciones.UsuarioNoExiste;
import logica.datatypes.DTInstitucion;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTUsuario;
import logica.datatypes.DTRegistro;

public abstract interface IControladorUsuarios {

    public void altaInstitucion(DTInstitucion institucion) throws InstitucionYaExiste;
    public void altaUsuario(DTUsuario usuario) throws UsuarioNicknameRepetido, UsuarioEmailRepetido, InstitucionNoExiste;

    public DTInstitucion getInstitucion(String nombre) throws InstitucionNoExiste;
    public DTOrganizador getOrganizador(String nickname) throws OrganizadorNoExiste;
    public DTUsuario getUsuario(String nickname) throws UsuarioNoExiste;
    public DTUsuario getUsuarioEmail(String email) throws UsuarioNoExiste;
    public DTRegistro getRegistro(String asistente, String registro) throws UsuarioNoExiste, RegistroNoExiste;

    public List<String> listarAsistentes();
    public List<String> listarInstituciones();
    public List<String> listarOrganizadores();
    public List<String> listarUsuarios();
    public List<DTUsuario> listarDTUsuarios();
    public List<String> listarRegistrosDe(String nickname);

    public void registrarUsuarioAEvento(DTRegistro registro) throws EdicionNoExiste, TipoRegistroNoExiste, AsistenteNoExiste, RegistroYaExiste, TipoRegistroSinCupo, PatrocinioNoExiste, CodigoIncorrecto;
    public void modificarUsuario(DTUsuario usuario);
    public void confirmarAsistencia(String nickname, String edicion) throws EdicionNoExiste, UsuarioNoExiste;
    public void seguir(String seguidor, String seguido) throws UsuarioNoExiste;
    public void dejarSeguir(String seguidor, String seguido) throws UsuarioNoExiste;
}
