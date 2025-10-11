package com.eventosuy.controllers;

import java.io.IOException;

import com.eventosuy.exceptions.EventoNoExiste;
import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.datatypes.DTEvento;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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
		/*logica dar de alta el tipo de registro */
	}
	
	/*
	 * NOTE: No recuerdo si esto lo haciamos asi o que onda
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		String edicion = req.getParameter("edicion");
		IControladorEventos ICE = Factory.getIControladorEventos();
		try {
			DTEdicion dt_edicion = ICE.getEdicion(edicion);
			DTEvento dt_evento = ICE.getEvento(dt_edicion.getEvento());

			req.setAttribute("edicion", dt_edicion);
			req.setAttribute("evento", dt_evento);

			req.getRequestDispatcher("/WEB-INF/tipoRegistro/altaTipoRegistro.jsp").forward(req, resp);
		} catch (EventoNoExiste e) {
			session.setAttribute("error", "EventoNoExiste");
			resp.sendRedirect("/eventos-uy/home");
		} catch (EdicionNoExiste e) {
			session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy/home");
		}
	}
	}

}