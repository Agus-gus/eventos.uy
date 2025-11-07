package com.eventosuy.controllers;

import java.io.IOException;
import java.net.URL;

import publicar.EdicionNoExiste_Exception;
import publicar.RegistroNoExiste_Exception;
import publicar.UsuarioNoExiste_Exception;
import publicar.DtAsistente;
import publicar.DtEdicion;
import publicar.DtRegistro;
import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/consultaRegistro")
public class ConsultaRegistro extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ConsultaRegistro() {
	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	HttpSession session = req.getSession();
    	DtUsuario usuario = (DtUsuario) session.getAttribute("usuario");

		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
	    
	    try {
	    	String edicion = req.getParameter("edicion");
	    	DtEdicion edicion_dt = port.getEdicion(edicion);
	    	DtRegistro registro = null;
	    	if(usuario instanceof DtAsistente) {
	    		registro = port.getRegistro(usuario.getNickname(), edicion);
	    		req.setAttribute("registro", registro);
	    		
	    	} else {
	    		String asistente = req.getParameter("asistente");
	    		registro = port.getRegistro(asistente, edicion);
	    	}
	    	req.setAttribute("registro", registro);
	        req.setAttribute("edicion_dt", edicion_dt);
	        
	        req.getRequestDispatcher("/WEB-INF/tipoRegistro/consultaRegistro.jsp").forward(req, resp);
	
	    } catch(UsuarioNoExiste_Exception e) {
	    	session.setAttribute("error", "UsuarioNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	    } catch(RegistroNoExiste_Exception e) {
	    	session.setAttribute("error", "RegistroNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	    } catch(EdicionNoExiste_Exception e) {
	    	session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	    }

	    
	}
    

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	processRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	processRequest(request, response);
    }
}