package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import excepciones.EdicionNoExiste;
import excepciones.RegistroNoExiste;
import excepciones.UsuarioNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
        IControladorEventos ICE = Factory.getIControladorEventos();

        String nickname = request.getParameter("nickname");
        try {
        	DTUsuario usuario = ICU.getUsuario(nickname);
			request.setAttribute("usuario", usuario);

        // Registros
        if (usuario instanceof DTAsistente) {
            Map<DTRegistro, DTEdicion> reservas = new LinkedHashMap<>();
            List<String> registros = ((DTAsistente) usuario).getRegistros();
            for (String registro : registros) {
                try {
                    DTRegistro dtRegistro = ICU.getRegistro(usuario.getNickname(), registro);
                    DTEdicion dtEdicion = ICE.getEdicion(dtRegistro.getEdicion());
                    reservas.put(dtRegistro, dtEdicion);
                } catch (UsuarioNoExiste | RegistroNoExiste | EdicionNoExiste e) {
                    e.printStackTrace();
                }
            }
            request.setAttribute("reservas", reservas);
        }

        // Ediciones
        if (usuario instanceof DTOrganizador) {
            List<String> ediciones = ((DTOrganizador) usuario).getEdiciones();
            List<DTEdicion> dtEdiciones = new ArrayList<>();
            for (String edicion : ediciones) {
                try {
                    DTEdicion dtEdicion = ICE.getEdicion(edicion);
                    dtEdiciones.add(dtEdicion);
                } catch (EdicionNoExiste e) {
                    e.printStackTrace();
                }
            }
            request.setAttribute("ediciones", dtEdiciones);
        }

        } catch (UsuarioNoExiste e) {
        	e.printStackTrace();
        }
        request.getRequestDispatcher("/WEB-INF/usuario/perfil.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nombre = (String) request.getParameter("nombre");
		String password = (String) request.getParameter("password");
		String image = (String) request.getParameter("image");

		HttpSession session = request.getSession();
		DTUsuario usr = (DTUsuario) session.getAttribute("usuario");
        DTUsuario usuarioModificado;
        if (usr instanceof DTAsistente) {
			String apellido = (String) request.getParameter("apellido");
			String fechaStr = (String) request.getParameter("fechaNacimiento");
			LocalDate fechaNacimiento = LocalDate.parse(fechaStr);
        	DTAsistente asistente = new DTAsistente();
            asistente.setApellido(apellido);
            asistente.setFechaNacimiento(fechaNacimiento);
          usuarioModificado = asistente;
        } else {
        	DTOrganizador organizador = new DTOrganizador();
            organizador.setDescripcion((String) request.getParameter("descripcion"));
            organizador.setLink((String) request.getParameter("link"));
            usuarioModificado = organizador;
        }
        usuarioModificado.setNickname((String) request.getParameter("nickname"));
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
        IControladorUsuarios ICU = Factory.getIControladorUsuarios();
        ICU.modificarUsuario(usuarioModificado);
        
        try {
        DTUsuario usuarioActualizado = ICU.getUsuario(usuarioModificado.getNickname());
        session.setAttribute("usuario", usuarioActualizado);
        response.sendRedirect("/eventos-uy/perfil?nickname=" + usuarioActualizado.getNickname());
		} catch (UsuarioNoExiste err) {
			err.printStackTrace();
		}
    }
}