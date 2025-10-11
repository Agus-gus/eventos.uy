package com.eventosuy.controllers;

import java.io.IOException;

import logica.excepciones.EdicionNoExiste;
import logica.excepciones.TipoRegistroNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTTipoRegistro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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
		
		IControladorEventos ICE = Factory.getIControladorEventos();
		try {
			DTTipoRegistro dt_tipoRegistro = ICE.getTipoRegistro(edicion, tipoRegistro);

			req.setAttribute("tipoRegistro", dt_tipoRegistro);

			req.getRequestDispatcher("/WEB-INF/tipoRegistro/consultaTipoRegistro.jsp").forward(req, resp);
		} catch (TipoRegistroNoExiste e) {
			session.setAttribute("error", "TipoRegistroNoExiste");
			resp.sendRedirect("/eventos-uy/home");
		} catch (EdicionNoExiste e) {
			session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy/home");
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