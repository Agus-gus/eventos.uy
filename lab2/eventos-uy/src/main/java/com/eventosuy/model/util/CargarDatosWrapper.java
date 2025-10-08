package com.eventosuy.model.util;

import com.eventosuy.model.controladores.IControladorEventos;
import com.eventosuy.model.controladores.IControladorUsuarios;
import com.eventosuy.model.util.cargarDatos;

@SuppressWarnings("serial")
public class CargarDatosWrapper {
    private IControladorEventos ICE;
    private IControladorUsuarios ICU;
    private cargarDatos cDatos;
    private boolean ejec;

    public CargarDatosWrapper(IControladorEventos ICE, IControladorUsuarios ICU) {
        this.ICE = ICE;
        this.ICU = ICU;
        this.ejec = false;
    }

    public void ejec() {
        if (!ejec) {
            cDatos = new cargarDatos(ICU, ICE);
            cDatos.cargarCats();
            cDatos.ejec();
            this.ejec = true;
        }
    }

    public void cargarCats() {
        cDatos = new cargarDatos(ICU, ICE);
        // cDatos.cargarCats();
    }
}