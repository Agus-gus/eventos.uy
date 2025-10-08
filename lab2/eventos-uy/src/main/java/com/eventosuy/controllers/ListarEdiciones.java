package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.datatypes.DTEvento;
import com.eventosuy.model.controladores.Factory;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/listarEdiciones")
public class ListarEdiciones extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListarEdiciones() {
	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {;
	    IControladorEventos ICE = Factory.getIControladorEventos();
	    List<DTEvento> eventos = ICE.listarDTEventos();
        List<DTEdicion> ediciones = new ArrayList<>();
	    String evento = (String)req.getParameter("evento");
        if(evento != null && !evento.isEmpty()){
            ediciones = ICE.listarDTEdiciones(evento);  
        } else {
            String organizador = (String)req.getParameter("organizador");
            if(organizador != null && !organizador.isEmpty()){
                ediciones = ICE.listarDTEdicionesOrganizador(organizador);
            } else{
                ediciones = ICE.listarDTEdiciones();
            }    
        }
        req.setAttribute("ediciones", ediciones);

	    req.getRequestDispatcher("/WEB-INF/listar/listadoEdiciones.jsp").forward(req, resp);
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
