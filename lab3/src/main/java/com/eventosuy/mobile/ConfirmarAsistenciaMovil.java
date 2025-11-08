package com.eventosuy.mobile;

import java.io.IOException;
import java.net.URL;
import java.net.URLEncoder;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

import publicar.DtAsistente;

@WebServlet("/mobile/confirmar-asistencia")
public class ConfirmarAsistenciaMovil extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ConfirmarAsistenciaMovil() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        EstadoSesion estado = (EstadoSesion) session.getAttribute("estado_sesion");
        if (estado != EstadoSesion.LOGIN_CORRECTO) {
            response.sendRedirect(request.getContextPath() + "/mobile/login");
            return;
        }

        DtAsistente usuario = (DtAsistente) session.getAttribute("usuario_logueado");
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/mobile/home");
            return;
        }

        String nombreEdicion = request.getParameter("edicion");
        if (nombreEdicion == null || nombreEdicion.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/mobile/home");
            return;
        }

        try {
            String wsUrl = getServletContext().getInitParameter("webServices.url");
            URL wsdlUrl = new URL(wsUrl);
            publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
            publicar.WebServices port = service.getWebServicesPort();
            ((BindingProvider) port).getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

            // Llamar al servicio para confirmar asistencia
            port.confirmarAsistencia(usuario.getNickname(), nombreEdicion);

            // Redirigir a la página de detalle con indicador de éxito
            String redirect = request.getContextPath() + "/mobile/consultar-edicion?edicion=" + URLEncoder.encode(nombreEdicion, "UTF-8") + "&asistencia=ok";
            response.sendRedirect(redirect);
            return;

        } catch (Exception e) {
            e.printStackTrace();
            String msg = URLEncoder.encode(e.getMessage() != null ? e.getMessage() : "error", "UTF-8");
            String redirect = request.getContextPath() + "/mobile/consultar-edicion?edicion=" + URLEncoder.encode(nombreEdicion, "UTF-8") + "&asistencia=err&msg=" + msg;
            response.sendRedirect(redirect);
            return;
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // No permitir GET
        response.sendRedirect(request.getContextPath() + "/mobile/home");
    }
}
