package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.datatypes.DTTipoRegistro;
import com.eventosuy.model.controladores.Factory;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/listarEventos")
public class ListarEventos extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarEventos() {
	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		IControladorEventos ICE = Factory.getIControladorEventos();
		String edicion = (String)req.getAttribute("edicion");
		List<String> tiposRegistro_str = ICE.getEdicion(edicion).getTiposRegistro();
		List<DTTipoRegistro> tiposRegistro = new ArrayList<DTTipoRegistro>();
		for(String tipoRegistro : tiposRegistro_str) {
			tiposRegistro.add(ICE.getTipoRegistro(edicion, tipoRegistro));
		}
		String action = (String)req.getParameter("action");
		if (action != null && action.equals("ConsultaTipoRegistro"))
			req.setAttribute("tiposRegistro", tiposRegistro);
			req.setAttribute("action", action);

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