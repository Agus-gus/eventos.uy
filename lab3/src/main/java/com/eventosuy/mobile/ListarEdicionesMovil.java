package com.eventosuy.mobile;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.ws.BindingProvider;

import publicar.DtEdicion;
import publicar.DtEvento;
import publicar.EstadoEdicion;

@WebServlet("/mobile/listar-ediciones")
public class ListarEdicionesMovil extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ListarEdicionesMovil() {
		super();
	}

	private void processRequest(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		
		String nombreEvento = req.getParameter("evento");
		
		if (nombreEvento == null || nombreEvento.isEmpty()) {
			resp.sendRedirect(req.getContextPath() + "/mobile/home");
			return;
		}

		try {
			String wsUrl = getServletContext().getInitParameter("webServices.url");
			URL wsdlUrl = new URL(wsUrl);
			publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
			publicar.WebServices port = service.getWebServicesPort();
			((BindingProvider) port)
				.getRequestContext()
				.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

			// Obtener el evento
			DtEvento evento = port.getEvento(nombreEvento);
			
			System.out.println("=== DEBUG ListarEdicionesMovil ===");
			System.out.println("Evento: " + nombreEvento);
			
			// Obtener ediciones aprobadas
			List<String> nombresEdiciones = evento.getEdiciones();
			System.out.println("Total ediciones del evento: " + nombresEdiciones.size());
			
			List<DtEdicion> edicionesAprobadas = new ArrayList<>();
			
			for (String nombreEdicion : nombresEdiciones) {
				try {
					DtEdicion edicion = port.getEdicion(nombreEdicion);
					EstadoEdicion estado = edicion.getEstado();
					System.out.println("Edición: " + nombreEdicion + " - Estado: " + estado);
					
					if (EstadoEdicion.ACEPTADA.equals(estado)) {
						edicionesAprobadas.add(edicion);
						System.out.println("  -> Agregada a la lista");
					}
				} catch (Exception e) {
					System.out.println("Error al obtener edición: " + nombreEdicion);
					e.printStackTrace();
				}
			}
			
			System.out.println("Total ediciones aceptadas: " + edicionesAprobadas.size());
			System.out.println("=================================");

			req.setAttribute("evento", evento);
			req.setAttribute("ediciones", edicionesAprobadas);
			req.getRequestDispatcher("/mobile/listar-ediciones.jsp").forward(req, resp);

		} catch (Exception e) {
			e.printStackTrace();
			req.setAttribute("error", "Error al cargar las ediciones: " + e.getMessage());
			req.getRequestDispatcher("/mobile/home").forward(req, resp);
		}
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
