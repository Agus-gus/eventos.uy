package presentacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import excepciones.EdicionNoExiste;
import excepciones.EstadoNoExiste;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.enums.EstadoEdicion;

@SuppressWarnings("serial")
public class ModificarEstado extends JInternalFrame {

    private IControladorEventos controlEvt;

    private GridBagLayout gridBagLayout;
    
    private JLabel lblEvento;
    private JLabel lblEdicion;
    private JLabel lblEstado;

    private JComboBox<String> comboBoxEventos;
    private JComboBox<String> comboBoxEdiciones;
    private JComboBox<String> comboBoxEstado;

    private JButton btnAceptar;
    private JButton btnCancelar;

    public ModificarEstado(IControladorEventos ICE) {
        this.controlEvt = ICE;
        
        setTitle("Aceptar/Rechazar Edición de Evento");
        setClosable(true);
        setIconifiable(true);
        setResizable(true);
        setBounds(100, 100, 400, 188);

        gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 100, 150, 150, 0 };
        gridBagLayout.rowHeights = new int[] { 32, 30, 30, 30, 30, 0 };
        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 1.0, Double.MIN_VALUE };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0,
                Double.MIN_VALUE };
        getContentPane().setLayout(gridBagLayout);
        
        lblEvento = new JLabel("Evento:");
        GridBagConstraints gbc_lblEvento = new GridBagConstraints();
        gbc_lblEvento.anchor = GridBagConstraints.EAST;
        gbc_lblEvento.insets = new Insets(5, 0, 5, 5);
        gbc_lblEvento.gridx = 0;
        gbc_lblEvento.gridy = 0;
        getContentPane().add(lblEvento, gbc_lblEvento);
        
        comboBoxEventos = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxEventos = new GridBagConstraints();
        gbc_comboBoxEventos.gridwidth = 2;
        gbc_comboBoxEventos.insets = new Insets(5, 0, 5, 5);
        gbc_comboBoxEventos.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxEventos.gridx = 1;
        gbc_comboBoxEventos.gridy = 0;
        getContentPane().add(comboBoxEventos, gbc_comboBoxEventos);
        comboBoxEventos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboBoxEventos.getSelectedIndex() > 0) {
                    clearForm(false, true);
                    String nomEvento = (String) comboBoxEventos.getSelectedItem();
                    populateEdiciones(nomEvento);
                } else {
                    clearForm(false, true);
                }
            }
        });
        
        lblEdicion = new JLabel("Edicion:");
        GridBagConstraints gbc_lblEdicion = new GridBagConstraints();
        gbc_lblEdicion.anchor = GridBagConstraints.EAST;
        gbc_lblEdicion.insets = new Insets(0, 0, 5, 5);
        gbc_lblEdicion.gridx = 0;
        gbc_lblEdicion.gridy = 1;
        getContentPane().add(lblEdicion, gbc_lblEdicion);
        
        comboBoxEdiciones = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxEdiciones = new GridBagConstraints();
        gbc_comboBoxEdiciones.gridwidth = 2;
        gbc_comboBoxEdiciones.insets = new Insets(0, 0, 5, 5);
        gbc_comboBoxEdiciones.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxEdiciones.gridx = 1;
        gbc_comboBoxEdiciones.gridy = 1;
        getContentPane().add(comboBoxEdiciones, gbc_comboBoxEdiciones);
        comboBoxEdiciones.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboBoxEdiciones.getSelectedIndex() > 0) {
                    clearForm(false, false);
                    String nomEdicion = (String) comboBoxEdiciones.getSelectedItem();
                    populateEstados(nomEdicion);
                } else {
                    clearForm(false, false);
                }
            }
        });
        
        lblEstado = new JLabel("Estado:");
        GridBagConstraints gbc_lblEstado = new GridBagConstraints();
        gbc_lblEstado.anchor = GridBagConstraints.EAST;
        gbc_lblEstado.insets = new Insets(0, 0, 5, 5);
        gbc_lblEstado.gridx = 0;
        gbc_lblEstado.gridy = 2;
        getContentPane().add(lblEstado, gbc_lblEstado);
        
        comboBoxEstado = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxEstado = new GridBagConstraints();
        gbc_comboBoxEstado.gridwidth = 2;
        gbc_comboBoxEstado.insets = new Insets(0, 0, 5, 5);
        gbc_comboBoxEstado.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxEstado.gridx = 1;
        gbc_comboBoxEstado.gridy = 2;
        getContentPane().add(comboBoxEstado, gbc_comboBoxEstado);
        
        btnAceptar = new JButton("Aceptar");
        GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
        gbc_btnAceptar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnAceptar.insets = new Insets(0, 0, 0, 5);
        gbc_btnAceptar.gridx = 1;
        gbc_btnAceptar.gridy = 4;
        getContentPane().add(btnAceptar, gbc_btnAceptar);
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	cmdModificarEstadoActionPerformed(e);
                clearForm(true, true);
                setVisible(false);
            }
        });
        
        btnCancelar = new JButton("Cancelar");
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.insets = new Insets(0, 0, 0, 5);
        gbc_btnCancelar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnCancelar.gridx = 2;
        gbc_btnCancelar.gridy = 4;
        getContentPane().add(btnCancelar, gbc_btnCancelar);
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearForm(true, true);
                setVisible(false);
            }
        });

        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
                clearForm(true, true);
            }
        });
    }
    
    private void cmdModificarEstadoActionPerformed(ActionEvent arg0) {
    	if (comboBoxEdiciones.getSelectedIndex() == 0 || comboBoxEstado.getSelectedIndex() == 0 || comboBoxEventos.getSelectedIndex() == 0) {
    		return;
    	}
    	
    	String nombre_edicion = (String) comboBoxEdiciones.getSelectedItem();
    	String estado = (String) comboBoxEstado.getSelectedItem();
    	
    	try {
			controlEvt.setEstado(nombre_edicion, estado);

			JOptionPane.showMessageDialog(
					this,
					"El estado de la edicion " + nombre_edicion + " fue cambiado con éxito.",
					"Modificar Estado",
					JOptionPane.INFORMATION_MESSAGE);
		} catch (EdicionNoExiste | EstadoNoExiste e) {
			JOptionPane.showMessageDialog(
					this,
					e.getMessage(),
					"Alta de Edición de Evento",
					JOptionPane.ERROR_MESSAGE);
		}
    }
    
    private void clearForm(boolean eventos, boolean ediciones) {
    	if (eventos) {
			if (this.comboBoxEventos.getItemCount() > 0)
				this.comboBoxEventos.setSelectedIndex(0);
			this.comboBoxEventos.removeAllItems();
    	}

    	if (ediciones) {
			if (this.comboBoxEdiciones.getItemCount() > 0)
				this.comboBoxEdiciones.setSelectedIndex(0);
			this.comboBoxEdiciones.removeAllItems();
    	}

        if (this.comboBoxEstado.getItemCount() > 0)
        	this.comboBoxEstado.setSelectedIndex(0);
        this.comboBoxEstado.removeAllItems();
    }

    public void populateComboBoxes() {
        List<String> eventos = controlEvt.listarEventos();

        String[] str_evts;
        if (eventos != null) {
            str_evts = new String[eventos.size() + 1];
            str_evts[0] = "--- Seleccione un Evento ---";
            System.arraycopy(eventos.toArray(new String[0]), 0, str_evts, 1, eventos.size());
        } else {
            str_evts = new String[1];
            str_evts[0] = "--- Seleccione un Evento ---";
        }

        comboBoxEventos.setModel(new DefaultComboBoxModel<>(str_evts));
    }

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

    private void populateEstados(String nomEdicion) {
        try {
            DTEdicion edicion = this.controlEvt.getEdicion(nomEdicion);
            
            String[] estados_str = new String[4];
            estados_str[0] = "--- Seleccione un Estado ---";
            estados_str[1] = EstadoEdicion.ACEPTADA.toString();
            estados_str[2] = EstadoEdicion.INGRESADA.toString();
            estados_str[3] = EstadoEdicion.RECHAZADA.toString();
            
            this.comboBoxEstado.setModel(new DefaultComboBoxModel<>(estados_str));
            
            String estadoActual = edicion.getEstado();
            if (estadoActual != null && !estadoActual.isEmpty()) {
                this.comboBoxEstado.setSelectedItem(estadoActual);
            }
            
        } catch (EdicionNoExiste e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Modificar Estado de Edición",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}