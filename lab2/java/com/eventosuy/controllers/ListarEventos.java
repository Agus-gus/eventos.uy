package java.com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import java.com.eventosuy.model.controladores.IControladorEventos;
import java.com.eventosuy.model.datatypes.DTEvento;
import java.com.eventosuy.model.controladores.Factory;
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

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {;
	IControladorEventos ICE = Factory.getIControladorEventos();
	List<DTEvento> eventos = ICE.listarDTEventos();
		String action = req.getParameter("action");
		if (action != null && action.equals("ConsultaTipoRegistro"))
			req.setAttribute("eventos", eventos);

	    req.getRequestDispatcher("/WEB-INF/listar/listadoEventos.jsp").forward(req, resp);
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