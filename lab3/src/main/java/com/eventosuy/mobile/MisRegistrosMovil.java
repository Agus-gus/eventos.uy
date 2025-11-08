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
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

import publicar.DtAsistente;
import publicar.DtRegistro;
import publicar.DtUsuario;

@WebServlet("/mobile/mis-registros")
public class MisRegistrosMovil extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public MisRegistrosMovil() {
		super();
	}

	private void processRequest(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		
		// Verificar que el usuario esté logueado
		HttpSession session = req.getSession();
		EstadoSesion estado = (EstadoSesion) session.getAttribute("estado_sesion");
		
		if (estado != EstadoSesion.LOGIN_CORRECTO) {
			resp.sendRedirect(req.getContextPath() + "/mobile/login");
			return;
		}
		
		DtUsuario usuario = (DtUsuario) session.getAttribute("usuario_logueado");
		if (usuario == null || !(usuario instanceof DtAsistente)) {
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

			System.out.println("=== DEBUG MisRegistrosMovil ===");
			System.out.println("Usuario: " + usuario.getNickname());
			
			// Obtener la lista de nombres de registros
			publicar.StringArray nombresRegistros = port.listarRegistrosDe(usuario.getNickname());
			List<String> listaNombres = nombresRegistros.getItem();
			
			System.out.println("Total registros: " + listaNombres.size());
			
			// Obtener los objetos DtRegistro completos
			List<DtRegistro> registros = new ArrayList<>();
			for (String nombreEdicion : listaNombres) {
				try {
					DtRegistro registro = port.getRegistro(usuario.getNickname(), nombreEdicion);
					registros.add(registro);
					System.out.println("Registro en edición: " + nombreEdicion);
				} catch (Exception e) {
					System.out.println("Error al obtener registro: " + nombreEdicion);
					e.printStackTrace();
				}
			}
			
			System.out.println("Registros obtenidos: " + registros.size());
			System.out.println("=================================");

			req.setAttribute("registros", registros);
			req.getRequestDispatcher("/mobile/mis-registros.jsp").forward(req, resp);

		} catch (Exception e) {
			e.printStackTrace();
			req.setAttribute("error", "Error al cargar los registros: " + e.getMessage());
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
