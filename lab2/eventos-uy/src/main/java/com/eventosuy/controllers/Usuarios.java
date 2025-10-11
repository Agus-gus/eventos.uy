package com.eventosuy.controllers;

import java.io.IOException;
import java.util.List;

import logica.controladores.Factory;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTUsuario;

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
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();
		List<DTUsuario> usuarios = ICU.listarDTUsuarios();

		request.setAttribute("usuarios", usuarios);
		request.getRequestDispatcher("/WEB-INF/usuario/consultaUsuarioLista.jsp").forward(request, response);
    }
}