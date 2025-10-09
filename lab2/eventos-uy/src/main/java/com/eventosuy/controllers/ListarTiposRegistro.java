package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;

import java.util.List;

import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.exceptions.TipoRegistroNoExiste;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.datatypes.DTTipoRegistro;
import com.eventosuy.model.controladores.Factory;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/listarTiposRegistro")
public class ListarTiposRegistro extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarTiposRegistro() {
	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	HttpSession session = req.getSession();
    	String action = (String) req.getParameter("action");
		IControladorEventos ICE = Factory.getIControladorEventos();
		String edicion = (String)req.getParameter("edicion");
		List<String> tiposRegistro_str = new ArrayList<>();
		try {
			tiposRegistro_str = ICE.getEdicion(edicion).getTiposRegistro();
			List<DTTipoRegistro> tiposRegistro = new ArrayList<DTTipoRegistro>();
			for(String tipoRegistro : tiposRegistro_str) {
				tiposRegistro.add(ICE.getTipoRegistro(edicion, tipoRegistro));	
			}
		
			req.setAttribute("tiposRegistro", tiposRegistro);
			req.setAttribute("action", action);
		} catch(EdicionNoExiste e) {
			session.setAttribute("error", "EdicionNoExiste");
			resp.sendRedirect("/eventos-uy/home");
		} catch(TipoRegistroNoExiste e) {
			session.setAttribute("error", "TipoRegistroNoExiste");
			resp.sendRedirect("/eventos-uy/home");
		}

	    req.getRequestDispatcher("/WEB-INF/listar/listarTipoRegistro.jsp").forward(req, resp);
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