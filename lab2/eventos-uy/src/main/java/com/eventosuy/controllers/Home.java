package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.eventosuy.exceptions.EventoNoExiste;
import com.eventosuy.exceptions.UsuarioNoExiste;
import com.eventosuy.model.EstadoSesion;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.model.datatypes.DTEvento;
import com.eventosuy.model.datatypes.DTUsuario;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.controladores.IControladorUsuarios;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class Home
 */
@WebServlet("/home")
public class Home extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public Home() {
		super();
	}

	/**
	 * inicializa la sesión si no estaba creada
	 * 
	 * @param request
	 */
	public static void initSession(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		if (session.getAttribute("estado_sesion") == null) {
			session.setAttribute("estado_sesion", EstadoSesion.NO_LOGIN);
		}
		if (session.getAttribute("init_datos") == null) {
			session.setAttribute("init_datos", false);
		}
	}

	/**
	 * Devuelve el estado de la sesión
	 * 
	 * @param request
	 * @return
	 */
	public static EstadoSesion getEstado(HttpServletRequest request) {
		return (EstadoSesion) request.getSession().getAttribute("estado_sesion");
	}

	public static boolean getCond(HttpServletRequest request) {
		return (boolean) request.getSession().getAttribute("init_datos");
	}

	private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		initSession(req, resp);

		if (!getCond(req)) {
			resp.sendRedirect("/eventos-uy/init");
			return;
		}
		
		String category = req.getParameter("category");
		List<DTEvento> eventos_cats = new ArrayList<>();
		IControladorEventos ICE = Factory.getIControladorEventos();

		List<String> eventos_str = ICE.listarEventos(); 
		for(String evento : eventos_str) {
			try {
				DTEvento evento_dt = ICE.getEvento(evento);
				List<String> cats = evento_dt.getCategorias();
				if (category == null || cats.contains(category)) {
					eventos_cats.add(evento_dt);
				}
			}catch(Exception e ) {
				
			}
		}
		req.setAttribute("eventos", eventos_cats);

		req.getRequestDispatcher("/WEB-INF/home/index.jsp").forward(req, resp);


	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

	/**
	 * TODO: esto es de la vez anterior, estaria bueno borrarlo pq queda medio ooc
	protected void doDelete(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session != null) {
			session.removeAttribute("estado_sesion");
			session.removeAttribute("usuario_logueado");
		}
		response.setStatus(HttpServletResponse.SC_OK);
	}
	*/
}
