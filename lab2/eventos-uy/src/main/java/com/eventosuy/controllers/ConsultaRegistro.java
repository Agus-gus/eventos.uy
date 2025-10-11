package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;

import java.util.List;

import com.eventosuy.exceptions.RegistroNoExiste;
import com.eventosuy.exceptions.UsuarioNoExiste;
import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTRegistro;
import com.eventosuy.model.datatypes.DTAsistente;
import com.eventosuy.model.datatypes.DTUsuario;
import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.EstadoEdicion;
import com.eventosuy.model.controladores.Factory;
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
	    		DTEdicion edicion_dt = ICE.getEdicion(edicion);
	    		String asistente = req.getParameter("asistente");
	    		DTRegistro registro = ICU.getRegistro(asistente, edicion);
		        req.setAttribute("registro", registro);
		        req.setAttribute("edicion", edicion_dt);
	    	}
	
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

	    req.getRequestDispatcher("/WEB-INF/consultar/consultaRegistro.jsp").forward(req, resp);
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