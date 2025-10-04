package com.eventosuy.controllers;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class Home
 */
@WebServlet("/home")
public class Home extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public Home() {
	super();
    }

    /**
     * inicializa la sesión si no estaba creada
     * 
     * @param request
     */
    public static void initSession(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	HttpSession session = request.getSession();
	if (session.getAttribute("estado_sesion") == null) {
	    session.setAttribute("estado_sesion", EstadoSesion.NO_LOGIN);
	}
	if (session.getAttribute("init_datos") == null) {
	    session.setAttribute("init_datos", false);
	}
    }

    /**
     * Devuelve el estado de la sesión
     * 
     * @param request
     * @return
     */
    public static EstadoSesion getEstado(HttpServletRequest request) {
	return (EstadoSesion) request.getSession().getAttribute("estado_sesion");
    }

    public static boolean getCond(HttpServletRequest request) {
	return (boolean) request.getSession().getAttribute("init_datos");
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	initSession(req, resp);

	if (!getCond(req)) {
	    resp.sendRedirect("/fing-overflow/init");
	    return;
	}

	String category = req.getParameter("category");
	List<DtInfoRutaDeVuelo> rdvs_cat = new ArrayList<>();
	publicar.WebServicesService service = new publicar.WebServicesService();
	publicar.WebServices port = service.getWebServicesPort();

	List<String> rdvs = port.listarRutasDeVuelo().getArr();
	for (String rdv : rdvs) {
	    String aero = port.getNombreAerolineaDeRuta(rdv);
	    try {
		DtInfoRutaDeVuelo dt_rdv = port.getInfoRDV(aero, rdv);
		List<String> cats = dt_rdv.getCats();
		if (category == null || cats.contains(category)) {
		    rdvs_cat.add(dt_rdv);
		}
	    } catch (RutaDeVueloException_Exception err) {
		req.setAttribute("error", "Ruta de vuelo no encontrada");
	    }
	}
	req.setAttribute("rdvs_cat", rdvs_cat);

	// Rutas publicadas por el usuario
	List<String> rutasUsr = new ArrayList<>();
	DtUsuario usr = (DtUsuario) req.getSession().getAttribute("usuario_logueado");
	if (usr instanceof DtAerolinea) {
	    List<DtInfoRutaDeVuelo> rutas = ((DtAerolinea) usr).getRutas();
	    for (DtInfoRutaDeVuelo rdvdt : rutas) {
		rutasUsr.add(rdvdt.getNombre());
	    }
	}
	req.setAttribute("rutas_user", rutasUsr);

	switch (getEstado(req)) {
	case NO_LOGIN:
	    // hace que se ejecute el jsp sin cambiar la url
	    req.getRequestDispatcher("/WEB-INF/home/index.jsp").forward(req, resp);
	    break;
	case LOGIN_INCORRECTO:
	    // hace que se ejecute el jsp sin cambiar la url
	    req.getRequestDispatcher("/WEB-INF/home/index.jsp").forward(req, resp);
	    break;
	case LOGIN_CORRECTO:
	    // manda una redirección a otra URL (cambia la URL)
	    req.getRequestDispatcher("/WEB-INF/home/index.jsp").forward(req, resp);
	    break;
	}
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

    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	HttpSession session = request.getSession(false);
	if (session != null) {
	    session.removeAttribute("estado_sesion");
	    session.removeAttribute("usuario_logueado");
	}
	response.setStatus(HttpServletResponse.SC_OK);
    }
}