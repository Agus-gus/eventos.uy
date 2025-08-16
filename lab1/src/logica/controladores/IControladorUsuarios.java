package logica.controladores;

import java.time.LocalDate;
import java.util.List;

import excepciones.UsuarioNoExiste;
import excepciones.UsuarioNicknameRepetido;
import excepciones.UsuarioEmailRepetido;
import excepciones.InstitucionYaExiste;
import excepciones.InstitucionNoExiste;

import logica.datatypes.DTUsuario;
import logica.datatypes.DTInstitucion;

public abstract interface IControladorUsuarios {

    public void altaUsuario(DTUsuario usuario) throws UsuarioNicknameRepetido, UsuarioEmailRepetido;
    public DTUsuario getUsuario(String nickname) throws UsuarioNoExiste;
    public List<String> listarUsuarios();
    //public List<DTUsuario> getDTUsuarios();
    
    public void altaInstitucion(DTInstitucion institucion) throws InstitucionYaExiste;
    public DTInstitucion getInstitucion(String nombre) throws InstitucionNoExiste;
    public List<String> listarInstituciones();
}
