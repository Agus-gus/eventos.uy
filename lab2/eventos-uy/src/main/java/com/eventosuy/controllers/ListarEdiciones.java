package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import excepciones.EdicionNoExiste;
import excepciones.EventoNoExiste;
import excepciones.OrganizadorNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTUsuario;
import logica.enums.EstadoEdicion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/listarEdiciones")
public class ListarEdiciones extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarEdiciones() {
	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	HttpSession session = req.getSession();
    	String action = req.getParameter("action");
	    IControladorEventos ICE = Factory.getIControladorEventos();
	    IControladorUsuarios ICU = Factory.getIControladorUsuarios();
	    DTUsuario usuario = (DTUsuario) session.getAttribute("usuario");
	    String evento = req.getParameter("evento"); /* usar setParameter porque es String? */
	    List<String> ediciones_str = new ArrayList<>();
	    try {
			if(evento != null && !evento.isEmpty()){

				//especifico para alta patrocinio
				if (action.equals("AltaPatrocinio")){
					DTEvento dtEvento = ICE.getEvento(evento);
					List<String> ediciones = dtEvento.getEdiciones();
					if (!ediciones.isEmpty()){
						for (String edicion : ediciones){
							com.eventosuy.model.datatypes.DTEdicion dtEdicion = ICE.getEdicion(edicion);
							String nickOrg = ((DTUsuario) session.getAttribute("usuario")).getNickname();
							if (dtEdicion.getOrganizador().equals(nickOrg)){
								if (LocalDate.parse(dtEdicion.getFechaFin()).isAfter(LocalDate.now())){ //verificar que la edicion no haya finalizado
									ediciones_str.add(edicion);
								}
							}
						}
					}
				}else{
				//------------------------------

					ediciones_str = ICE.getEvento(evento).getEdiciones();
				}
				} else {
					String organizador = req.getParameter("organizador");
					if(organizador != null && !organizador.isEmpty()){
						ediciones_str = ICU.getOrganizador(organizador).getEdiciones();
					} else{
						ediciones_str = ICE.listarEdiciones();
					}    
				}
				List<DTEdicion> ediciones = new ArrayList<DTEdicion>();
				for(String edicion : ediciones_str) {
					DTEdicion edicion_dt = ICE.getEdicion(edicion);
					if(edicion_dt.getEstado().equals(EstadoEdicion.ACEPTADA.toString()) 
							|| ((usuario != null && usuario.getNickname().equals(edicion_dt.getOrganizador()))&&(!action.equals("ConsultarRegistro"))))
						ediciones.add(edicion_dt);
				}
	        req.setAttribute("ediciones", ediciones);
	        req.setAttribute("action", action);
	    } catch(EventoNoExiste e) {
	    	session.setAttribute("error", "EventoNoExiste");
			resp.sendRedirect("/eventos-uy/home");
	    } catch(EdicionNoExiste e) {
	    	session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy/home");
	    } catch(OrganizadorNoExiste e) {
	    	session.setAttribute("error", "OrganizadorNoExiste");
			resp.sendRedirect("/eventos-uy/home");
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
