package com.eventosuy.controllers;

import java.io.IOException;

import test.cargarDatos;

import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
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

		cargarDatos cDatos = new cargarDatos(ICU, ICE);
		cDatos.cargarCats();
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