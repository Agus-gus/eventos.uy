package com.eventosuy.controllers;

import java.io.IOException;
import java.util.List;

import publicar.WebServices;
import publicar.DtUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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
    	publicar.WebServicesService service = new publicar.WebServicesService();
		publicar.WebServices port = service.getWebServicesPort();
		List<DtUsuario> usuarios = port.listarDTUsuarios();

		request.setAttribute("usuarios", usuarios);
		request.getRequestDispatcher("/WEB-INF/usuario/consultaUsuarioLista.jsp").forward(request, response);
    }
}