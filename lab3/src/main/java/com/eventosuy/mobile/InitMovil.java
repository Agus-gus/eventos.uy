package com.eventosuy.mobile;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/mobile/init")
public class InitMovil extends HttpServlet {
	
	public InitMovil() {
		super();
	}

	private void processRequest(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		HttpSession session = req.getSession();
		
		// Inicializar estado de sesión si no existe
		if (session.getAttribute("estado_sesion") == null) {
			session.setAttribute("estado_sesion", EstadoSesion.NO_LOGIN);
		}
		
		// Verificar si el usuario está logueado
		EstadoSesion estado = (EstadoSesion) session.getAttribute("estado_sesion");
		if (estado == EstadoSesion.LOGIN_CORRECTO) {
			// Si ya está logueado, ir al home
			resp.sendRedirect(req.getContextPath() + "/mobile/home");
		} else {
			// Si no está logueado, ir al login
			resp.sendRedirect(req.getContextPath() + "/mobile/login");
		}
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
