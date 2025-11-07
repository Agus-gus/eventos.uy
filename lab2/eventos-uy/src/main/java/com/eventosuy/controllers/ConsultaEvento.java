package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;

import publicar.EventoNoExiste_Exception;
import publicar.EdicionNoExiste_Exception;
import publicar.DtEvento;
import publicar.DtEdicion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/consultaEvento")
public class ConsultaEvento extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ConsultaEvento() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    	String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
        
        // Verificar si se está consultando un evento específico
        String nombreEvento = request.getParameter("evento");
        
        if (nombreEvento != null && !nombreEvento.trim().isEmpty()) {
            // Consulta de un evento específico
            try {
                DtEvento evento = port.getEvento(nombreEvento);
                
                // Obtener las ediciones confirmadas
                List<String> nombresEdiciones = evento.getEdiciones();
                List<DtEdicion> edicionesConfirmadas = new ArrayList<>();
                
                if (nombresEdiciones != null) {
                    for (String nombreEdicion : nombresEdiciones) {
                        try {
                            DtEdicion edicion = port.getEdicion(nombreEdicion);
                            // Solo agregar si el estado es "Aceptada"
                            if (edicion.getEstado() != null && edicion.getEstado().name().equalsIgnoreCase("Aceptada")) {
                                edicionesConfirmadas.add(edicion);
                            }
                        } catch (EdicionNoExiste_Exception e) {
                            // Si una edición no existe, simplemente la ignoramos
                            System.err.println("Edición no encontrada: " + nombreEdicion);
                        }
                    }
                }
                
                request.setAttribute("evento", evento);
                request.setAttribute("edicionesConfirmadas", edicionesConfirmadas);
                request.setAttribute("modoDetalle", true);
                request.getRequestDispatcher("/WEB-INF/eventos/consultaEvento.jsp").forward(request, response);
                
            } catch (EventoNoExiste_Exception e) {
                // El evento no existe
                request.setAttribute("error", "El evento '" + nombreEvento + "' no existe");
                request.setAttribute("modoDetalle", false);
                
                // Mostrar lista de eventos con mensaje de error
                List<DtEvento> eventos = port.listarDTEventos().getItem();
                request.setAttribute("eventos", eventos);
                request.getRequestDispatcher("/WEB-INF/eventos/consultaEvento.jsp").forward(request, response);
                
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "Error al consultar el evento: " + e.getMessage());
                request.setAttribute("modoDetalle", false);
                
                List<DtEvento> eventos = port.listarDTEventos().getItem();
                request.setAttribute("eventos", eventos);
                request.getRequestDispatcher("/WEB-INF/eventos/consultaEvento.jsp").forward(request, response);
            }
            
        } else {
            // Listar todos los eventos
            try {
                List<DtEvento> eventos = port.listarDTEventos().getItem();
                request.setAttribute("eventos", eventos);
                request.setAttribute("modoDetalle", false);
                request.getRequestDispatcher("/WEB-INF/eventos/consultaEvento.jsp").forward(request, response);
                
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "Error al listar los eventos: " + e.getMessage());
                request.getRequestDispatcher("/WEB-INF/eventos/consultaEvento.jsp").forward(request, response);
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
