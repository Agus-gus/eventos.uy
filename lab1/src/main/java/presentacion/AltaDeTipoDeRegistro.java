package presentacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;


import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


import logica.controladores.IControladorEventos;

import logica.datatypes.DTEvento;
import logica.datatypes.DTTipoRegistro;

import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JButton;

@SuppressWarnings("serial")
public class AltaDeTipoDeRegistro extends JInternalFrame {
	
	private IControladorEventos controlEvt;
	
	private GridBagLayout gridBagLayout;
	
	private JComboBox<String> comboBoxEventos;
	private JComboBox<String> comboBoxEdiciones;
	
	
	//lbl Titulos
	private JLabel lblEventos;
	private JLabel lblEdiciones;
	private JLabel lblNombre;
	private JLabel lblDescripcion;
	private JLabel lblCosto;
	private JLabel lblCupos;
	
	
	
	//lbl Valores
	private JTextArea lblValorDescripcion;
	private JTextField lblValorNombre;
	private JTextField lblValorCosto;
	private JTextField lblValorCupos;
	
	
	private JButton btnAltaTipoRegistro;
	private JButton btnCancelar;
	
	
	
	public AltaDeTipoDeRegistro(IControladorEventos ctrlEve) {
		
		this.controlEvt = ctrlEve;
		
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Alta de Tipo de Registro");
        setBounds(10, 40, 390, 387);

        gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 113, 119, 119, 0, 0 };
        gridBagLayout.rowHeights = new int[] { 30, 30, 33, 32, 30, 30, 30, 30, 30, 0, 0, 0 };
        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0, 0.0, Double.MIN_VALUE };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0,
                Double.MIN_VALUE };
        getContentPane().setLayout(gridBagLayout);
	
	
        lblEventos = new JLabel("Eventos:");
        GridBagConstraints gbc_lblEventos = new GridBagConstraints();
        gbc_lblEventos.anchor = GridBagConstraints.EAST;
        gbc_lblEventos.insets = new Insets(10, 0, 5, 5);
        gbc_lblEventos.gridx = 0;
        gbc_lblEventos.gridy = 0;
        getContentPane().add(lblEventos, gbc_lblEventos);;

        comboBoxEventos = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxEventos = new GridBagConstraints();
        gbc_comboBoxEventos.gridwidth = 3;
        gbc_comboBoxEventos.insets = new Insets(10, 0, 5, 10);
    	gbc_comboBoxEventos.fill = GridBagConstraints.HORIZONTAL;
    	gbc_comboBoxEventos.gridx = 1;
    	gbc_comboBoxEventos.gridy = 0;
    	getContentPane().add(comboBoxEventos, gbc_comboBoxEventos);
    	comboBoxEventos.addActionListener(new ActionListener() {
    		@Override
    		public void actionPerformed(ActionEvent e) {
    			if (comboBoxEventos.getSelectedIndex() > 0) {
    				String nomEvento = (String) comboBoxEventos.getSelectedItem();
    				populateEdiciones(nomEvento);
    			} else {
    				clearForm(false, true);
    			}
    		}
    	});

    	lblEdiciones = new JLabel("Ediciones:");
    	GridBagConstraints gbc_lblEdiciones = new GridBagConstraints();
    	gbc_lblEdiciones.anchor = GridBagConstraints.EAST;
    	gbc_lblEdiciones.insets = new Insets(0, 0, 5, 5);
    	gbc_lblEdiciones.gridx = 0;
    	gbc_lblEdiciones.gridy = 1;
    	getContentPane().add(lblEdiciones, gbc_lblEdiciones);
    
    	comboBoxEdiciones = new JComboBox<String>();
    	GridBagConstraints gbc_comboBoxEdiciones = new GridBagConstraints();
    	gbc_comboBoxEdiciones.gridwidth = 3;
    	gbc_comboBoxEdiciones.insets = new Insets(0, 0, 5, 10);
    	gbc_comboBoxEdiciones.fill = GridBagConstraints.HORIZONTAL;
    	gbc_comboBoxEdiciones.gridx = 1;
    	gbc_comboBoxEdiciones.gridy = 1;
    	getContentPane().add(comboBoxEdiciones, gbc_comboBoxEdiciones);
    	
    	comboBoxEdiciones.addActionListener(new ActionListener() {
    		@Override
    		public void actionPerformed(ActionEvent e) {
    			if (comboBoxEdiciones.getSelectedIndex() > 0) {
    				displayForm();
    			} else {
    				clearForm(false, false);
    			}
    		}
    	});
    	
    	
    	lblNombre = new JLabel("Nombre:");
    	GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
    	gbc_lblNewLabel.anchor = GridBagConstraints.EAST;
    	gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
    	gbc_lblNewLabel.gridx = 0;
    	gbc_lblNewLabel.gridy = 2;
    	getContentPane().add(lblNombre, gbc_lblNewLabel);
    	lblNombre.setVisible(false);
    	
    	lblValorNombre = new JTextField();
    	GridBagConstraints gbc_textField = new GridBagConstraints();
    	gbc_textField.gridwidth = 2;
    	gbc_textField.insets = new Insets(0, 0, 5, 5);
    	gbc_textField.fill = GridBagConstraints.HORIZONTAL;
    	gbc_textField.gridx = 1;
    	gbc_textField.gridy = 2;
    	getContentPane().add(lblValorNombre, gbc_textField);
    	lblValorNombre.setColumns(10);
    	lblValorNombre.setVisible(false);
    	
    	lblDescripcion = new JLabel("Descripción:");
    	GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
    	gbc_lblDescripcion.anchor = GridBagConstraints.EAST;
    	gbc_lblDescripcion.insets = new Insets(0, 0, 5, 5);
    	gbc_lblDescripcion.gridx = 0;
    	gbc_lblDescripcion.gridy = 3;
    	getContentPane().add(lblDescripcion, gbc_lblDescripcion);
    	lblDescripcion.setVisible(false);
    	
    	lblValorDescripcion = new JTextArea();
    	GridBagConstraints gbc_lblValorDescripcion = new GridBagConstraints();
    	gbc_lblValorDescripcion.gridheight = 3;
    	gbc_lblValorDescripcion.gridwidth = 2;
    	gbc_lblValorDescripcion.insets = new Insets(0, 0, 5, 5);
    	gbc_lblValorDescripcion.fill = GridBagConstraints.BOTH;
    	gbc_lblValorDescripcion.gridx = 1;
    	gbc_lblValorDescripcion.gridy = 3;
    	getContentPane().add(lblValorDescripcion, gbc_lblValorDescripcion);
    	lblValorDescripcion.setVisible(false);
    	
    	lblCosto = new JLabel("Costo:");
    	GridBagConstraints gbc_lblCosto = new GridBagConstraints();
    	gbc_lblCosto.anchor = GridBagConstraints.EAST;
    	gbc_lblCosto.insets = new Insets(0, 0, 5, 5);
    	gbc_lblCosto.gridx = 0;
    	gbc_lblCosto.gridy = 6;
    	getContentPane().add(lblCosto, gbc_lblCosto);
    	lblCosto.setVisible(false);
    	
    	lblValorCosto = new JTextField();
    	GridBagConstraints gbc_lblValorCosto = new GridBagConstraints();
    	gbc_lblValorCosto.insets = new Insets(0, 0, 5, 5);
    	gbc_lblValorCosto.fill = GridBagConstraints.HORIZONTAL;
    	gbc_lblValorCosto.gridx = 1;
    	gbc_lblValorCosto.gridy = 6;
    	getContentPane().add(lblValorCosto, gbc_lblValorCosto);
    	lblValorCosto.setColumns(10);
    	lblValorCosto.setVisible(false);
    	
    	lblCupos = new JLabel("Cupos:");
    	GridBagConstraints gbc_lblCupos = new GridBagConstraints();
    	gbc_lblCupos.anchor = GridBagConstraints.EAST;
    	gbc_lblCupos.insets = new Insets(0, 0, 5, 5);
    	gbc_lblCupos.gridx = 0;
    	gbc_lblCupos.gridy = 7;
    	getContentPane().add(lblCupos, gbc_lblCupos);
    	lblCupos.setVisible(false);
    	
    	lblValorCupos = new JTextField();
    	GridBagConstraints gbc_lblValorCupos = new GridBagConstraints();
    	gbc_lblValorCupos.insets = new Insets(0, 0, 5, 5);
    	gbc_lblValorCupos.fill = GridBagConstraints.HORIZONTAL;
    	gbc_lblValorCupos.gridx = 1;
    	gbc_lblValorCupos.gridy = 7;
    	getContentPane().add(lblValorCupos, gbc_lblValorCupos);
    	lblValorCupos.setColumns(10);
    	lblValorCupos.setVisible(false);
    	
        
        
        
        btnAltaTipoRegistro = new JButton("Dar de Alta Tipo de Registro");
        GridBagConstraints gbc_btnAltaTipoRegistro = new GridBagConstraints();
        gbc_btnAltaTipoRegistro.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnAltaTipoRegistro.gridwidth = 3;
        gbc_btnAltaTipoRegistro.insets = new Insets(5, 0, 5, 10);
        gbc_btnAltaTipoRegistro.gridx = 1;
        gbc_btnAltaTipoRegistro.gridy = 8;
        getContentPane().add(btnAltaTipoRegistro, gbc_btnAltaTipoRegistro);
        btnAltaTipoRegistro.setVisible(false);
		btnAltaTipoRegistro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = lblValorNombre.getText();
				String descripcion = lblValorDescripcion.getText();
				String edicion = (String) comboBoxEdiciones.getSelectedItem();
				try{
					float costo = Float.parseFloat(lblValorCosto.getText());
					int cupos = Integer.parseInt(lblValorCupos.getText());
					darAltaTipoRegistro(edicion, nombre, descripcion, costo, cupos);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(
							AltaDeTipoDeRegistro.this,
							"Error en los valores ingresados. Por favor, verifique los campos.",
							"Error",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
			}
		});
        
        btnCancelar = new JButton("Cancelar");
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnCancelar.gridwidth = 3;
        gbc_btnCancelar.insets = new Insets(0, 0, 10, 10);
        gbc_btnCancelar.gridx = 1;
        gbc_btnCancelar.gridy = 9;
        getContentPane().add(btnCancelar, gbc_btnCancelar);
        
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearForm(true, true);
                setVisible(false);
            }
        });
    
	}
    
    //funciones auxiliares
	
	public void populateComboBoxes() {
		clearForm(true, true);
        List<String> eventos = this.controlEvt.listarEventos();

        String[] eventos_str;
        if (eventos != null && eventos.size() != 0) {
            eventos_str = new String[eventos.size() + 1];
            eventos_str[0] = "--- Seleccionar Evento ---";
            System.arraycopy(eventos.toArray(new String[0]), 0, eventos_str, 1, eventos.size());
        } else {
            eventos_str = new String[1];
            eventos_str[0] = "--- Seleccionar Evento ---";
        }

        this.comboBoxEventos.setModel(new DefaultComboBoxModel<>(eventos_str));
    }
	
	/*
     * NOTE: La funcion asume que nombreEvento es el nombre de un Evento existente
     * en la plataforma.
     * Esto es dado que el nombreEvento es seleccionado desde el comboBoxEventos.
     */
	private void populateEdiciones(String nomEvento) {
        try {
            DTEvento evento = this.controlEvt.getEvento(nomEvento);

            List<String> ediciones = evento.getEdiciones();
            String[] ediciones_str;
            if (ediciones == null || ediciones.isEmpty()) {
                ediciones_str = new String[1];
                ediciones_str[0] = "--- Seleccionar Edicion ---";
            } else {
                ediciones_str = new String[ediciones.size() + 1];
                ediciones_str[0] = "--- Seleccionar Edicion ---";
                System.arraycopy(ediciones.toArray(), 0, ediciones_str, 1, ediciones.size());
            }

            this.comboBoxEdiciones.setModel(new DefaultComboBoxModel<>(ediciones_str));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Alta de Edición de Evento",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void displayForm() {
    	lblNombre.setVisible(true);
    	lblValorNombre.setVisible(true);
    	lblDescripcion.setVisible(true);
    	lblValorDescripcion.setVisible(true);
    	lblCosto.setVisible(true);
    	lblValorCosto.setVisible(true);
    	lblCupos.setVisible(true);
    	lblValorCupos.setVisible(true);
    	btnAltaTipoRegistro.setVisible(true);
    }
    
    private void clearForm(boolean clearEvt, boolean clearEdc) {
        if (clearEvt) {
        	if (this.comboBoxEventos.getItemCount() > 0)
        		this.comboBoxEventos.setSelectedIndex(0);
            this.comboBoxEventos.removeAllItems();
        }

        if (clearEdc || clearEvt) {
        	if (this.comboBoxEdiciones.getItemCount() > 0)
        		this.comboBoxEdiciones.setSelectedIndex(0);
            this.comboBoxEdiciones.removeAllItems();
        }

        this.lblValorNombre.setText("");
        this.lblValorDescripcion.setText("");
        this.lblValorCosto.setText("");
        this.lblValorCupos.setText("");
		lblNombre.setVisible(false);
    	lblValorNombre.setVisible(false);
    	lblDescripcion.setVisible(false);
    	lblValorDescripcion.setVisible(false);
    	lblCosto.setVisible(false);
    	lblValorCosto.setVisible(false);
    	lblCupos.setVisible(false);
    	lblValorCupos.setVisible(false);
    	btnAltaTipoRegistro.setVisible(false);

    }

	private void darAltaTipoRegistro(String edicion, String nombre, String descripcion, float costo, int cupos) {
		if (nombre.isBlank()) {
        JOptionPane.showMessageDialog(
                this,
                "El campo 'Nombre' no puede estar vacío.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (descripcion.isBlank()) {
        JOptionPane.showMessageDialog(
                this,
                "El campo 'Descripción' no puede estar vacío.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (costo < 0) {
        JOptionPane.showMessageDialog(
                this,
                "El campo 'Costo' debe ser un número positivo.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (cupos <= 0) {
        JOptionPane.showMessageDialog(
                this,
                "El campo 'Cupos' debe ser un número mayor que cero.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        return;
    }
		DTTipoRegistro tipoReg = new DTTipoRegistro();
		tipoReg.setNombre(nombre);
		tipoReg.setDescripcion(descripcion);
		tipoReg.setCosto(costo);
		tipoReg.setCupo(cupos);
		tipoReg.setEdicion(edicion);

		// Si los datos son válidos, se procede a dar de alta el tipo de registro
		try {
			this.controlEvt.altaTipoRegistro(tipoReg);
			setVisible(false);
			clearForm(true, true);
			JOptionPane.showMessageDialog(
					this,
					"Tipo de registro creado exitosamente.",
					"Éxito",
					JOptionPane.INFORMATION_MESSAGE);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(
					this,
					e.getMessage(),
					"Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}
}
