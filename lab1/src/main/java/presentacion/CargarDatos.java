package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;

import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import test.cargarDatos;

@SuppressWarnings("serial")
public class CargarDatos extends JInternalFrame {

    private IControladorEventos ICE;
    private IControladorUsuarios ICU;
    private cargarDatos cDatos;
    private boolean ejec;

    public CargarDatos(IControladorEventos ICE, IControladorUsuarios ICU) {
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
            JOptionPane.showMessageDialog(
                    this,
                    "Se cargaron los datos exitosamente.",
                    "Cargar datos",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Ya se cargaron los datos previamente.",
                    "Cargar datos",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void cargarCats() {
        cDatos = new cargarDatos(ICU, ICE);
        // cDatos.cargarCats();
    }
}
