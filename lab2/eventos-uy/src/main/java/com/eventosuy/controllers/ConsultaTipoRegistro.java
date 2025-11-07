package com.eventosuy.controllers;

import java.io.IOException;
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

@WebServlet("/consultaTipoRegistro")
public class ConsultaTipoRegistro extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public ConsultaTipoRegistro() {
    	super();
    }

	private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		
		HttpSession session = req.getSession();
		String edicion = req.getParameter("edicion");
		String tipoRegistro = req.getParameter("tipoRegistro");
		
		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
		try {
			DtTipoRegistro dt_tipoRegistro = port.getTipoRegistro(edicion, tipoRegistro);

			req.setAttribute("tipoRegistro", dt_tipoRegistro);

			req.getRequestDispatcher("/WEB-INF/tipoRegistro/consultaTipoRegistro.jsp").forward(req, resp);
		} catch (TipoRegistroNoExiste_Exception e) {
			session.setAttribute("error", "TipoRegistroNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		} catch (EdicionNoExiste_Exception e) {
			session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}
	
	/*
	 * NOTE: No recuerdo si esto lo haciamos asi o que onda
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		processRequest(request, response);
	}

}