package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;

import publicar.EdicionNoExiste_Exception;
import publicar.EventoNoExiste_Exception;
import publicar.OrganizadorNoExiste_Exception;
import publicar.DtEdicion;
import publicar.DtEvento;
import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/listarEdiciones")
public class ListarEdiciones extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarEdiciones() {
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
	    DtUsuario usuario = (DtUsuario) session.getAttribute("usuario");
	    String evento = req.getParameter("evento");
	    List<String> ediciones_str = new ArrayList<>();
	    try {
			if(evento != null && !evento.isEmpty()){

				//especifico para alta patrocinio
				if (action.equals("AltaPatrocinio")){
					DtEvento dtEvento = port.getEvento(evento);
					List<String> ediciones = dtEvento.getEdiciones();
					if (!ediciones.isEmpty()){
						for (String edicion : ediciones){
							DtEdicion dtEdicion = port.getEdicion(edicion);
							String nickOrg = ((DtUsuario) session.getAttribute("usuario")).getNickname();
							if (dtEdicion.getOrganizador().equals(nickOrg)){
								if (java.time.LocalDate.parse(dtEdicion.getFechaFin()).isAfter(java.time.LocalDate.now())){ //verificar que la edicion no haya finalizado
									ediciones_str.add(edicion);
								}
							}
						}
					}
				}else{
				//------------------------------

					ediciones_str = port.getEvento(evento).getEdiciones();
				}
				} else {
					String organizador = req.getParameter("organizador");
					if(organizador != null && !organizador.isEmpty()){
						ediciones_str = port.getOrganizador(organizador).getEdiciones();
					} else{
						ediciones_str = port.listarEdiciones().getItem();
					}    
				}
				List<DtEdicion> ediciones = new ArrayList<DtEdicion>();
				for(String edicion : ediciones_str) {
					DtEdicion edicion_dt = port.getEdicion(edicion);
					if(edicion_dt.getEstado().name().equalsIgnoreCase("Aceptada") 
							|| ((usuario != null && usuario.getNickname().equals(edicion_dt.getOrganizador()))&&(!action.equals("ConsultarRegistro"))))
						ediciones.add(edicion_dt);
				}
	        req.setAttribute("ediciones", ediciones);
	        req.setAttribute("action", action);
	    } catch(EventoNoExiste_Exception e) {
	    	session.setAttribute("error", "EventoNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	    } catch(EdicionNoExiste_Exception e) {
	    	session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	    } catch(OrganizadorNoExiste_Exception e) {
	    	session.setAttribute("error", "OrganizadorNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	    }

	    req.getRequestDispatcher("/WEB-INF/listar/listarEdiciones.jsp").forward(req, resp);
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
