package com.eventosuy.mobile;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/mobile/logout")
public class LogoutMovil extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LogoutMovil() {
		super();
	}

	private void processRequest(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		
		if (session != null) {
			session.removeAttribute("estado_sesion");
			session.removeAttribute("usuario_logueado");
			session.invalidate();
		}
		
		resp.sendRedirect(req.getContextPath() + "/mobile/login");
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
