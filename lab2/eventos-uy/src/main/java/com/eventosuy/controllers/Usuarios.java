package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTUsuario;
import com.eventosuy.model.controladores.Factory;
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
		List<DTUsuario> usuarios = ICU.listarUsuarios();

		request.setAttribute("usuarios", usuarios);
		request.getRequestDispatcher("/WEB-INF/usuario/ConsultaUsuarioLista.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException 
{
			 // TODO: implement register user
    }
}