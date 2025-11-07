package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;

import publicar.EdicionNoExiste_Exception;
import publicar.EventoNoExiste_Exception;
import publicar.TipoRegistroYaExiste_Exception;
import publicar.DtEdicion;
import publicar.DtEvento;
import publicar.DtTipoRegistro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/altaTipoRegistro")
public class AltaTipoRegistro extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public AltaTipoRegistro() {
    	super();
    }
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
        
        // Verificar sesión
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            // Obtener parámetros del formulario
            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");
            String costo = request.getParameter("costo");
            String cupos = request.getParameter("cupos");
            String edicion = request.getParameter("edicion");
            String evento = request.getParameter("evento");
            
            // Validaciones del lado del servidor
            List<String> errores = new ArrayList<>();
            
            if (nombre == null || nombre.trim().isEmpty()) {
                errores.add("El nombre del evento es obligatorio");
            }
            
            if (descripcion == null || descripcion.trim().isEmpty()) {
                errores.add("La descripción es obligatoria");
            }
            
            if (costo== null || costo.trim().isEmpty()) {
                errores.add("El costo es obligatorio");
            }
            
            if (cupos == null || cupos.trim().isEmpty()) {
                errores.add("Los Cupos son obligatorios");
            }
            try {
            
            	if (Float.valueOf(costo) < 0) {
            		errores.add("El costo no puede ser menor a 0");
            	}
            
            	if (Integer.valueOf(cupos) <= 0) {
            		errores.add("Los cupos no pueden ser menores a 1");
            	}
            } catch(Exception e) {
            	errores.add("Los campos costo y cupos deben ser numeros");
            }
            
            
            
            if (!errores.isEmpty()) {
                request.setAttribute("evento", evento);
                request.setAttribute("edicion", edicion);
                request.setAttribute("errores", errores);
                request.setAttribute("nombre", nombre);
                request.setAttribute("descripcion", descripcion);
                request.setAttribute("costo", costo);
                request.setAttribute("cupos", cupos);
                
                request.getRequestDispatcher("/WEB-INF/tipoRegistro/altaTipoRegistro.jsp").forward(request, response);
                return;
            }
            
            
            
            // Crear DtTipoRegistro
            
            DtTipoRegistro dtTipoRegistro = new DtTipoRegistro();
            dtTipoRegistro.setNombre(nombre);
            dtTipoRegistro.setDescripcion(descripcion);
            float costo_float = Float.valueOf(costo);
            dtTipoRegistro.setCosto(costo_float);
            int cupos_int = Integer.valueOf(cupos);
            dtTipoRegistro.setCupo(cupos_int);
            dtTipoRegistro.setEdicion(edicion);
            
            // Intentar dar de alta el tipo de registro
            String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
    		publicar.WebServices port = service.getWebServicesPort();
    		((BindingProvider) port)
    			.getRequestContext()
    			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
            port.altaTipoRegistro(dtTipoRegistro);
            
            // Éxito: redirigir con mensaje
            request.getSession().setAttribute("mensajeExito", 
                "El tipo de registro '" + nombre + "para la edicion" + edicion +"' ha sido creado exitosamente");
            response.sendRedirect(request.getContextPath() + "/home");
            
        } catch (TipoRegistroYaExiste_Exception e) {
            // El tipo de registro ya existe
            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");
            String cupos = request.getParameter("cupos");
            String costo = request.getParameter("costo");
            String evento = request.getParameter("evento");
            String edicion =  request.getParameter("edicion");
            
            
            request.setAttribute("errorNombre", "Ya existe un tipo de registro con este nombre");
            request.setAttribute("nombre", nombre);
            request.setAttribute("descripcion", descripcion);
            request.setAttribute("costo", costo);
            request.setAttribute("cupos", cupos);
            request.setAttribute("evento", evento);
            request.setAttribute("edicion", edicion);
            
            
            
            request.getRequestDispatcher("/WEB-INF/tipoRegistro/altaTipoRegistro.jsp").forward(request, response);
            
        } catch (EdicionNoExiste_Exception e) {
        	// El tipo de registro ya existe
            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");
            String cupos = request.getParameter("cupos");
            String costo = request.getParameter("costo");
            
            request.setAttribute("errorEdicion", "No existe la edicion seleccionada");
            request.setAttribute("nombre", nombre);
            request.setAttribute("descripcion", descripcion);
            request.setAttribute("costo", costo);
            request.setAttribute("cupos", cupos);
            
            
            request.getRequestDispatcher("/WEB-INF/tipoRegistro/altaTipoRegistro.jsp").forward(request, response);
            
        } catch (Exception e) {
            // Error inesperado
            e.printStackTrace();
            request.setAttribute("errorGeneral", "Ocurrió un error al crear el tipo de registro: " + e.getMessage());
            String evento = (String) request.getAttribute("evento");
            String edicion = (String) request.getAttribute("edicion");
            request.setAttribute("evento", evento);
            request.setAttribute("edicion", edicion);
            request.getRequestDispatcher("/WEB-INF/tipoRegistro/altaTipoRegistro.jsp").forward(request, response);
        }
    }
	
	/*
	 * NOTE: No recuerdo si esto lo haciamos asi o que onda
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		String edicion = req.getParameter("edicion");
		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
		try {
			DtEdicion dt_edicion = port.getEdicion(edicion);
			DtEvento dt_evento = port.getEvento(dt_edicion.getEvento());

			req.setAttribute("edicion", edicion);
			req.setAttribute("evento", dt_evento.getNombre());

			req.getRequestDispatcher("/WEB-INF/tipoRegistro/altaTipoRegistro.jsp").forward(req, resp);
		} catch (EventoNoExiste_Exception e) {
			session.setAttribute("error", "EventoNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		} catch (EdicionNoExiste_Exception e) {
			session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		}
	}
}