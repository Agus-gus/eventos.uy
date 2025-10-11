package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import com.eventosuy.model.controladores.Factory;
import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.datatypes.DTEdicion;
import com.eventosuy.model.datatypes.DTEvento;
import com.eventosuy.model.datatypes.DTPatrocinio;
import com.eventosuy.model.enums.NivelPatrocinio;

import com.eventosuy.exceptions.CostoRegistrosGratuitos;
import com.eventosuy.exceptions.EdicionNoExiste;
import com.eventosuy.exceptions.EventoNoExiste;
import com.eventosuy.exceptions.InstitucionNoExiste;
import com.eventosuy.exceptions.TipoRegistroNoExiste;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/altaPatrocinio")
public class AltaPatrocinio extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AltaPatrocinio() {
      super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException{
      String nombreEdicion = request.getParameter("edicion");

      IControladorEventos ICE = Factory.getIControladorEventos();
      IControladorUsuarios ICU = Factory.getIControladorUsuarios();
      DTEdicion edicion = null;
      DTEvento evento = null;
      try {
          edicion = ICE.getEdicion(nombreEdicion);
          if (edicion != null) {
              evento = ICE.getEvento(edicion.getEvento());
          }
      } catch (Exception e) {
          e.printStackTrace();
      }
      List<String> instituciones = ICU.listarInstituciones();

      request.setAttribute("edicion", edicion);
      request.setAttribute("evento", evento);
      request.setAttribute("instituciones", instituciones);

		  request.getRequestDispatcher("/WEB-INF/patrocinio/altaPatrocinio.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException{

        IControladorEventos ICE = Factory.getIControladorEventos();

        String edicion = request.getParameter("edicion");
        String institucion = request.getParameter("institucion");
        String tipoRegistro = request.getParameter("tipoRegistro");
        int cantidad = Integer.parseInt(request.getParameter("cantidadRegistros"));
        float monto = Float.parseFloat(request.getParameter("monto"));
        String nivelStr = request.getParameter("nivelPatrocinio");
        String codigo = request.getParameter("codigo");
        String fechaStr = request.getParameter("fechaAlta");
        LocalDate fechaAlta = LocalDate.parse(fechaStr);

        NivelPatrocinio nivel = NivelPatrocinio.valueOf(nivelStr);

        DTPatrocinio patrocinio = new DTPatrocinio();
        patrocinio.setCodigo(codigo);
        patrocinio.setFechaAlta(fechaAlta);
        patrocinio.setMonto(monto);
        patrocinio.setCantidadRegistros(cantidad);
        patrocinio.setNivelPatrocinio(nivel);
        patrocinio.setTipoRegistro(tipoRegistro);
        patrocinio.setEdicion(edicion);
        patrocinio.setInstitucion(institucion);

        try {
          ICE.altaPatrocinio(patrocinio);
          request.setAttribute("exito", "El patrocinio fue creado exitosamente.");
          reenviarConDatos(request, response, patrocinio);
        } catch (EdicionNoExiste e) {
          request.setAttribute("error", "La edición especificada no existe.");
          reenviarConDatos(request, response, patrocinio);
        } catch (InstitucionNoExiste e) {
          request.setAttribute("error", "La institución seleccionada no existe.");
          reenviarConDatos(request, response, patrocinio);
        } catch (TipoRegistroNoExiste e) {
          request.setAttribute("error", "El tipo de registro seleccionado no existe.");
          reenviarConDatos(request, response, patrocinio);
        } catch (CostoRegistrosGratuitos e) {
          request.setAttribute("error", e.getMessage());

          // Reenviar con los datos ingresados
          DTPatrocinio parcial = new DTPatrocinio();
          parcial.setCodigo(codigo);
          parcial.setFechaAlta(fechaAlta);
          parcial.setNivelPatrocinio(nivel);
          parcial.setTipoRegistro(tipoRegistro);
          parcial.setEdicion(edicion);
          parcial.setInstitucion(institucion);

          request.setAttribute("patrocinio", parcial);
          reenviarConDatos(request, response, parcial);
      }
    }

    private void reenviarConDatos(HttpServletRequest request, HttpServletResponse response, DTPatrocinio patrocinio)
            throws ServletException, IOException {
      try {
        IControladorEventos ICE = Factory.getIControladorEventos();
        IControladorUsuarios ICU = Factory.getIControladorUsuarios();
        DTEdicion edicion = ICE.getEdicion(patrocinio.getEdicion());
        DTEvento evento = ICE.getEvento(edicion.getEvento());
        List<String> instituciones = ICU.listarInstituciones();

        request.setAttribute("edicion", edicion);
        request.setAttribute("evento", evento);
        request.setAttribute("instituciones", instituciones);

        request.getRequestDispatcher("/WEB-INF/patrocinio/altaPatrocinio.jsp").forward(request, response);
      } catch (EdicionNoExiste e) {
          request.setAttribute("error", "La edición no existe: " + e.getMessage());
          request.getRequestDispatcher("/WEB-INF/patrocinio/altaPatrocinio.jsp").forward(request, response);
      } catch (EventoNoExiste e) {
          request.setAttribute("error", "El evento no existe: " + e.getMessage());
          request.getRequestDispatcher("/WEB-INF/patrocinio/altaPatrocinio.jsp").forward(request, response);
      }
    }
}