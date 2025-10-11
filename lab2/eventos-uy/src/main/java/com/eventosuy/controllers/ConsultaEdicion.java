package com.eventosuy.controllers;

import java.io.IOException;

import logica.excepciones.EdicionNoExiste;
import logica.excepciones.EventoNoExiste;
import logica.excepciones.OrganizadorNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTUsuario;
import logica.enums.EstadoEdicion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/consulta-edicion")
public class ConsultaEdicion extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	public ConsultaEdicion() {
		super();
	}

	private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		
		HttpSession session = req.getSession();
		String edicion = req.getParameter("nombre_edicion");
		
		IControladorEventos ICE = Factory.getIControladorEventos();
		try {
			DTEdicion dt_edicion = ICE.getEdicion(edicion);
			if (!EstadoEdicion.parseString(dt_edicion.getEstado())
							  .equals(EstadoEdicion.ACEPTADA)) {
				DTUsuario usr = (DTUsuario) session.getAttribute("usuario");
				if (usr == null || !usr.getNickname().equals(dt_edicion.getOrganizador())) {
					session.setAttribute("error", "EdicionNoAceptada");
					resp.sendRedirect("/eventos-uy/home");
					return;
				}
			}

			req.setAttribute("edicion", dt_edicion);
			if (req.getAttribute("evento") == null) {
				DTEvento dt_evento = ICE.getEvento(dt_edicion.getEvento());
				req.setAttribute("evento", dt_evento);
			}
			
			IControladorUsuarios ICU = Factory.getIControladorUsuarios();
			DTOrganizador organizador = ICU.getOrganizador(dt_edicion.getOrganizador());
			req.setAttribute("organizador_edicion", organizador);

			req.getRequestDispatcher("/WEB-INF/consulta-edicion/index.jsp").forward(req, resp);
		} catch (EdicionNoExiste e) {
			session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy/home");
		} catch (EventoNoExiste e) {
			session.setAttribute("error", "EventoNoExiste (desde /consulta-edicion)");
			resp.sendRedirect("/eventos-uy/home");
		} catch (OrganizadorNoExiste e) {
			session.setAttribute("error", "OrganizadorNoExsiste (desde /consulta-edicion)");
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
