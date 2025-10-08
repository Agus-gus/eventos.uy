package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.eventosuy.model.util.CargarDatosWrapper;
import com.eventosuy.exceptions.UsuarioNoExiste;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTUsuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/init")
public class Init extends HttpServlet {
	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public Init() {
		super();
	}

	private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		if ((boolean) session.getAttribute("init_datos"))
			throw new ServletException("Sesion ya fue previamente inicializada");

		session.setAttribute("init_datos", true);
		
		IControladorEventos ICE = Factory.getIControladorEventos();
		IControladorUsuarios ICU = Factory.getIControladorUsuarios();

		CargarDatosWrapper cDatos = new CargarDatosWrapper(ICE, ICU);
		cDatos.ejec();

		resp.sendRedirect("/eventos-uy/home");
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

}