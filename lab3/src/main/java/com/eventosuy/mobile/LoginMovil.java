package com.eventosuy.mobile;

import java.io.IOException;
import java.net.URL;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

import publicar.DtAsistente;
import publicar.DtUsuario;

@WebServlet("/mobile/login")
public class LoginMovil extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LoginMovil() {
		super();
	}

	private void processRequest(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		String login = request.getParameter("login");
		String password = request.getParameter("passwd");

		if (login != null && password != null) {
			try {
				String wsUrl = getServletContext().getInitParameter("webServices.url");
				URL wsdlUrl = new URL(wsUrl);
				publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
				publicar.WebServices port = service.getWebServicesPort();
				((BindingProvider) port)
					.getRequestContext()
					.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

				DtUsuario usuario = null;
				try {
					// Intentar buscar por nickname primero
					usuario = port.getUsuario(login);
				} catch (Exception e1) {
					// Si falla, intentar buscar por email
					try {
						usuario = port.getUsuarioEmail(login);
					} catch (Exception e2) {
						request.setAttribute("error", "UsuarioNoExiste");
						request.getRequestDispatcher("/mobile/login.jsp").forward(request, response);
						return;
					}
				}

				// Verificar que sea asistente
				if (!(usuario instanceof DtAsistente)) {
					request.setAttribute("error", "NoEsAsistente");
					request.getRequestDispatcher("/mobile/login.jsp").forward(request, response);
					return;
				}

				// Verificar contraseña
				if (!usuario.getPassword().equals(password)) {
					request.setAttribute("error", "ContrasenaIncorrecta");
					request.getRequestDispatcher("/mobile/login.jsp").forward(request, response);
					return;
				}

				// Login exitoso
				session.setAttribute("estado_sesion", EstadoSesion.LOGIN_CORRECTO);
				session.setAttribute("usuario_logueado", usuario);
				response.sendRedirect(request.getContextPath() + "/mobile/home");

			} catch (Exception e) {
				request.setAttribute("error", "ErrorInterno");
				request.getRequestDispatcher("/mobile/login.jsp").forward(request, response);
			}
		} else {
			request.getRequestDispatcher("/mobile/login.jsp").forward(request, response);
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		EstadoSesion estado = (EstadoSesion) session.getAttribute("estado_sesion");

		if (estado == EstadoSesion.LOGIN_CORRECTO) {
			response.sendRedirect(request.getContextPath() + "/mobile/home");
		} else {
			request.getRequestDispatcher("/mobile/login.jsp").forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}
}
