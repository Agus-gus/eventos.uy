package com.eventosuy.model.controladores;

import java.util.List;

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
import com.eventosuy.model.datatypes.DTInstitucion;
import com.eventosuy.model.datatypes.DTOrganizador;
import com.eventosuy.model.datatypes.DTUsuario;
import com.eventosuy.model.datatypes.DTRegistro;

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
    public List<DTUsuario> listarDTUsuarios();
    public List<String> listarRegistrosDe(String nickname);

    public void registrarUsuarioAEvento(DTRegistro registro) throws EdicionNoExiste, TipoRegistroNoExiste, AsistenteNoExiste, RegistroYaExiste, TipoRegistroSinCupo, PatrocinioNoExiste, CodigoIncorrecto;
    public void modificarUsuario(DTUsuario usuario);
}
