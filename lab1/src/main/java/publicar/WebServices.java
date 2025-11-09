package publicar;

import logica.controladores.Factory;
import logica.controladores.IControladorUsuarios;
import logica.controladores.IControladorEventos;
import logica.datatypes.*;
import excepciones.*;

import java.util.ArrayList;
import java.io.IOException;
import java.util.Properties;
import java.io.File;
import java.io.FileInputStream;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.ParameterStyle;
import jakarta.jws.soap.SOAPBinding.Style;
import jakarta.xml.ws.Endpoint;

@WebService
@SOAPBinding(style = Style.RPC, parameterStyle = ParameterStyle.WRAPPED)
public class WebServices {

    private Endpoint endpoint = null;

    // Constructor
    public WebServices() {
    }

    // Operaciones las cuales quiero publicar

    @WebMethod(exclude = true)
    public void publicar() {
    	String url = "http://localhost:9128/webservices"; // default url
    	
    	 // Path to ~/.m2/config.properties
        String userHome = System.getProperty("user.home");
        File configFile = new File(userHome, ".m2/config.properties");
        
    	Properties props = new Properties();
        try (FileInputStream input = new FileInputStream(configFile)) {
            props.load(input);
			String host = props.getProperty("service.host");
			String port = props.getProperty("service.port");
			String path = props.getProperty("service.path");

			url = "http://" + host + ":" + port + path;
        } catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        System.out.println("Publicando servicio en: " + url);

        endpoint = Endpoint.publish(url, this);
        System.out.println("Endpoint published? " + endpoint.isPublished());
    }

    @WebMethod(exclude = true)
    public Endpoint getEndpoint() {
	return endpoint;
    }

    //////////////////////////////////////
    // OPERACIONES IControladorUsuarios //
    //////////////////////////////////////

	@WebMethod
	public void altaInstitucion(DTInstitucion institucion) throws InstitucionYaExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ICU.altaInstitucion(institucion);
	}

	@WebMethod
	public void altaUsuario(DTUsuario usuario) throws UsuarioEmailRepetido, UsuarioNicknameRepetido, InstitucionNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ICU.altaUsuario(usuario);
	}

	@WebMethod
	public DTInstitucion getInstitucion(String nombre) throws InstitucionNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		return ICU.getInstitucion(nombre);
	}

	@WebMethod
	public DTUsuario getUsuario(String nickname) throws UsuarioNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		return ICU.getUsuario(nickname);
	}
	
	@WebMethod
	public DTOrganizador getOrganizador(String nickname) throws OrganizadorNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		return ICU.getOrganizador(nickname);
	}

	@WebMethod
	public DTUsuario getUsuarioEmail(String email) throws UsuarioNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		return ICU.getUsuarioEmail(email);
	}

	@WebMethod
	public DTRegistro getRegistro(String asistente, String registro) throws UsuarioNoExiste, RegistroNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		return ICU.getRegistro(asistente, registro);
	}

	@WebMethod
	public String[] listarAsistentes() {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ArrayList<String> lista = (ArrayList<String>) ICU.listarAsistentes();
		return lista.toArray(new String[0]);
	}

	@WebMethod
	public String[] listarInstituciones() {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ArrayList<String> lista = (ArrayList<String>) ICU.listarInstituciones();
		return lista.toArray(new String[0]);
	}

	@WebMethod
	public String[] listarOrganizadores() {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ArrayList<String> lista = (ArrayList<String>) ICU.listarOrganizadores();
	    return lista.toArray(new String[0]);
	}

	@WebMethod
	public String[] listarUsuarios() {
	    IControladorUsuarios ICU = Factory.getIControladorUsuarios();
	    ArrayList<String> lista = (ArrayList<String>) ICU.listarUsuarios();
	    return lista.toArray(new String[0]);
	}

	@WebMethod
	public DTUsuario[] listarDTUsuarios() {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ArrayList<DTUsuario> usuarios = (ArrayList<DTUsuario>) ICU.listarDTUsuarios();
		usuarios = usuarios != null ? usuarios : new ArrayList<>();
		DTUsuario[] array = new DTUsuario[usuarios.size()];
		array = usuarios.toArray(array);
		return array;
	}

	@WebMethod
	public String[] listarRegistrosDe(String nickname) {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ArrayList<String> lista = (ArrayList<String>) ICU.listarRegistrosDe(nickname);
		return lista.toArray(new String[0]);
	}

	@WebMethod
	public void registrarUsuarioAEvento(DTRegistro registro) throws EdicionNoExiste, TipoRegistroNoExiste, AsistenteNoExiste, RegistroYaExiste, TipoRegistroSinCupo, PatrocinioNoExiste, CodigoIncorrecto {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ICU.registrarUsuarioAEvento(registro);
	}

	@WebMethod
	public void modificarUsuario(DTUsuario usuario) throws UsuarioNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ICU.modificarUsuario(usuario);
	}

    ////////////////////////////////////
    // OPERACIONES IControladorEventos //
    ////////////////////////////////////

	@WebMethod
	public void altaEdicion(DTEdicion edicion) throws EdicionYaExiste, OrganizadorNoExiste, EventoNoExiste {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ICE.altaEdicion(edicion);
	}

	@WebMethod
	public void altaEvento(DTEvento evento) throws EventoYaExiste {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ICE.altaEvento(evento);
	}

	@WebMethod
	public void altaTipoRegistro(DTTipoRegistro tipoRegistro) throws TipoRegistroYaExiste, EdicionNoExiste {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ICE.altaTipoRegistro(tipoRegistro);
	}

	@WebMethod
	public void altaPatrocinio(DTPatrocinio patrocinio) throws EdicionNoExiste, InstitucionNoExiste, TipoRegistroNoExiste, CostoRegistrosGratuitos, YaExistePatrocinio {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ICE.altaPatrocinio(patrocinio);
	}

	@WebMethod
	public DTEdicion getEdicion(String nomEdicion) throws EdicionNoExiste {
		IControladorEventos ICE = Factory.getIControladorEventos();
		return ICE.getEdicion(nomEdicion);
	}

	@WebMethod
	public DTEvento getEvento(String nomEvento) throws EventoNoExiste {
		IControladorEventos ICE = Factory.getIControladorEventos();
		return ICE.getEvento(nomEvento);
	}

	@WebMethod
	public DTTipoRegistro getTipoRegistro(String nomEdicion, String tipoReg) throws EdicionNoExiste, TipoRegistroNoExiste {
		IControladorEventos ICE = Factory.getIControladorEventos();
		return ICE.getTipoRegistro(nomEdicion, tipoReg);
	}

	@WebMethod
	public DTPatrocinio getPatrocinio(String nomEdicion, String nomPatrocinio) throws EdicionNoExiste, PatrocinioNoExiste {
		IControladorEventos ICE = Factory.getIControladorEventos();
		return ICE.getPatrocinio(nomEdicion, nomPatrocinio);
	}

	@WebMethod
	public String[] listarEventos() {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ArrayList<String> lista = (ArrayList<String>) ICE.listarEventos();
		return lista.toArray(new String[0]);
	}

	@WebMethod
	public String[] listarEdiciones() {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ArrayList<String> lista = (ArrayList<String>) ICE.listarEdiciones();
		return lista.toArray(new String[0]);
	}

	@WebMethod
	public String[] listarCategorias() {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ArrayList<String> lista = (ArrayList<String>) ICE.listarCategorias();
		return lista.toArray(new String[0]);
	}

	@WebMethod
	public DTEvento[] listarDTEventos() {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ArrayList<DTEvento> eventos = (ArrayList<DTEvento>) ICE.listarDTEventos();
		eventos = eventos != null ? eventos : new ArrayList<>();
		DTEvento[] array = new DTEvento[eventos.size()];
		array = eventos.toArray(array);
		return array;
	}

	@WebMethod
	public void setEstado(String nombre_edicion, String estado) throws EdicionNoExiste, EstadoNoExiste {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ICE.setEstado(nombre_edicion, estado);
	}

	@WebMethod
	public void confirmarAsistencia(String nicknameAsistente, String nombre_edicion) throws EdicionNoExiste, UsuarioNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ICU.confirmarAsistencia(nicknameAsistente, nombre_edicion);
	}

	@WebMethod
	public void finalizarEvento(String nombre_evento) throws EventoNoExiste {
		IControladorEventos ICE = Factory.getIControladorEventos();
		ICE.finalizarEvento(nombre_evento);
	}

	@WebMethod
	public void seguir(String seguidor, String seguido) throws UsuarioNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ICU.seguir(seguidor, seguido);
	}

	@WebMethod
	public void dejarSeguir(String seguidor, String seguido) throws UsuarioNoExiste {
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		ICU.dejarSeguir(seguidor, seguido);
	}
}