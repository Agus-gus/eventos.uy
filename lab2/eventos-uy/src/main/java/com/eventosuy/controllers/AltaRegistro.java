package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.net.URL;

import publicar.AsistenteNoExiste_Exception;
import publicar.CodigoIncorrecto_Exception;
import publicar.EdicionNoExiste_Exception;
import publicar.EventoNoExiste_Exception;
import publicar.PatrocinioNoExiste_Exception;
import publicar.RegistroYaExiste_Exception;
import publicar.TipoRegistroNoExiste_Exception;
import publicar.TipoRegistroSinCupo_Exception;
import publicar.DtAsistente;
import publicar.DtEdicion;
import publicar.DtEvento;
import publicar.DtRegistro;
import publicar.DtTipoRegistro;
import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/alta-registro")
public class AltaRegistro extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	public AltaRegistro() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();

        String ajaxEvento = request.getParameter("get_ediciones");
        if (ajaxEvento != null) {
            getEdicionesAjax(ajaxEvento, response);
            return;
        }

        String ajaxEdicion = request.getParameter("get_tipos_registro");
        if (ajaxEdicion != null) {
            getTiposRegistroAjax(ajaxEdicion, response);
            return;
        }

        String ajaxEdicionPrecio = request.getParameter("get_precio_edicion");
        String ajaxTipoRegistro = request.getParameter("get_precio_tipo");
        if (ajaxEdicionPrecio != null && ajaxTipoRegistro != null) {
            getPrecioAjax(ajaxEdicionPrecio, ajaxTipoRegistro, response);
            return;
        }

		EstadoSesion estado_sesion = (EstadoSesion) session.getAttribute("estado_sesion");
		if (!estado_sesion.equals(EstadoSesion.LOGIN_CORRECTO)) {
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
			return;
		}
		
		DtUsuario usuario = (DtUsuario) session.getAttribute("usuario");
		if (!(usuario instanceof DtAsistente)) {
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
			return;
		}
		
		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
		List<String> eventos = port.listarEventos().getItem();
		request.setAttribute("lista_eventos", eventos);

	    String evento_param = request.getParameter("evento");
	    String edicion_param = request.getParameter("edicion");

	    if (evento_param != null) {
	        try {
	            DtEvento evento = port.getEvento(evento_param);
	            List<String> ediciones = evento.getEdiciones();
	            request.setAttribute("lista_ediciones", ediciones);
	        } catch (EventoNoExiste_Exception e) {
	            request.setAttribute("error", "El evento especificado no existe");
	            response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	            return;
	        }
	    }
	    
	    if (edicion_param != null) {
	        try {
	            DtEdicion edicion = port.getEdicion(edicion_param);
	            List<String> tiposRegistro = edicion.getTiposRegistro();
	            request.setAttribute("lista_tipos_registro", tiposRegistro);
	        } catch (EdicionNoExiste_Exception e) {
	            request.setAttribute("error", "La edición especificada no existe");
	            response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	            return;
	        }
	    }                                    
		
		request.getRequestDispatcher("/WEB-INF/alta-registro/alta-registro.jsp").forward(request, response);
	}

    private void getEdicionesAjax(String nombreEvento, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
        	String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
    		publicar.WebServices port = service.getWebServicesPort();
    		((BindingProvider) port)
    			.getRequestContext()
    			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
            DtEvento evento = port.getEvento(nombreEvento);
            List<String> ediciones = evento.getEdiciones();
            
            StringBuilder json = new StringBuilder();
            json.append("{\"ediciones\": [");
            for (int i = 0; i < ediciones.size(); i++) {
            	try {
					DtEdicion dtEdicion = port.getEdicion(ediciones.get(i));
					if (LocalDate.parse(dtEdicion.getFechaFin()).isAfter(LocalDate.now())) {
						json.append("\"").append(ediciones.get(i).replace("\"", "\\\"")).append("\"");
						if (i < ediciones.size() - 1) {
							json.append(",");
						}
					}
            	} catch (EdicionNoExiste_Exception err) {
					response.getWriter().write("{\"ediciones\": [], \"error\": \"Edicion no encontrada\"}");
            	}
            }
            json.append("]}");
            
            response.getWriter().write(json.toString());
        } catch (EventoNoExiste_Exception e) {
            response.getWriter().write("{\"ediciones\": [], \"error\": \"Evento no encontrado\"}");
        }
    }

    private void getTiposRegistroAjax(String nombreEdicion, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
        	String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
    		publicar.WebServices port = service.getWebServicesPort();
    		((BindingProvider) port)
    			.getRequestContext()
    			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);;
            DtEdicion edicion = port.getEdicion(nombreEdicion);
            List<String> tiposRegistro = edicion.getTiposRegistro();
            
            StringBuilder json = new StringBuilder();
            json.append("{\"tiposRegistro\": [");
            for (int i = 0; i < tiposRegistro.size(); i++) {
                json.append("\"").append(tiposRegistro.get(i).replace("\"", "\\\"")).append("\"");
                if (i < tiposRegistro.size() - 1) {
                    json.append(",");
                }
            }
            json.append("]}");
            
            response.getWriter().write(json.toString());
        } catch (EdicionNoExiste_Exception e) {
            response.getWriter().write("{\"tiposRegistro\": [], \"error\": \"Edición no encontrada\"}");
        }
    }
    
    private void getPrecioAjax(String nombreEdicion, String nombreTipoRegistro, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
        	String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
    		publicar.WebServices port = service.getWebServicesPort();
    		((BindingProvider) port)
    			.getRequestContext()
    			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
            DtTipoRegistro tipoRegistro = port.getTipoRegistro(nombreEdicion, nombreTipoRegistro);
            float precio = tipoRegistro.getCosto();
            
            // Build JSON response
            String json = "{\"precio\": " + precio + "}";
            response.getWriter().write(json);
        } catch (EdicionNoExiste_Exception e) {
            response.getWriter().write("{\"precio\": null, \"error\": \"Edición no encontrada\"}");
        } catch (TipoRegistroNoExiste_Exception e) {
            response.getWriter().write("{\"precio\": null, \"error\": \"Tipo de registro no encontrado\"}");
        }
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		
		if (session == null) {
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
			return;
		}
		
		EstadoSesion estado_sesion = (EstadoSesion) session.getAttribute("estado_sesion");
		if (estado_sesion == null || !estado_sesion.equals(EstadoSesion.LOGIN_CORRECTO)) {
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
			return;
		}
		
		DtUsuario usuario = (DtUsuario) session.getAttribute("usuario");
		if (!(usuario instanceof DtAsistente)) {
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
			return;
		}
		
		String evento = request.getParameter("evento");
		String edicion = request.getParameter("edicion");
		String tipoRegistro = request.getParameter("tipoRegistro");
		String formaRegistro = request.getParameter("formaRegistro");
		String codigoPatrocinio = request.getParameter("codigo");
		
		if (evento == null || edicion == null || tipoRegistro == null || formaRegistro == null) {
			request.setAttribute("error", "Todos los campos son obligatorios");
			doGet(request, response);
			return;
		}
		
		DtAsistente asistente = (DtAsistente) usuario;
		String nicknameAsistente = asistente.getNickname();
		
		DtRegistro registro = new DtRegistro();
		registro.setAsistente(nicknameAsistente);
		registro.setEdicion(edicion);
		registro.setTipoRegistro(tipoRegistro);
		registro.setFechaAlta(LocalDate.now().toString());
		
		if (formaRegistro.equals("patrocinio")) {
			if (codigoPatrocinio == null || codigoPatrocinio.trim().isEmpty()) {
				request.setAttribute("error", "El código de patrocinio es obligatorio");
				doGet(request, response);
				return;
			}
			
			registro.setNombreInstitucion(asistente.getInstitucion());

			registro.setCodigo(codigoPatrocinio);
		}
		
		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);	
		try {
			DtTipoRegistro tipo_registro = port.getTipoRegistro(edicion, tipoRegistro);
			float costo = formaRegistro.equals("patrocinio") ? 0 : tipo_registro.getCosto();
			registro.setCosto(costo);
			
			port.registrarUsuarioAEvento(registro);
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		} catch (EdicionNoExiste_Exception e) {
			request.setAttribute("error", "La edición seleccionada no existe");
			doGet(request, response);
		} catch (TipoRegistroNoExiste_Exception e) {
			request.setAttribute("error", "El tipo de registro seleccionado no existe");
			doGet(request, response);
		} catch (AsistenteNoExiste_Exception e) {
			request.setAttribute("error", "Usuario no válido");
			doGet(request, response);
		} catch (RegistroYaExiste_Exception e) {
			request.setAttribute("error", "Ya está registrado en esta edición");
			doGet(request, response);
		} catch (TipoRegistroSinCupo_Exception e) {
			request.setAttribute("error", "El tipo de registro seleccionado no tiene cupos disponibles");
			doGet(request, response);
		} catch (PatrocinioNoExiste_Exception e) {
			request.setAttribute("error", "El usuario no esta asociado a una institucino que patrocine el tipo de registro.");
			doGet(request, response);
		} catch (CodigoIncorrecto_Exception e) {
			request.setAttribute("error", "El código de patrocinio ingresado no es válido");
			doGet(request, response);
		}
	}
}