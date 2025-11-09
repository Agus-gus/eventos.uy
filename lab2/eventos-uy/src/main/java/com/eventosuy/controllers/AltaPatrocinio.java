package com.eventosuy.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.net.URL;

import publicar.CostoRegistrosGratuitos_Exception;
import publicar.EdicionNoExiste_Exception;
import publicar.EventoNoExiste_Exception;
import publicar.InstitucionNoExiste_Exception;
import publicar.TipoRegistroNoExiste_Exception;
import publicar.YaExistePatrocinio_Exception;
import publicar.DtEdicion;
import publicar.DtEvento;
import publicar.DtPatrocinio;
import publicar.NivelPatrocinio;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.ws.BindingProvider;

@WebServlet("/altaPatrocinio")
public class AltaPatrocinio extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AltaPatrocinio() {
      super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException{
      String nombreEdicion = request.getParameter("edicion");

      String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
		publicar.WebServices port = service.getWebServicesPort();
		((BindingProvider) port)
			.getRequestContext()
			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
      DtEdicion edicion = null;
      DtEvento evento = null;
      try {
          edicion = port.getEdicion(nombreEdicion);
          if (edicion != null) {
              evento = port.getEvento(edicion.getEvento());
          }
      } catch (Exception e) {
          e.printStackTrace();
      }
      List<String> instituciones = port.listarInstituciones().getItem();

      request.setAttribute("edicion", edicion);
      request.setAttribute("evento", evento);
      request.setAttribute("instituciones", instituciones);

		  request.getRequestDispatcher("/WEB-INF/patrocinio/altaPatrocinio.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException{


        		String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
        		publicar.WebServices port = service.getWebServicesPort();
        		((BindingProvider) port)
        			.getRequestContext()
        			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);

        String edicion = request.getParameter("edicion");
        String institucion = request.getParameter("institucion");
        String tipoRegistro = request.getParameter("tipoRegistro");
        int cantidad = Integer.parseInt(request.getParameter("cantidadRegistros"));
        float monto = Float.parseFloat(request.getParameter("monto"));
        String nivelStr = request.getParameter("nivelPatrocinio");
        String codigo = request.getParameter("codigo");
        LocalDate fechaAlta = LocalDate.now();

        NivelPatrocinio nivel = NivelPatrocinio.fromValue(nivelStr);

        DtPatrocinio patrocinio = new DtPatrocinio();
        patrocinio.setCodigo(codigo);
        patrocinio.setFechaAlta(fechaAlta.toString());
        patrocinio.setMonto(monto);
        patrocinio.setCantidadRegistros(cantidad);
        patrocinio.setNivelPatrocinio(nivel);
        patrocinio.setTipoRegistro(tipoRegistro);
        patrocinio.setEdicion(edicion);
        patrocinio.setInstitucion(institucion);

        try {
          port.altaPatrocinio(patrocinio);
          request.setAttribute("exito", "El patrocinio fue creado exitosamente.");
          reenviarConDatos(request, response, patrocinio);
        } catch (EdicionNoExiste_Exception e) {
          request.setAttribute("error", "La edición especificada no existe.");
          reenviarConDatos(request, response, patrocinio);
        } catch (InstitucionNoExiste_Exception e) {
          request.setAttribute("error", "La institución seleccionada no existe.");
          reenviarConDatos(request, response, patrocinio);
        } catch (TipoRegistroNoExiste_Exception e) {
          request.setAttribute("error", "El tipo de registro seleccionado no existe.");
          reenviarConDatos(request, response, patrocinio);
        } catch (CostoRegistrosGratuitos_Exception e) {
          request.setAttribute("error", e.getMessage());

          // Reenviar con los datos ingresados, except monto y cantidad
          DtPatrocinio parcial = new DtPatrocinio();
          parcial.setCodigo(codigo);
          parcial.setFechaAlta(fechaAlta.toString());
          parcial.setNivelPatrocinio(nivel);
          parcial.setTipoRegistro(tipoRegistro);
          parcial.setEdicion(edicion);
          parcial.setInstitucion(institucion);

          request.setAttribute("patrocinio", parcial);
          reenviarConDatos(request, response, parcial);
        } catch (YaExistePatrocinio_Exception e) {
          request.setAttribute("error", "Ya existe un patrocinio de la institución para la edición " + edicion);
          // Reenviar con los datos ingresados, excepto la institucion
          DtPatrocinio parcial = new DtPatrocinio();
          parcial.setCodigo(codigo);
          parcial.setFechaAlta(fechaAlta.toString());
          parcial.setMonto(monto);
          parcial.setCantidadRegistros(cantidad);
          parcial.setNivelPatrocinio(nivel);
          parcial.setTipoRegistro(tipoRegistro);
          parcial.setEdicion(edicion);

          request.setAttribute("patrocinio", parcial);
          reenviarConDatos(request, response, parcial);
        }
    }

    private void reenviarConDatos(HttpServletRequest request, HttpServletResponse response, DtPatrocinio patrocinio)
            throws ServletException, IOException {
      try {
    	  String wsUrl = getServletContext().getInitParameter("webServices.url");
URL wsdlUrl = new URL(wsUrl);
publicar.WebServicesService service = new publicar.WebServicesService(wsdlUrl);
  		publicar.WebServices port = service.getWebServicesPort();
  		((BindingProvider) port)
  			.getRequestContext()
  			.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsUrl);
        DtEdicion edicion = port.getEdicion(patrocinio.getEdicion());
        DtEvento evento = port.getEvento(edicion.getEvento());
        List<String> instituciones = port.listarInstituciones().getItem();

        request.setAttribute("edicion", edicion);
        request.setAttribute("evento", evento);
        request.setAttribute("instituciones", instituciones);

        request.getRequestDispatcher("/WEB-INF/patrocinio/altaPatrocinio.jsp").forward(request, response);
      } catch (EdicionNoExiste_Exception e) {
          request.setAttribute("error", "La edición no existe: " + e.getMessage());
          request.getRequestDispatcher("/WEB-INF/patrocinio/altaPatrocinio.jsp").forward(request, response);
      } catch (EventoNoExiste_Exception e) {
          request.setAttribute("error", "El evento no existe: " + e.getMessage());
          request.getRequestDispatcher("/WEB-INF/patrocinio/altaPatrocinio.jsp").forward(request, response);
      }
    }

}