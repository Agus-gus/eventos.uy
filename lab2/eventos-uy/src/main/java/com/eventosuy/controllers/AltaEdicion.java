package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;

import com.eventosuy.exceptions.EdicionYaExiste;
import com.eventosuy.exceptions.EventoNoExiste;
import com.eventosuy.exceptions.OrganizadorNoExiste;
import com.eventosuy.model.EstadoEdicion;
import com.eventosuy.model.EstadoSesion;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.datatypes.DTAsistente;
import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.datatypes.DTOrganizador;
import com.eventosuy.model.datatypes.DTUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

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
        String evento = request.getParameter("evento");
        boolean exists = false;

        IControladorEventos ctrlEventos = Factory.getIControladorEventos();
        try {
            DTEdicion dtEdicion = ctrlEventos.getEdicion(nombre);
            if (dtEdicion != null && dtEdicion.getEvento().equals(evento)) {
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
		
		DTUsuario usuario = (DTUsuario) session.getAttribute("usuario");
		if (usuario == null || !(usuario instanceof DTOrganizador)) {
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

		DTOrganizador dt_usuario = (DTOrganizador) session.getAttribute("usuario");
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

		DTEdicion edicion = new DTEdicion();
		edicion.setNombre(nombre);
		edicion.setSigla(sigla);
		edicion.setCiudad(ciudad);
		edicion.setPais(pais);
		edicion.setEvento(evento);
		edicion.setOrganizador(organizador);
		edicion.setFechaInicio(fechaInicio);
		edicion.setFechaFin(fechaFin);
		edicion.setFechaAlta(fechaAlta);
		// edicion.setImage(imagePath);
		edicion.setImage("placeholder.jpg");
		edicion.setEstado(EstadoEdicion.INGRESADA.toString());

		IControladorEventos ctrlEventos = Factory.getIControladorEventos();

		try {
			ctrlEventos.altaEdicion(edicion);
		} catch (EventoNoExiste | EdicionYaExiste | OrganizadorNoExiste e) {
			request.setAttribute("error", e.getMessage());
		} 

		response.sendRedirect("/eventos-uy/home");
	}
}
