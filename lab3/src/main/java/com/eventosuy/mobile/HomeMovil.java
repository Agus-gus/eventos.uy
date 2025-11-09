package com.eventosuy.mobile;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

import publicar.DtEvento;

@WebServlet("/mobile/home")
public class HomeMovil extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public HomeMovil() {
		super();
	}

	/**
	 * Inicializa la sesión si no estaba creada
	 */
	public static void initSession(HttpServletRequest request) {
		HttpSession session = request.getSession();
		if (session.getAttribute("estado_sesion") == null) {
			session.setAttribute("estado_sesion", EstadoSesion.NO_LOGIN);
		}
	}

	/**
	 * Devuelve el estado de la sesión
	 */
	public static EstadoSesion getEstado(HttpServletRequest request) {
		return (EstadoSesion) request.getSession().getAttribute("estado_sesion");
	}

	private void processRequest(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		initSession(req);
		
		// Verificar que el usuario esté logueado
		EstadoSesion estado = getEstado(req);
		if (estado != EstadoSesion.LOGIN_CORRECTO) {
			resp.sendRedirect(req.getContextPath() + "/mobile/login");
			return;
		}

		List<DtEvento> eventos = new ArrayList<>();
		
		try {
			String wsUrl = getServletContext().getInitParameter("webServices.url");
			URL wsdlUrl = new URL(wsUrl);
			publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
			publicar.WebServices port = service.getWebServicesPort();
			((BindingProvider) port)
				.getRequestContext()
				.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

			List<String> eventosStr = port.listarEventos().getItem();
			for (String nombreEvento : eventosStr) {
				try {
					DtEvento evento = port.getEvento(nombreEvento);
					eventos.add(evento);
				} catch (Exception e) {
					// Ignorar eventos con error
				}
			}
		} catch (Exception e) {
			req.setAttribute("error", "Error al cargar eventos: " + e.getMessage());
		}

		req.setAttribute("eventos", eventos);
		req.getRequestDispatcher("/mobile/index.jsp").forward(req, resp);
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
