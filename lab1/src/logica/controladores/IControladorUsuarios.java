package logica.controladores;

import java.time.LocalDate;
import java.util.List;

import excepciones.UsuarioNoExiste;
import excepciones.UsuarioNicknameRepetido;
import excepciones.UsuarioEmailRepetido;

import logica.datatypes.DTUsuario;
import logica.datatypes.DTPaquete;
import logica.datatypes.DTPasajero;
import logica.datatypes.DTReserva;
import logica.datatypes.DTUsuario;

public abstract interface IControladorUsuarios {

    public void altaUsuario(DTUsuario usuario) throws UsuarioNicknameRepetido, UsuarioEmailRepetido;
    public DTUsuario getUsuario(String nickname) throws UsuarioNoExiste;
    public List<String> listarUsuarios();
    public List<DTUsuario> getDTUsuarios();
    
    public List<String> listarInstituciones();
}
