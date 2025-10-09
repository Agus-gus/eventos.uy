package com.eventosuy.controllers;

import java.io.IOException;

import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.exceptions.EventoNoExiste;
import com.eventosuy.exceptions.OrganizadorNoExiste;
import com.eventosuy.model.EstadoEdicion;
import com.eventosuy.model.EstadoSesion;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.datatypes.DTEvento;
import com.eventosuy.model.datatypes.DTOrganizador;
import com.eventosuy.model.datatypes.DTUsuario;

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

			session.setAttribute("edicion", dt_edicion);
			if (session.getAttribute("evento") == null) {
				DTEvento dt_evento = ICE.getEvento(dt_edicion.getEvento());
				session.setAttribute("evento", dt_evento);
			}
			
			IControladorUsuarios ICU = Factory.getIControladorUsuarios();
			DTOrganizador organizador = ICU.getOrganizador(dt_edicion.getOrganizador());
			session.setAttribute("organizador_edicion", organizador);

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
