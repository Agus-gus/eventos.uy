package com.eventosuy.mobile;

import java.io.IOException;
import java.net.URL;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

import publicar.DtAsistente;
import publicar.DtEdicion;
import publicar.DtRegistro;

@WebServlet("/mobile/consultar-edicion")
public class ConsultarEdicionMovil extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ConsultarEdicionMovil() {
		super();
	}

	private void processRequest(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		
		String nombreEvento = req.getParameter("evento");
		String nombreEdicion = req.getParameter("edicion");
		
		System.out.println("=== DEBUG ConsultarEdicionMovil ===");
		System.out.println("Evento: " + nombreEvento);
		System.out.println("Edicion: " + nombreEdicion);
		
		if (nombreEdicion == null) {
			System.out.println("Parámetro edicion nulo, redirigiendo al home");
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

			// Obtener la edición
			DtEdicion edicion = port.getEdicion(nombreEdicion);
			
			// Si no viene el nombre del evento, obtenerlo de la edición
			if (nombreEvento == null || nombreEvento.isEmpty()) {
				nombreEvento = edicion.getEvento();
				System.out.println("Evento obtenido de la edición: " + nombreEvento);
			}
			
			// Obtener los tipos de registro completos
			java.util.List<publicar.DtTipoRegistro> tiposRegistro = new java.util.ArrayList<>();
			if (edicion.getTiposRegistro() != null) {
				for (String nombreTipo : edicion.getTiposRegistro()) {
					try {
						publicar.DtTipoRegistro tipo = port.getTipoRegistro(nombreEdicion, nombreTipo);
						tiposRegistro.add(tipo);
					} catch (Exception e) {
						System.out.println("Error al obtener tipo registro: " + nombreTipo);
					}
				}
			}
			
			// Obtener los patrocinios completos
			java.util.List<publicar.DtPatrocinio> patrocinios = new java.util.ArrayList<>();
			if (edicion.getPatrocinios() != null) {
				for (String nombrePatrocinio : edicion.getPatrocinios()) {
					try {
						publicar.DtPatrocinio patrocinio = port.getPatrocinio(nombreEdicion, nombrePatrocinio);
						patrocinios.add(patrocinio);
					} catch (Exception e) {
						System.out.println("Error al obtener patrocinio: " + nombrePatrocinio);
					}
				}
			}
			
			// Verificar si el usuario está logueado
			HttpSession session = req.getSession();
			EstadoSesion estado = (EstadoSesion) session.getAttribute("estado_sesion");
			boolean usuarioLogueado = (estado == EstadoSesion.LOGIN_CORRECTO);
			
			// Si está logueado, verificar si tiene registro en esta edición
			publicar.DtRegistro registroUsuario = null;
			if (usuarioLogueado) {
				publicar.DtUsuario usuario = (publicar.DtUsuario) session.getAttribute("usuario_logueado");
				if (usuario != null) {
					try {
						registroUsuario = port.getRegistro(usuario.getNickname(), nombreEdicion);
						System.out.println("Usuario " + usuario.getNickname() + " tiene registro en " + nombreEdicion);
					} catch (Exception e) {
						// El usuario no tiene registro en esta edición
						System.out.println("Usuario no tiene registro en esta edición");
					}
				}
			}

			req.setAttribute("edicion", edicion);
			req.setAttribute("evento", nombreEvento);
			req.setAttribute("usuarioLogueado", usuarioLogueado);
			req.setAttribute("tiposRegistro", tiposRegistro);
			req.setAttribute("patrocinios", patrocinios);
			req.setAttribute("registroUsuario", registroUsuario);
			
			System.out.println("Forwarding a consultar-edicion.jsp");
			req.getRequestDispatcher("/mobile/consultar-edicion.jsp").forward(req, resp);

		} catch (Exception e) {
			System.out.println("Error en ConsultarEdicionMovil: " + e.getMessage());
			e.printStackTrace();
			req.setAttribute("error", "Error al cargar la edición: " + e.getMessage());
			resp.sendRedirect(req.getContextPath() + "/mobile/home");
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
