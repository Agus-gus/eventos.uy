package com.eventosuy.controllers;

import java.io.IOException;

import com.eventosuy.exceptions.TipoRegistroNoExiste;
import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.model.EstadoSesion;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTTipoRegistro;
import com.eventosuy.model.datatypes.DTEvento;
import com.eventosuy.model.datatypes.DTOrganizador;
import com.eventosuy.model.datatypes.DTUsuario;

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

			session.setAttribute("tipoRegistro", dt_tipoRegistro);

			req.getRequestDispatcher("/WEB-INF/consultar/consultaTipoRegistro.jsp").forward(req, resp);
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