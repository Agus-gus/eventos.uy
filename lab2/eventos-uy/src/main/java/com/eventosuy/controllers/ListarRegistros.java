package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;

import java.util.List;

import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.exceptions.EventoNoExiste;
import com.eventosuy.exceptions.UsuarioNoExiste;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.datatypes.DTAsistente;
import com.eventosuy.model.datatypes.DTUsuario;
import com.eventosuy.model.EstadoEdicion;
import com.eventosuy.model.controladores.Factory;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/listarRegistro")
public class ListarRegistros extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarRegistros() {
	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	HttpSession session = req.getSession();
    	DTUsuario usuario = (DTUsuario) session.getAttribute("usuario");
    	IControladorEventos ICE = Factory.getIControladorEventos();
	    IControladorUsuarios ICU = Factory.getIControladorUsuarios();
	    List<String> registros = new ArrayList<>();
	    try {
	    	if(usuario instanceof DTAsistente) {
	    		DTAsistente asistente_dt = (DTAsistente) ICU.getUsuario(usuario.getNickname());
	    		registros = asistente_dt.getRegistros();
	    		List<DTEdicion> registros_edi = new ArrayList<DTEdicion>();
	    		for (String registro : registros) {
	    			registros_edi.add(ICE.getEdicion(registro));
	    		}
	    		req.setAttribute("registros_edi", registros_edi);
	    	} else {
	    		String edicion = req.getParameter("nombre_edicion");
	    		DTEdicion edicion_dt = ICE.getEdicion(edicion);
	    		registros = edicion_dt.getRegistros();
	    		List<DTAsistente> registros_asi = new ArrayList<DTAsistente>();
	    		for(String registro: registros) {
	    			DTAsistente asistente_edi = (DTAsistente)ICU.getUsuario(registro);
	    			registros_asi.add(asistente_edi);
	    		}
		        req.setAttribute("registros_asi", registros_asi);
		        req.setAttribute("edicion", edicion);
	    	}
	
	    } catch(UsuarioNoExiste e) {
	    	session.setAttribute("error", "UsuarioNoExiste");
			resp.sendRedirect("/eventos-uy/home");
	    } catch(EdicionNoExiste e) {
	    	session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy/home");
	    }

	    req.getRequestDispatcher("/WEB-INF/listar/listarRegistros.jsp").forward(req, resp);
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