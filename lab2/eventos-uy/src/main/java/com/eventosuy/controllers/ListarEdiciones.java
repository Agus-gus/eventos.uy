package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTEdicion;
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
	    IControladorUsuarios ICU = Factory.getIControladorUsuarios();
	    String evento = (String)req.getAttribute("evento"); /* usar setParameter porque es String? */
	    List<String> ediciones_str = new ArrayList<>();
        if(evento != null && !evento.isEmpty()){
            ediciones_str = ICE.getEvento(evento).getEdiciones();  
        } else {
            String organizador = (String)req.getAttribute("organizador");
            if(organizador != null && !organizador.isEmpty()){
                ediciones_str = ICU.getOrganizador(organizador).getEdiciones();
            } else{
                ediciones_str = ICE.listarEdiciones();
            }    
        }
        List<DTEdicion> ediciones = new ArrayList<DTEdicion>();
        for(String edicion : ediciones_str) {
        	ediciones.add(ICE.getEdicion(edicion));
        }
        
        req.setAttribute("ediciones", ediciones);

	    req.getRequestDispatcher("/WEB-INF/listar/listarEdiciones.jsp").forward(req, resp);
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
