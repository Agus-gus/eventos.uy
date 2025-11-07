package com.eventosuy.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.net.MalformedURLException;
import java.net.URL;

import publicar.InstitucionNoExiste_Exception;
import publicar.UsuarioEmailRepetido_Exception;
import publicar.UsuarioNicknameRepetido_Exception;
import publicar.UsuarioNoExiste_Exception;
import publicar.DtAsistente;
import publicar.DtOrganizador;
import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@SuppressWarnings("serial")
@WebServlet("/sign-up")
public class SignUp extends HttpServlet {

	public SignUp() {
		super();
	}

	public static EstadoSesion getEstadoSesion(HttpServletRequest request) {
		return (EstadoSesion) request.getSession().getAttribute("estado_sesion");
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException 
	{
		String checkNickname = request.getParameter("checkNickname");
		String checkEmail = request.getParameter("checkEmail");
		
		if (checkNickname != null) {
			validateNickname(checkNickname, response);
			return;
		}
		
		if (checkEmail != null) {
			validateEmail(checkEmail, response);
			return;
		}

		EstadoSesion estado = getEstadoSesion(request);	
		if (estado != null && estado.equals(EstadoSesion.LOGIN_CORRECTO)) {
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
			return;
		}
		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
		List<String> instituciones = port.listarInstituciones().getItem();
		request.setAttribute("instituciones", instituciones);
		
		request
			.getRequestDispatcher("/WEB-INF/login/signup.jsp")
			.forward(request, response);
	}

	private void validateNickname(String nickname, HttpServletResponse response) throws IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		PrintWriter out = response.getWriter();
		
		try {
			String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
    		publicar.WebServices port = service.getWebServicesPort();
    		((BindingProvider) port)
    			.getRequestContext()
    			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
			
			port.getUsuario(nickname);
			out.print("{\"available\": false}");
		} catch (UsuarioNoExiste_Exception e) {
			out.print("{\"available\": true}");
		} catch (Exception e) {
			out.print("{\"available\": true, \"error\": \"" + e.getMessage() + "\"}");
		}
		out.flush();
	}
	
	private void validateEmail(String email, HttpServletResponse response) throws IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		PrintWriter out = response.getWriter();
		
		try {
			String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
    		publicar.WebServices port = service.getWebServicesPort();
    		((BindingProvider) port)
    			.getRequestContext()
    			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
			
			port.getUsuarioEmail(email);
			out.print("{\"available\": false}");
		} catch (UsuarioNoExiste_Exception e) {
			out.print("{\"available\": true}");
		} catch (Exception e) {
			out.print("{\"available\": true, \"error\": \"" + e.getMessage() + "\"}");
		}
		out.flush();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException 
	{
		HttpSession session = request.getSession();
		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

		DtUsuario usuario;

		String rol = request.getParameter("rol");
		if (rol != null && rol.equals("asistente")) {
			DtAsistente asistente = new DtAsistente();
			asistente.setApellido(request.getParameter("apellido"));
			asistente.setFechaNacimiento(request.getParameter("nacimiento"));
			if (request.getParameter("institucion").equals("") || request.getParameter("institucion").equals("Seleccione una institucion")) {
				asistente.setInstitucion(null);
			} else {
				asistente.setInstitucion(request.getParameter("institucion"));
			}
			usuario = asistente;
		} else {
			DtOrganizador organizador = new DtOrganizador();
			organizador.setDescripcion(request.getParameter("descripcion"));
			organizador.setLink(request.getParameter("link"));
			usuario = organizador;
		}
		usuario.setNickname(request.getParameter("nickname"));
		usuario.setEmail(request.getParameter("email"));
		usuario.setNombre(request.getParameter("nombre"));
		usuario.setPassword(request.getParameter("password"));
		usuario.setImage(request.getParameter("image"));	

		try {
			port.altaUsuario(usuario);
			session.setAttribute("estado_sesion", EstadoSesion.LOGIN_CORRECTO);
			session.setAttribute("usuario", usuario);
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/home");
		} catch (UsuarioNicknameRepetido_Exception e) {
			saveFormData(request);
			request.setAttribute("error", "El nickname ya esta en uso");
			request.getRequestDispatcher("/WEB-INF/login/signup.jsp").forward(request, response);
		} catch (UsuarioEmailRepetido_Exception e) {
			saveFormData(request);
			request.setAttribute("error", "El email ya esta en uso");
			request.getRequestDispatcher("/WEB-INF/login/signup.jsp").forward(request, response);
		} catch (InstitucionNoExiste_Exception e) {
			saveFormData(request);
			request.setAttribute("error", "La institucion no existe.");
			request.getRequestDispatcher("/WEB-INF/login/signup.jsp").forward(request, response);
		}
	}
	
	private void saveFormData(HttpServletRequest request) {
	    request.setAttribute("rol", request.getParameter("rol"));
	    request.setAttribute("nickname", request.getParameter("nickname"));
	    request.setAttribute("email", request.getParameter("email"));
	    request.setAttribute("nombre", request.getParameter("nombre"));
	    request.setAttribute("apellido", request.getParameter("apellido"));
	    request.setAttribute("nacimiento", request.getParameter("nacimiento"));
	    request.setAttribute("institucion", request.getParameter("institucion"));
	    String wsUrl = getServletContext().getInitParameter("webServices.url");
		URL wsdlUrl;
		try {
			wsdlUrl = new URL(wsUrl);
			publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
			publicar.WebServices port = service.getWebServicesPort();
			((BindingProvider) port)
				.getRequestContext()
				.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
			List<String> instituciones = port.listarInstituciones().getItem();
			request.setAttribute("instituciones", instituciones);
			request.setAttribute("descripcion", request.getParameter("descripcion"));
			request.setAttribute("link", request.getParameter("link"));
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
