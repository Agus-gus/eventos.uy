package com.eventosuy.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

<<<<<<< HEAD
import excepciones.EventoNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTEvento;
=======
import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.exceptions.EventoNoExiste;
import com.eventosuy.model.controladores.Factory;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.datatypes.DTEvento;
>>>>>>> ccafa13 (PMD y Ceckstyle)

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/consultaEvento")
public class ConsultaEvento extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ConsultaEvento() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        IControladorEventos ice = Factory.getIControladorEventos();
        
        // Verificar si se está consultando un evento específico
        String nombreEvento = request.getParameter("evento");
        
        if (nombreEvento != null && !nombreEvento.trim().isEmpty()) {
            // Consulta de un evento específico
            try {
                DTEvento evento = ice.getEvento(nombreEvento);
                
                // Obtener las ediciones confirmadas
                List<String> nombresEdiciones = evento.getEdiciones();
                List<DTEdicion> edicionesConfirmadas = new ArrayList<>();
                
                if (nombresEdiciones != null) {
                    for (String nombreEdicion : nombresEdiciones) {
                        try {
                            DTEdicion edicion = ice.getEdicion(nombreEdicion);
                            // Solo agregar si el estado es "Aceptada"
                            if (edicion.getEstado() != null && edicion.getEstado().equalsIgnoreCase("Aceptada")) {
                                edicionesConfirmadas.add(edicion);
                            }
                        } catch (EdicionNoExiste e) {
                            // Si una edición no existe, simplemente la ignoramos
                            System.err.println("Edición no encontrada: " + nombreEdicion);
                        }
                    }
                }
                
                request.setAttribute("evento", evento);
                request.setAttribute("edicionesConfirmadas", edicionesConfirmadas);
                request.setAttribute("modoDetalle", true);
                request.getRequestDispatcher("/WEB-INF/eventos/consultaEvento.jsp").forward(request, response);
                
            } catch (EventoNoExiste e) {
                // El evento no existe
                request.setAttribute("error", "El evento '" + nombreEvento + "' no existe");
                request.setAttribute("modoDetalle", false);
                
                // Mostrar lista de eventos con mensaje de error
                List<DTEvento> eventos = ice.listarDTEventos();
                request.setAttribute("eventos", eventos);
                request.getRequestDispatcher("/WEB-INF/eventos/consultaEvento.jsp").forward(request, response);
                
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "Error al consultar el evento: " + e.getMessage());
                request.setAttribute("modoDetalle", false);
                
                List<DTEvento> eventos = ice.listarDTEventos();
                request.setAttribute("eventos", eventos);
                request.getRequestDispatcher("/WEB-INF/eventos/consultaEvento.jsp").forward(request, response);
            }
            
        } else {
            // Listar todos los eventos
            try {
                List<DTEvento> eventos = ice.listarDTEventos();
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
