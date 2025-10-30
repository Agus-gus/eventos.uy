package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import excepciones.AsistenteNoExiste;
import excepciones.CodigoIncorrecto;
import excepciones.EdicionNoExiste;
import excepciones.EventoNoExiste;
import excepciones.PatrocinioNoExiste;
import excepciones.RegistroYaExiste;
import excepciones.TipoRegistroNoExiste;
import excepciones.TipoRegistroSinCupo;
import logica.enums.EstadoSesion;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTTipoRegistro;
import logica.datatypes.DTUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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
			response.sendRedirect("/eventos-uy/home");
			return;
		}
		
		DTUsuario usuario = (DTUsuario) session.getAttribute("usuario");
		if (!(usuario instanceof DTAsistente)) {
			response.sendRedirect("/eventos-uy/home");
			return;
		}
		
		IControladorEventos ICE = Factory.getIControladorEventos();
		List<String> eventos = ICE.listarEventos();
		request.setAttribute("lista_eventos", eventos);

	    String evento_param = request.getParameter("evento");
	    String edicion_param = request.getParameter("edicion");

	    if (evento_param != null) {
	        try {
	            DTEvento evento = ICE.getEvento(evento_param);
	            List<String> ediciones = evento.getEdiciones();
	            request.setAttribute("lista_ediciones", ediciones);
	        } catch (EventoNoExiste e) {
	            request.setAttribute("error", "El evento especificado no existe");
	            response.sendRedirect("/eventos-uy/home");
	            return;
	        }
	    }
	    
	    if (edicion_param != null) {
	        try {
	            DTEdicion edicion = ICE.getEdicion(edicion_param);
	            List<String> tiposRegistro = edicion.getTiposRegistro();
	            request.setAttribute("lista_tipos_registro", tiposRegistro);
	        } catch (EdicionNoExiste e) {
	            request.setAttribute("error", "La edición especificada no existe");
	            response.sendRedirect("/eventos-uy/home");
	            return;
	        }
	    }                                    
		
		request.getRequestDispatcher("/WEB-INF/alta-registro/alta-registro.jsp").forward(request, response);
	}

    private void getEdicionesAjax(String nombreEvento, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            IControladorEventos ICE = Factory.getIControladorEventos();
            DTEvento evento = ICE.getEvento(nombreEvento);
            List<String> ediciones = evento.getEdiciones();
            
            StringBuilder json = new StringBuilder();
            json.append("{\"ediciones\": [");
            for (int i = 0; i < ediciones.size(); i++) {
				DTEdicion dtEdicion = ICE.getEdicion(ediciones.get(i));
				if (LocalDate.parse(dtEdicion.getFechaFin()).isAfter(LocalDate.now())) {
					json.append("\"").append(ediciones.get(i).replace("\"", "\\\"")).append("\"");
					if (i < ediciones.size() - 1) {
						json.append(",");
					}
				}
            }
            json.append("]}");
            
            response.getWriter().write(json.toString());
        } catch (EventoNoExiste e) {
            response.getWriter().write("{\"ediciones\": [], \"error\": \"Evento no encontrado\"}");
        }
    }

    private void getTiposRegistroAjax(String nombreEdicion, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            IControladorEventos ICE = Factory.getIControladorEventos();
            DTEdicion edicion = ICE.getEdicion(nombreEdicion);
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
        } catch (EdicionNoExiste e) {
            response.getWriter().write("{\"tiposRegistro\": [], \"error\": \"Edición no encontrada\"}");
        }
    }
    
    private void getPrecioAjax(String nombreEdicion, String nombreTipoRegistro, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            IControladorEventos ICE = Factory.getIControladorEventos();
            DTTipoRegistro tipoRegistro = ICE.getTipoRegistro(nombreEdicion, nombreTipoRegistro);
            float precio = tipoRegistro.getCosto();
            
            // Build JSON response
            String json = "{\"precio\": " + precio + "}";
            response.getWriter().write(json);
        } catch (EdicionNoExiste e) {
            response.getWriter().write("{\"precio\": null, \"error\": \"Edición no encontrada\"}");
        } catch (TipoRegistroNoExiste e) {
            response.getWriter().write("{\"precio\": null, \"error\": \"Tipo de registro no encontrado\"}");
        }
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		
		if (session == null) {
			response.sendRedirect("/eventos-uy/home");
			return;
		}
		
		EstadoSesion estado_sesion = (EstadoSesion) session.getAttribute("estado_sesion");
		if (estado_sesion == null || !estado_sesion.equals(EstadoSesion.LOGIN_CORRECTO)) {
			response.sendRedirect("/eventos-uy/home");
			return;
		}
		
		DTUsuario usuario = (DTUsuario) session.getAttribute("usuario");
		if (!(usuario instanceof DTAsistente)) {
			response.sendRedirect("/eventos-uy/home");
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
		
		DTAsistente asistente = (DTAsistente) usuario;
		String nicknameAsistente = asistente.getNickname();
		
		DTRegistro registro = new DTRegistro();
		registro.setAsistente(nicknameAsistente);
		registro.setEdicion(edicion);
		registro.setTipoRegistro(tipoRegistro);
		registro.setFechaAlta(LocalDate.now());
		
		if (formaRegistro.equals("patrocinio")) {
			if (codigoPatrocinio == null || codigoPatrocinio.trim().isEmpty()) {
				request.setAttribute("error", "El código de patrocinio es obligatorio");
				doGet(request, response);
				return;
			}
			
			registro.setNombreInstitucion(asistente.getInstitucion());

			registro.setCodigo(codigoPatrocinio);
		}
		
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		IControladorEventos ICE = Factory.getIControladorEventos();
		
		try {
			DTTipoRegistro tipo_registro = ICE.getTipoRegistro(edicion, tipoRegistro);
			float costo = formaRegistro.equals("patrocinio") ? 0 : tipo_registro.getCosto();
			registro.setCosto(costo);
			
			ICU.registrarUsuarioAEvento(registro);
			response.sendRedirect("/eventos-uy/home");
		} catch (EdicionNoExiste e) {
			request.setAttribute("error", "La edición seleccionada no existe");
			doGet(request, response);
		} catch (TipoRegistroNoExiste e) {
			request.setAttribute("error", "El tipo de registro seleccionado no existe");
			doGet(request, response);
		} catch (AsistenteNoExiste e) {
			request.setAttribute("error", "Usuario no válido");
			doGet(request, response);
		} catch (RegistroYaExiste e) {
			request.setAttribute("error", "Ya está registrado en esta edición");
			doGet(request, response);
		} catch (TipoRegistroSinCupo e) {
			request.setAttribute("error", "El tipo de registro seleccionado no tiene cupos disponibles");
			doGet(request, response);
		} catch (PatrocinioNoExiste e) {
			request.setAttribute("error", "El usuario no esta asociado a una institucino que patrocine el tipo de registro.");
			doGet(request, response);
		} catch (CodigoIncorrecto e) {
			request.setAttribute("error", "El código de patrocinio ingresado no es válido");
			doGet(request, response);
		}
	}
}