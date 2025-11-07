package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.net.URL;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;
import publicar.DtEdicion;
import publicar.DtOrganizador;
import publicar.DtUsuario;
import publicar.EstadoEdicion;
import publicar.EdicionYaExiste_Exception;
import publicar.EventoNoExiste_Exception;
import publicar.OrganizadorNoExiste_Exception;

@WebServlet("/alta-edicion")
@MultipartConfig // para la imagen, hecho por el compa
public class AltaEdicion extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public AltaEdicion() {
		super();
	}
	
	private void checkForm(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
        String nombre = request.getParameter("nombre");
        boolean exists = false;

        String wsUrl = getServletContext().getInitParameter("webServices.url");
		URL wsdlUrl = new URL(wsUrl);
		publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
        try {
        	List<String> ediciones = port.listarEdiciones().getItem();
            if (ediciones != null && ediciones.contains(nombre)) {
                exists = true;
            }
        } catch (Exception e) {
            exists = false;
        }

        response.setContentType("application/json");
        response.getWriter().write("{\"exists\": " + exists + "}");
        return;
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws IOException, ServletException {
		HttpSession session = request.getSession(false);
		String check = request.getParameter("check_nombre");
		
		if (check != null && check.equals("true")) {
			checkForm(request, response);
			return;
		}
		
		EstadoSesion estado_sesion = (EstadoSesion) session.getAttribute("estado_sesion");
		if (estado_sesion == null || !estado_sesion.equals(EstadoSesion.LOGIN_CORRECTO)) {
			session.setAttribute("error", "LoginNoExiste (desde /alta-edicion)");
			request
				.getRequestDispatcher("/WEB-INF/home/index.jsp")
				.forward(request, response);
			return;
		}
		
		DtUsuario usuario = (DtUsuario) session.getAttribute("usuario");
		if (usuario == null || !(usuario instanceof DtOrganizador)) {
			session.setAttribute("error", "UsuarioNoOrganizador (desde /alta-edicion)");
			request
				.getRequestDispatcher("/WEB-INF/home/index.jsp")
				.forward(request, response);
			return;
		}
		
		String evento = request.getParameter("evento");
		if (evento == null) {
			session.setAttribute("error", "EventoNoExiste " + evento + " (desde /alta-edicion)");
			request
				.getRequestDispatcher("/WEB-INF/home/index.jsp")
				.forward(request, response);
			return;
		}
		
		request
			.getRequestDispatcher("/WEB-INF/alta-edicion/index.jsp")
			.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		HttpSession session = request.getSession();

		String nombre = request.getParameter("nombre");
		String sigla = request.getParameter("sigla");
		String ciudad = request.getParameter("ciudad");
		String pais = request.getParameter("pais");
		String fechaInicioStr = request.getParameter("fechaInicio");
		String fechaFinStr = request.getParameter("fechaFin");
		String evento = request.getParameter("evento");

		DtOrganizador dt_usuario = (DtOrganizador) session.getAttribute("usuario");
		String organizador = dt_usuario.getNickname();


		LocalDate fechaInicio = LocalDate.parse(fechaInicioStr);
		LocalDate fechaFin = LocalDate.parse(fechaFinStr);
		LocalDate fechaAlta = LocalDate.now();

//		String imagePath = null;
//		Part imagenPart = request.getPart("imagen");
//		if (imagenPart != null && imagenPart.getSize() > 0) {
//			String fileName = imagenPart.getSubmittedFileName();
//			imagePath = "uploads/" + fileName;
//			String uploadPath = getServletContext().getRealPath("") + "/" + imagePath;
//			imagenPart.write(uploadPath);
//		}

		DtEdicion edicion = new DtEdicion();
		edicion.setNombre(nombre);
		edicion.setSigla(sigla);
		edicion.setCiudad(ciudad);
		edicion.setPais(pais);
		edicion.setEvento(evento);
		edicion.setOrganizador(organizador);
		edicion.setFechaInicio(fechaInicio.toString());
		edicion.setFechaFin(fechaFin.toString());
		edicion.setFechaAlta(fechaAlta.toString());
		// edicion.setImage(imagePath);
		edicion.setImage("placeholder.jpg");
		edicion.setEstado(EstadoEdicion.INGRESADA);

		String wsUrl = getServletContext().getInitParameter("webServices.url");
		URL wsdlUrl = new URL(wsUrl);
		publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

		try {
			port.altaEdicion(edicion);
		} catch (EventoNoExiste_Exception | EdicionYaExiste_Exception | OrganizadorNoExiste_Exception e) {
			request.setAttribute("error", e.getMessage());
		} 

		response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
	}
}
