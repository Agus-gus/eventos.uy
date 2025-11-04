package com.eventosuy.controllers;

import java.io.IOException;

import publicar.EdicionNoExiste_Exception;
import publicar.EventoNoExiste_Exception;
import publicar.OrganizadorNoExiste_Exception;
import publicar.DtEdicion;
import publicar.DtEvento;
import publicar.DtOrganizador;
import publicar.DtUsuario;
import publicar.EstadoEdicion;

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
		
		publicar.WebServicesService service = new publicar.WebServicesService();
		publicar.WebServices port = service.getWebServicesPort();
		try {
			DtEdicion dt_edicion = port.getEdicion(edicion);
			if (!dt_edicion.getEstado().name()
							  .equals(EstadoEdicion.ACEPTADA.name())) {
				DtUsuario usr = (DtUsuario) session.getAttribute("usuario");
				if (usr == null || !usr.getNickname().equals(dt_edicion.getOrganizador())) {
					session.setAttribute("error", "EdicionNoAceptada");
					resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
					return;
				}
			}

			req.setAttribute("edicion", dt_edicion);
			if (req.getAttribute("evento") == null) {
				DtEvento dt_evento = port.getEvento(dt_edicion.getEvento());
				req.setAttribute("evento", dt_evento);
			}
			
			DtOrganizador organizador = port.getOrganizador(dt_edicion.getOrganizador());
			req.setAttribute("organizador_edicion", organizador);

			req.getRequestDispatcher("/WEB-INF/consulta-edicion/index.jsp").forward(req, resp);
		} catch (EdicionNoExiste_Exception e) {
			session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		} catch (EventoNoExiste_Exception e) {
			session.setAttribute("error", "EventoNoExiste (desde /consulta-edicion)");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		} catch (OrganizadorNoExiste_Exception e) {
			session.setAttribute("error", "OrganizadorNoExsiste (desde /consulta-edicion)");
			resp.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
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
