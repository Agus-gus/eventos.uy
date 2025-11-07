package com.eventosuy.controllers;

import java.io.IOException;
import java.util.List;
import java.net.URL;

import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/usuarios")
public class Usuarios extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Usuarios() 
	{
		super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException 
	{
    	String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
		List<DtUsuario> usuarios = port.listarDTUsuarios().getItem();

		request.setAttribute("usuarios", usuarios);
		request.getRequestDispatcher("/WEB-INF/usuario/consultaUsuarioLista.jsp").forward(request, response);
    }
}