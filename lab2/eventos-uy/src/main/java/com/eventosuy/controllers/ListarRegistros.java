package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;

import publicar.EdicionNoExiste_Exception;
import publicar.UsuarioNoExiste_Exception;
import publicar.DtAsistente;
import publicar.DtEdicion;
import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/listarRegistro")
public class ListarRegistros extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarRegistros() {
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
	    List<String> registros = new ArrayList<>();
	    try {
	    	if(usuario instanceof DtAsistente) {
	    		DtAsistente asistente_dt = (DtAsistente) port.getUsuario(usuario.getNickname());
	    		registros = asistente_dt.getRegistros();
	    		List<DtEdicion> registros_edi = new ArrayList<DtEdicion>();
	    		for (String registro : registros) {
	    			registros_edi.add(port.getEdicion(registro));
	    		}
	    		req.setAttribute("registros_edi", registros_edi);
	    	} else {
	    		String edicion = req.getParameter("nombre_edicion");
	    		DtEdicion edicion_dt = port.getEdicion(edicion);
	    		registros = edicion_dt.getRegistros();
	    		List<DtAsistente> registros_asi = new ArrayList<DtAsistente>();
	    		for(String registro: registros) {
	    			DtAsistente asistente_edi = (DtAsistente) port.getUsuario(registro);
	    			registros_asi.add(asistente_edi);
	    		}
	    		req.setAttribute("nombre_edicion", edicion);
		        req.setAttribute("registros_asi", registros_asi);
		        
	    	}
	    	req.getRequestDispatcher("/WEB-INF/listar/listarRegistros.jsp").forward(req, resp);
	
	    } catch(UsuarioNoExiste_Exception e) {
	    	session.setAttribute("error", "UsuarioNoExiste");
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
