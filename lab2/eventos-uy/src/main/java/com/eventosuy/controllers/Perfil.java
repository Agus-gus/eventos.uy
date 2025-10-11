package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.time.LocalDate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.datatypes.DTUsuario;
import com.eventosuy.model.datatypes.DTAsistente;
import com.eventosuy.model.datatypes.DTOrganizador;
import com.eventosuy.model.datatypes.DTRegistro;
import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.exceptions.UsuarioNoExiste;
import com.eventosuy.exceptions.RegistroNoExiste;
import com.eventosuy.exceptions.EdicionNoExiste;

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
        String nombre = request.getParameter("nombre");
		String password = request.getParameter("password");

		HttpSession session = request.getSession();
		DTUsuario usr = (DTUsuario) session.getAttribute("usuario");
        DTUsuario usuarioModificado;
        if (usr instanceof DTAsistente) {
			String apellido = request.getParameter("apellido");
			String fechaStr = request.getParameter("fechaNacimiento");
			LocalDate fechaNacimiento = LocalDate.parse(fechaStr);
        	DTAsistente asistente = new DTAsistente();
            asistente.setApellido(apellido);
            asistente.setFechaNacimiento(fechaNacimiento);
          usuarioModificado = asistente;
        } else {
        	DTOrganizador organizador = new DTOrganizador();
            organizador.setDescripcion(request.getParameter("descripcion"));
            organizador.setLink(request.getParameter("link"));
            usuarioModificado = organizador;
        }
        usuarioModificado.setNickname(usr.getNickname());
        usuarioModificado.setNombre(nombre);
        usuarioModificado.setPassword(password);

        IControladorUsuarios ICU = Factory.getIControladorUsuarios();
        ICU.modificarUsuario(usuarioModificado);
        
        try {
        DTUsuario usuarioActualizado = ICU.getUsuario(usuarioModificado.getNickname());
        session.setAttribute("usuario", usuarioActualizado);
		} catch (UsuarioNoExiste err) {
			err.printStackTrace();
		}

        response.sendRedirect("/eventos-uy/perfil?nickname=" + usr.getNickname());
    }
}