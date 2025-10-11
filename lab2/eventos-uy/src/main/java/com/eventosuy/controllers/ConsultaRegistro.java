package com.eventosuy.controllers;

import java.io.IOException;

import excepciones.EdicionNoExiste;
import excepciones.RegistroNoExiste;
import excepciones.UsuarioNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/consultaRegistro")
public class ConsultaRegistro extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ConsultaRegistro() {
	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	HttpSession session = req.getSession();
    	DTUsuario usuario = (DTUsuario) session.getAttribute("usuario");
    	IControladorEventos ICE = Factory.getIControladorEventos();
	    IControladorUsuarios ICU = Factory.getIControladorUsuarios();
	    
	    try {
	    	if(usuario instanceof DTAsistente) {
	    		String edicion = req.getParameter("edicion");
	    		DTRegistro registro = ICU.getRegistro(usuario.getNickname(), edicion);
	    		req.setAttribute("registro", registro);
	    	} else {
	    		String edicion = req.getParameter("edicion");
	    		String asistente = req.getParameter("asistente");
				DTEdicion edicion_dt = ICE.getEdicion(edicion);
	    		DTRegistro registro = ICU.getRegistro(asistente, edicion);
		        req.setAttribute("registro", registro);
		        req.setAttribute("edicion", edicion_dt);
	    	}
	    req.getRequestDispatcher("/WEB-INF/tipoRegistro/consultaRegistro.jsp").forward(req, resp);
	
	    } catch(UsuarioNoExiste e) {
	    	session.setAttribute("error", "UsuarioNoExiste");
			resp.sendRedirect("/eventos-uy/home");
	    } catch(RegistroNoExiste e) {
	    	session.setAttribute("error", "RegistroNoExiste");
			resp.sendRedirect("/eventos-uy/home");
	    } catch(EdicionNoExiste e) {
	    	session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy/home");
	    }

	    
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