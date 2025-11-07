package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;

import publicar.EdicionNoExiste_Exception;
import publicar.TipoRegistroNoExiste_Exception;
import publicar.DtTipoRegistro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/listarTiposRegistro")
public class ListarTiposRegistro extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarTiposRegistro() {
	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	HttpSession session = req.getSession();
    	String action = req.getParameter("action");
    	String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
		String edicion = req.getParameter("edicion");
		List<String> tiposRegistro_str = new ArrayList<>();
		try {
			tiposRegistro_str = port.getEdicion(edicion).getTiposRegistro();
			List<DtTipoRegistro> tiposRegistro = new ArrayList<DtTipoRegistro>();
			for(String tipoRegistro : tiposRegistro_str) {
				tiposRegistro.add(port.getTipoRegistro(edicion, tipoRegistro));	
			}
		
			req.setAttribute("tiposRegistro", tiposRegistro);
			req.setAttribute("action", action);
		} catch(EdicionNoExiste_Exception e) {
			session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		} catch(TipoRegistroNoExiste_Exception e) {
			session.setAttribute("error", "TipoRegistroNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		}

	    req.getRequestDispatcher("/WEB-INF/listar/listarTipoRegistro.jsp").forward(req, resp);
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