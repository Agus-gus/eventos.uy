package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.net.URL;

import publicar.EdicionNoExiste_Exception;
import publicar.RegistroNoExiste_Exception;
import publicar.UsuarioNoExiste_Exception;
import publicar.DtAsistente;
import publicar.DtEdicion;
import publicar.DtOrganizador;
import publicar.DtRegistro;
import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/perfil")
public class Perfil extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Perfil() 
	{
		super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException 
	{
    	String wsUrl = getServletContext().getInitParameter("webServices.url");
		URL wsdlUrl = new URL(wsUrl);
		publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

        String nickname = request.getParameter("nickname");
        try {
        	DtUsuario usuario = port.getUsuario(nickname);
			request.setAttribute("usuario", usuario);
			// Seguidores
			Map<String, DtUsuario> seguidores = new LinkedHashMap<>();
            for (String seguidor: usuario.getSeguidores()) {
                try {
                    DtUsuario dtUser = port.getUsuario(seguidor);
                    seguidores.put(seguidor, dtUser);
                } catch (UsuarioNoExiste_Exception  e) {
                    e.printStackTrace();
                }
            }
            request.setAttribute("seguidores", seguidores);

            //seguidos
			Map<String, DtUsuario> seguidos = new LinkedHashMap<>();
            for (String seguido: usuario.getSeguidos()) {
                try {
                    DtUsuario dtUser = port.getUsuario(seguido);
                    seguidos.put(seguido, dtUser);
                } catch (UsuarioNoExiste_Exception  e) {
                    e.printStackTrace();
                }
            }
            request.setAttribute("seguidos", seguidos);
        // Registros
        if (usuario instanceof DtAsistente) {
            Map<DtRegistro, DtEdicion> reservas = new LinkedHashMap<>();
            List<String> registros = ((DtAsistente) usuario).getRegistros();
            for (String registro : registros) {
                try {
                    DtRegistro dtRegistro = port.getRegistro(usuario.getNickname(), registro);
                    DtEdicion dtEdicion = port.getEdicion(dtRegistro.getEdicion());
                    reservas.put(dtRegistro, dtEdicion);
                } catch (UsuarioNoExiste_Exception  | RegistroNoExiste_Exception  | EdicionNoExiste_Exception e) {
                    e.printStackTrace();
                }
            }
            request.setAttribute("reservas", reservas);
        }

        // Ediciones
        if (usuario instanceof DtOrganizador) {
            List<String> ediciones = ((DtOrganizador) usuario).getEdiciones();
            List<DtEdicion> dtEdiciones = new ArrayList<>();
            for (String edicion : ediciones) {
                try {
                    DtEdicion dtEdicion = port.getEdicion(edicion);
                    dtEdiciones.add(dtEdicion);
                } catch (EdicionNoExiste_Exception e) {
                    e.printStackTrace();
                }
            }
            request.setAttribute("ediciones", dtEdiciones);
        }

        } catch (UsuarioNoExiste_Exception e) {
        	e.printStackTrace();
        }
        request.getRequestDispatcher("/WEB-INF/usuario/perfil.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	String seguido = (String) request.getParameter("seguido");
    	
    	if (seguido != null) {
			HttpSession session = request.getSession();
			DtUsuario usr = (DtUsuario) session.getAttribute("usuario");

			String wsUrl = getServletContext().getInitParameter("webServices.url");
			URL wsdlUrl = new URL(wsUrl);
			publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
			publicar.WebServices port = service.getWebServicesPort();
			((BindingProvider) port)
				.getRequestContext()
				.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);;
				
			try {
				String seguir = (String) request.getParameter("seguir");
				if (seguir != null && seguir.equals("true")) {
					port.seguir(usr.getNickname(), seguido);
				} else if (seguir != null && seguir.equals("false")){
					port.dejarSeguir(usr.getNickname(), seguido);
				}
			} catch (UsuarioNoExiste_Exception err) {
				err.printStackTrace();
			}
			String from = (String) request.getParameter("from");
			if (from != null && from.equals("perfil")) {
				response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/perfil?nickname=" + seguido);
			} else if (from != null && from.equals("lista")) {
				response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/usuarios");
			}
    	} else {
			String nombre = (String) request.getParameter("nombre");
			String password = (String) request.getParameter("password");
			String image = (String) request.getParameter("image");

			HttpSession session = request.getSession();
			DtUsuario usr = (DtUsuario) session.getAttribute("usuario");
			DtUsuario usuarioModificado;
			if (usr instanceof DtAsistente) {
				String apellido = (String) request.getParameter("apellido");
				String fechaNacimiento = (String) request.getParameter("fechaNacimiento");
				DtAsistente asistente = new DtAsistente();
				asistente.setApellido(apellido);
				asistente.setFechaNacimiento(fechaNacimiento);
			  usuarioModificado = asistente;
			} else {
				DtOrganizador organizador = new DtOrganizador();
				organizador.setDescripcion((String) request.getParameter("descripcion"));
				organizador.setLink((String) request.getParameter("link"));
				usuarioModificado = organizador;
			}
			usuarioModificado.setNickname((String) usr.getNickname());
			usuarioModificado.setNombre(nombre);
			if (password != null && password.equals("")) {
				usuarioModificado.setPassword(usr.getPassword());
			} else {
				usuarioModificado.setPassword(password);
			}
			System.out.println(image);
			if (image == null || image != null && image.equals("")) {
				usuarioModificado.setImage(usr.getImage());
			} else {
				usuarioModificado.setImage(image);
			}
			String wsUrl = getServletContext().getInitParameter("webServices.url");
			URL wsdlUrl = new URL(wsUrl);
			publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
			publicar.WebServices port = service.getWebServicesPort();
			((BindingProvider) port)
				.getRequestContext()
				.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);;
			
			try {
			port.modificarUsuario(usuarioModificado);
			DtUsuario usuarioActualizado = port.getUsuario(usuarioModificado.getNickname());
			session.setAttribute("usuario", usuarioActualizado);
			response.sendRedirect("/eventos-uy-0.0.1-SNAPSHOT/perfil?nickname=" + usuarioActualizado.getNickname());
			} catch (UsuarioNoExiste_Exception err) {
				err.printStackTrace();
			}
    	}
    }
}