package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import publicar.DtEvento;
import publicar.DtEdicion;
import publicar.DtUsuario;
import publicar.EventoNoExiste_Exception;

import publicar.WebServicesService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/finalizarEvento")
public class FinalizarEvento extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public FinalizarEvento() {
    	super();
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	HttpSession session = req.getSession();
        String nomEvento = req.getParameter("evento");
        String organizador = ((DtUsuario) session.getAttribute("usuario")).getNickname();
        WebServicesService service = new WebServicesService();
        publicar.WebServices port = service.getWebServicesPort();
        try {
            port.finalizarEvento(nomEvento);
        } catch (EventoNoExiste_Exception e) {
            session.setAttribute("error", "EventoNoExiste");
        }
        resp.sendRedirect("listarEventos?organizador=" + organizador + "&action=FinalizarEvento");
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