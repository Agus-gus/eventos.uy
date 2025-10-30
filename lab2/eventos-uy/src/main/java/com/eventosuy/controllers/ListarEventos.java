package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTEvento;
import logica.datatypes.DTEdicion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/listarEventos")
public class ListarEventos extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarEventos() {
    	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	HttpSession session = req.getSession();
    	String action = req.getParameter("action");
		IControladorEventos ICE = Factory.getIControladorEventos();
		List<DTEvento> eventos = new ArrayList<DTEvento>();
		List<String> eventos_str = ICE.listarEventos();

		//especifico para alta patrocinio
		if (action.equals("AltaPatrocinio")){
			for (String evento : eventos_str) {
				try {
					DTEvento dtEvento = ICE.getEvento(evento);
					List<String> ediciones = dtEvento.getEdiciones();
					if (!ediciones.isEmpty()){
						for (String edicion : ediciones){
						DTEdicion dtEdicion = ICE.getEdicion(edicion);
						String nickOrg = ((DTUsuario) session.getAttribute("usuario")).getNickname();
						if (dtEdicion.getOrganizador().equals(nickOrg)){
							eventos.add(dtEvento);
						}
						}
					}
				} catch(Exception e) {
					session.setAttribute("error", "EventoNoExiste");
					resp.sendRedirect("/eventos-uy/home");
				}
			}
		}else{
		//------------------------------
		
			for(String evento : eventos_str) {
				try {
					eventos.add(ICE.getEvento(evento));
				} catch(Exception e) {
					session.setAttribute("error", "EventoNoExiste");
					resp.sendRedirect("/eventos-uy/home");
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