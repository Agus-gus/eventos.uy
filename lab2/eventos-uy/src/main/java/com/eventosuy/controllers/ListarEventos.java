package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.datatypes.DTEvento;
import com.eventosuy.model.controladores.Factory;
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
    	String action = (String)req.getParameter("action");
		IControladorEventos ICE = Factory.getIControladorEventos();
		List<DTEvento> eventos = new ArrayList<DTEvento>();
		if (action != null && action.equals("ConsultaTipoRegistro")) {
			List<String> eventos_str = ICE.listarEventos();
			for(String evento : eventos_str) {
				try {
					eventos.add(ICE.getEvento(evento));
				}catch(Exception e) {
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