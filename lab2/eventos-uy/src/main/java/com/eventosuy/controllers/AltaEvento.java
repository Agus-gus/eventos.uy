package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;

import publicar.EventoYaExiste_Exception;
import publicar.DtEvento;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;
import jakarta.servlet.http.Part;

@WebServlet("/altaEvento")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2, // 2MB
    maxFileSize = 1024 * 1024 * 5,       // 5MB
    maxRequestSize = 1024 * 1024 * 10    // 10MB
)
public class AltaEvento extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AltaEvento() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
		String wsUrl = getServletContext().getInitParameter("webServices.url");
		URL wsdlUrl = new URL(wsUrl);
		publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
		
		
        // Obtener categorías disponibles
        List<String> categorias = port.listarCategorias().getItem();
        request.setAttribute("categorias", categorias);
        
        // Mostrar el formulario
        request.getRequestDispatcher("/WEB-INF/eventos/altaEvento.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        // Verificar sesión
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            // Obtener parámetros del formulario
            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");
            String sigla = request.getParameter("sigla");
            String[] categoriasArray = request.getParameterValues("categorias[]");
            
            // Validaciones del lado del servidor
            List<String> errores = new ArrayList<>();
            
            if (nombre == null || nombre.trim().isEmpty()) {
                errores.add("El nombre del evento es obligatorio");
            }
            
            if (descripcion == null || descripcion.trim().isEmpty()) {
                errores.add("La descripción es obligatoria");
            }
            
            if (sigla == null || sigla.trim().isEmpty()) {
                errores.add("La sigla es obligatoria");
            }
            
            if (categoriasArray == null || categoriasArray.length == 0) {
                errores.add("Debe seleccionar al menos una categoría");
            }
            
            if (!errores.isEmpty()) {
                request.setAttribute("errores", errores);
                request.setAttribute("nombre", nombre);
                request.setAttribute("descripcion", descripcion);
                request.setAttribute("sigla", sigla);
                
				String wsUrl = getServletContext().getInitParameter("webServices.url");
				URL wsdlUrl = new URL(wsUrl);
				publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
				publicar.WebServices port = service.getWebServicesPort();
				((BindingProvider) port)
					.getRequestContext()
					.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
				
				
                List<String> categorias = port.listarCategorias().getItem();
                request.setAttribute("categorias", categorias);
                
                request.getRequestDispatcher("/WEB-INF/eventos/altaEvento.jsp").forward(request, response);
                return;
            }
            
            // Convertir array de categorías a List
            List<String> categorias = new ArrayList<>();
            for (String cat : categoriasArray) {
                categorias.add(cat);
            }
            
            // Manejar la imagen (opcional)
            String imagen = null;
            Part imagenPart = request.getPart("imagen");
            if (imagenPart != null && imagenPart.getSize() > 0) {
                //  Por ahora, solo guardamos el nombre del archivo
                imagen = "placeholder.jpg";
            }
            
            // Crear DtEvento con fecha actual
            LocalDate fechaAlta = LocalDate.now();
            DtEvento dtEvento = new DtEvento();
            dtEvento.setNombre(nombre);
            dtEvento.setDescripcion(descripcion);
            dtEvento.setSigla(sigla);
            dtEvento.setFechaAlta(fechaAlta.toString());
            for (String categoria : categorias) {
                dtEvento.getCategorias().add(categoria);
            }
            dtEvento.setImage(imagen);
            
			String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
			publicar.WebServices port = service.getWebServicesPort();
			((BindingProvider) port)
				.getRequestContext()
				.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
			
            port.altaEvento(dtEvento);
            
            // Éxito: redirigir con mensaje
            request.getSession().setAttribute("mensajeExito", 
                "El evento '" + nombre + "' ha sido creado exitosamente el " + fechaAlta.toString());
            response.sendRedirect(request.getContextPath() + "/home");
            
        } catch (EventoYaExiste_Exception e) {
            // El evento ya existe
            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");
            String sigla = request.getParameter("sigla");
            
            request.setAttribute("errorNombre", "Ya existe un evento con este nombre");
            request.setAttribute("nombre", nombre);
            request.setAttribute("descripcion", descripcion);
            request.setAttribute("sigla", sigla);
            
			String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
			publicar.WebServices port = service.getWebServicesPort();
			((BindingProvider) port)
				.getRequestContext()
				.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

			List<String> categorias = port.listarCategorias().getItem();
			request.setAttribute("categorias", categorias);
            
            request.getRequestDispatcher("/WEB-INF/eventos/altaEvento.jsp").forward(request, response);
            
        } catch (Exception e) {
            // Error inesperado
            e.printStackTrace();
            request.setAttribute("errorGeneral", "Ocurrió un error al crear el evento: " + e.getMessage());

			String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
			publicar.WebServices port = service.getWebServicesPort();
			((BindingProvider) port)
				.getRequestContext()
				.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

            List<String> categorias = port.listarCategorias().getItem();
            request.setAttribute("categorias", categorias);
            
            request.getRequestDispatcher("/WEB-INF/eventos/altaEvento.jsp").forward(request, response);
        }
    }
}
