package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;

import publicar.DtEvento;
import publicar.DtEdicion;
import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;


@WebServlet("/listarEventos")
public class ListarEventos extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarEventos() {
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
		List<DtEvento> eventos = new ArrayList<DtEvento>();
		List<String> eventos_str = port.listarEventos().getItem();

		//especifico para alta patrocinio
		if (action.equals("AltaPatrocinio")){
			for (String evento : eventos_str) {
				try {
					DtEvento dtEvento = port.getEvento(evento);
					List<String> ediciones = dtEvento.getEdiciones();
					if (!ediciones.isEmpty()){
						for (String edicion : ediciones){
						DtEdicion dtEdicion = port.getEdicion(edicion);
						String nickOrg = ((DtUsuario) session.getAttribute("usuario")).getNickname();
						if (dtEdicion.getOrganizador().equals(nickOrg)&&(!eventos.contains(dtEvento))){
							eventos.add(dtEvento);
						}
						}
					}
				} catch(Exception e) {
					session.setAttribute("error", "EventoNoExiste");
					resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
				}
			}
		}else{
		//------------------------------
		
			for(String evento : eventos_str) {
				try {
					eventos.add(port.getEvento(evento));
				} catch(Exception e) {
					session.setAttribute("error", "EventoNoExiste");
					resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
				}
			}
		}
		
		req.setAttribute("eventos", eventos);
		req.setAttribute("action", action);

	    req.getRequestDispatcher("/WEB-INF/listar/listarEventos.jsp").forward(req, resp);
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