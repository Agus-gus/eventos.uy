package presentacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import excepciones.InstitucionYaExiste;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTInstitucion;

@SuppressWarnings("serial")
public class AltaDeInstitucion extends JInternalFrame {

    private IControladorUsuarios controlUsr;

    private JTextField textFieldNombre;
    private JTextField textFieldDescripcion;
    private JTextField textFieldLink;
    private JLabel lblNombre;
    private JLabel lblDescripcion;
    private JLabel lblLink;

    private JButton btnAceptar;
    private JButton btnCancelar;

    public AltaDeInstitucion(IControladorUsuarios icu) {
        controlUsr = icu;

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Alta de Institucion");
        setBounds(10, 40, 335, 150);
        setSize(380, 160);

        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 100, 120, 120, 0 };
        gridBagLayout.rowHeights = new int[] { 30, 30, 30, 0, 0 };
        gridBagLayout.columnWeights = new double[] { 0.0, 0.0, 0.0, Double.MIN_VALUE };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
        getContentPane().setLayout(gridBagLayout);

        lblNombre = new JLabel("Ingrese Nombre:");
        lblNombre.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblNombre = new GridBagConstraints();
        gbc_lblNombre.fill = GridBagConstraints.BOTH;
        gbc_lblNombre.insets = new Insets(5, 5, 5, 15);
        gbc_lblNombre.gridx = 0;
        gbc_lblNombre.gridy = 0;
        getContentPane().add(lblNombre, gbc_lblNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setColumns(10);
        GridBagConstraints gbc_textFieldNombre = new GridBagConstraints();
        gbc_textFieldNombre.gridwidth = 2;
        gbc_textFieldNombre.fill = GridBagConstraints.BOTH;
        gbc_textFieldNombre.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldNombre.gridx = 1;
        gbc_textFieldNombre.gridy = 0;
        getContentPane().add(textFieldNombre, gbc_textFieldNombre);

        lblDescripcion = new JLabel("Ingrese Descripcion:");
        lblDescripcion.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
        gbc_lblDescripcion.fill = GridBagConstraints.BOTH;
        gbc_lblDescripcion.insets = new Insets(5, 5, 5, 15);
        gbc_lblDescripcion.gridx = 0;
        gbc_lblDescripcion.gridy = 1;
        getContentPane().add(lblDescripcion, gbc_lblDescripcion);

        textFieldDescripcion = new JTextField();
        GridBagConstraints gbc_textFieldDescripcion = new GridBagConstraints();
        gbc_textFieldDescripcion.gridwidth = 2;
        gbc_textFieldDescripcion.fill = GridBagConstraints.BOTH;
        gbc_textFieldDescripcion.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldDescripcion.gridx = 1;
        gbc_textFieldDescripcion.gridy = 1;
        getContentPane().add(textFieldDescripcion, gbc_textFieldDescripcion);
        textFieldDescripcion.setColumns(10);

        lblLink = new JLabel("Ingrese Link:");
        lblLink.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblLink = new GridBagConstraints();
        gbc_lblLink.fill = GridBagConstraints.BOTH;
        gbc_lblLink.insets = new Insets(5, 5, 5, 15);
        gbc_lblLink.gridx = 0;
        gbc_lblLink.gridy = 2;
        getContentPane().add(lblLink, gbc_lblLink);

        textFieldLink = new JTextField();
        textFieldLink.setColumns(10);
        GridBagConstraints gbc_textFieldLink = new GridBagConstraints();
        gbc_textFieldLink.gridwidth = 2;
        gbc_textFieldLink.fill = GridBagConstraints.BOTH;
        gbc_textFieldLink.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldLink.gridx = 1;
        gbc_textFieldLink.gridy = 2;
        getContentPane().add(textFieldLink, gbc_textFieldLink);

        btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                cmdRegistroInstitucionActionPerformed(arg0);
            }
        });

        GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
        gbc_btnAceptar.fill = GridBagConstraints.BOTH;
        gbc_btnAceptar.insets = new Insets(5, 5, 5, 15);
        gbc_btnAceptar.gridx = 1;
        gbc_btnAceptar.gridy = 3;
        getContentPane().add(btnAceptar, gbc_btnAceptar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
                setVisible(false);
            }
        });
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.BOTH;
        gbc_btnCancelar.insets = new Insets(5, 5, 5, 15);
        gbc_btnCancelar.gridx = 2;
        gbc_btnCancelar.gridy = 3;
        getContentPane().add(btnCancelar, gbc_btnCancelar);
        
        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
    	    public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
    	    	limpiarFormulario();
    	    }
        });
    }

    protected void cmdRegistroInstitucionActionPerformed(ActionEvent arg0) {
        String nombre = this.textFieldNombre.getText();
        String descripcion = this.textFieldDescripcion.getText();
        String link = this.textFieldLink.getText();

        if (checkFormulario()) {
            try {
            	DTInstitucion institucion = new DTInstitucion();
            	institucion.setNombre(nombre);
            	institucion.setDescripcion(descripcion);
            	institucion.setLink(link);
                controlUsr.altaInstitucion(institucion);

                JOptionPane.showMessageDialog(this, "La Institucion se ha creado con éxito", "Alta Institucion",
                        JOptionPane.INFORMATION_MESSAGE);

                limpiarFormulario();
                setVisible(false);

            } catch (InstitucionYaExiste error) {
                JOptionPane.showMessageDialog(this, error.getMessage(), "Alta de Institucion", JOptionPane.ERROR_MESSAGE);
            } catch (Exception error) {
                JOptionPane.showMessageDialog(this, "Error al registrar la Institucion: " + error.getMessage(),
                        "Alta de Institucion", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private boolean checkFormulario() {
        String nombre = this.textFieldNombre.getText();
        String descripcion = this.textFieldDescripcion.getText();
        String link = this.textFieldLink.getText();
      
        String camposFaltantes = "";
        List<String> campos = new ArrayList<>();
        if (nombre.equals("")) {
            campos.add("Nombre");
        }
        if (descripcion.equals("")) {
            campos.add("Descripcion");
        }
        if (link.equals("")) {
            campos.add("Link");
        }

        if (!campos.isEmpty()) {
        	camposFaltantes += campos.getFirst();
        	campos.removeFirst();
        	for(String campo : campos) {
        		camposFaltantes += " - " + campo;
        	}
        }
        if (!camposFaltantes.equals("")) {
            JOptionPane.showMessageDialog(this, "Los siguientes campos son requeridos: " + camposFaltantes,
                    "Alta de Institucion",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        /*
         * type checking?
         * try {
         * Integer.parseInt(ciU);
         * } catch (NumberFormatException e) {
         * JOptionPane.showMessageDialog(this, "La CI debe ser un numero",
         * "Registrar Institucion",
         * JOptionPane.ERROR_MESSAGE);
         * return false;
         * }
         */

        return true;
    }

    private void limpiarFormulario() {
        textFieldNombre.setText("");
        textFieldDescripcion.setText("");
        textFieldLink.setText("");
    }
}
