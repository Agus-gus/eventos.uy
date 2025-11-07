package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;

import publicar.DtEvento;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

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

	private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		initSession(req, resp);

		String category = req.getParameter("category");
		List<DtEvento> eventos_cats = new ArrayList<>();
		String wsUrl = getServletContext().getInitParameter("webServices.url");
		
		System.out.println("? Dynamic webService URL: " + wsUrl);
		
		URL wsdlUrl = new URL(wsUrl);
		publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

		List<String> eventos_str = port.listarEventos().getItem(); 
		for(String evento : eventos_str) {
			try {
				DtEvento evento_dt = port.getEvento(evento);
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
