package presentacion;

import java.awt.GridBagLayout;

import javax.swing.JFrame;
import javax.swing.JInternalFrame;

import logica.controladores.IControladorEventos;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTPatrocinio;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;

@SuppressWarnings("serial")
public class ConsultaDePatrocinio extends JInternalFrame {

    private IControladorEventos controlEvt;

    private GridBagLayout gridBagLayout;
    
    private JComboBox<String> comboBoxEventos;
    private JComboBox<String> comboBoxEdicion;
    private JComboBox<String> comboBoxPatrocinio;

    private JLabel lblEdicion;
    private JLabel lblEvento;
    private JLabel lblPatrocinio;
    private JLabel lblMonto;
    private JLabel lblCantidadRegistros;
    private JLabel lblCodigo;
    private JLabel lblFechaAlta;
    private JLabel lblNivel;

    private JLabel lblValorCantidadRegistros;
    private JLabel lblValorMonto;
    private JLabel lblValorCodigo;
    private JLabel lblValorFechaAlta;
    private DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private JLabel lblValorNivel;

    private JButton btnCancelar;

	public ConsultaDePatrocinio(IControladorEventos ice) {
		controlEvt = ice;

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Consulta de Patrocinio");
        setBounds(10, 40, 390, 360);

        gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 120, 120, 120 };
        gridBagLayout.rowHeights = new int[] { 30, 30, 30, 30, 30, 30, 30, 30, 30 };
        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0 };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0 };
        getContentPane().setLayout(gridBagLayout);
        
        lblEvento = new JLabel("Evento:");
        GridBagConstraints gbc_lblEvento = new GridBagConstraints();
        gbc_lblEvento.anchor = GridBagConstraints.EAST;
        gbc_lblEvento.insets = new Insets(10, 0, 5, 5);
        gbc_lblEvento.gridx = 0;
        gbc_lblEvento.gridy = 0;
        getContentPane().add(lblEvento, gbc_lblEvento);
        
        comboBoxEventos = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxEventos = new GridBagConstraints();
        gbc_comboBoxEventos.gridwidth = 2;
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
        			cleanForm(false, true, true);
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
        
        comboBoxEdicion = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxEdicion = new GridBagConstraints();
        gbc_comboBoxEdicion.gridwidth = 2;
        gbc_comboBoxEdicion.insets = new Insets(0, 0, 5, 10);
        gbc_comboBoxEdicion.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxEdicion.gridx = 1;
        gbc_comboBoxEdicion.gridy = 1;
        getContentPane().add(comboBoxEdicion, gbc_comboBoxEdicion);
        
        comboBoxEdicion.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent e) {
        		if (comboBoxEdicion.getSelectedIndex() > 0) {
					String nomEdicion = (String) comboBoxEdicion.getSelectedItem();
					populatePatrocinios(nomEdicion);
        		} else {
        			cleanForm(false, false, true);
        		}
        	}
        });

        lblPatrocinio = new JLabel("Patrocinio:");
        GridBagConstraints gbc_lblPatrocinio = new GridBagConstraints();
        gbc_lblPatrocinio.anchor = GridBagConstraints.EAST;
        gbc_lblPatrocinio.insets = new Insets(0, 0, 5, 5);
        gbc_lblPatrocinio.gridx = 0;
        gbc_lblPatrocinio.gridy = 2;
        getContentPane().add(lblPatrocinio, gbc_lblPatrocinio);
        
        comboBoxPatrocinio = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxPatrocinio = new GridBagConstraints();
        gbc_comboBoxPatrocinio.gridwidth = 2;
        gbc_comboBoxPatrocinio.insets = new Insets(0, 0, 5, 10);
        gbc_comboBoxPatrocinio.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxPatrocinio.gridx = 1;
        gbc_comboBoxPatrocinio.gridy = 2;
        getContentPane().add(comboBoxPatrocinio, gbc_comboBoxPatrocinio);
        
        comboBoxPatrocinio.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent e) {
        		if (comboBoxPatrocinio.getSelectedIndex() > 0) {
					String nomEdicion = (String) comboBoxEdicion.getSelectedItem();
        			String nomPatrocinio = (String) comboBoxPatrocinio.getSelectedItem();
        			if (nomEdicion != null)
						populateForm(nomEdicion, nomPatrocinio);
        		} else {
        			cleanForm(false, false, false);
        		}
        	}
        });
        
        lblMonto = new JLabel("Monto:");
        GridBagConstraints gbc_lblMonto = new GridBagConstraints();
        gbc_lblMonto.anchor = GridBagConstraints.EAST;
        gbc_lblMonto.insets = new Insets(0, 0, 5, 5);
        gbc_lblMonto.gridx = 0;
        gbc_lblMonto.gridy = 3;
        getContentPane().add(lblMonto, gbc_lblMonto);
        
        lblValorMonto = new JLabel("");
        GridBagConstraints gbc_lblValorMonto = new GridBagConstraints();
        gbc_lblValorMonto.anchor = GridBagConstraints.WEST;
        gbc_lblValorMonto.gridwidth = 2;
        gbc_lblValorMonto.insets = new Insets(0, 0, 5, 0);
        gbc_lblValorMonto.gridx = 1;
        gbc_lblValorMonto.gridy = 3;
        getContentPane().add(lblValorMonto, gbc_lblValorMonto);
        
        lblCantidadRegistros = new JLabel("Cantidad:");
        GridBagConstraints gbc_lblCantidadRegistros = new GridBagConstraints();
        gbc_lblCantidadRegistros.anchor = GridBagConstraints.EAST;
        gbc_lblCantidadRegistros.insets = new Insets(0, 0, 5, 5);
        gbc_lblCantidadRegistros.gridx = 0;
        gbc_lblCantidadRegistros.gridy = 4;
        getContentPane().add(lblCantidadRegistros, gbc_lblCantidadRegistros);
        
        lblValorCantidadRegistros = new JLabel("");
        GridBagConstraints gbc_lblValorCantidadRegistros = new GridBagConstraints();
        gbc_lblValorCantidadRegistros.anchor = GridBagConstraints.WEST;
        gbc_lblValorCantidadRegistros.gridwidth = 2;
        gbc_lblValorCantidadRegistros.insets = new Insets(0, 0, 5, 0);
        gbc_lblValorCantidadRegistros.gridx = 1;
        gbc_lblValorCantidadRegistros.gridy = 4;
        getContentPane().add(lblValorCantidadRegistros, gbc_lblValorCantidadRegistros);
        
        lblCodigo = new JLabel("Codigo:");
        GridBagConstraints gbc_lblCodigo = new GridBagConstraints();
        gbc_lblCodigo.anchor = GridBagConstraints.EAST;
        gbc_lblCodigo.insets = new Insets(0, 0, 5, 5);
        gbc_lblCodigo.gridx = 0;
        gbc_lblCodigo.gridy = 5;
        getContentPane().add(lblCodigo, gbc_lblCodigo);
        
        lblValorCodigo = new JLabel("");
        GridBagConstraints gbc_lblValorCodigo = new GridBagConstraints();
        gbc_lblValorCodigo.anchor = GridBagConstraints.WEST;
        gbc_lblValorCodigo.gridwidth = 2;
        gbc_lblValorCodigo.insets = new Insets(0, 0, 5, 0);
        gbc_lblValorCodigo.gridx = 1;
        gbc_lblValorCodigo.gridy = 5;
        getContentPane().add(lblValorCodigo, gbc_lblValorCodigo);
        
        lblFechaAlta = new JLabel("Fecha Alta:");
        GridBagConstraints gbc_lblFechaAlta = new GridBagConstraints();
        gbc_lblFechaAlta.anchor = GridBagConstraints.EAST;
        gbc_lblFechaAlta.insets = new Insets(0, 0, 5, 5);
        gbc_lblFechaAlta.gridx = 0;
        gbc_lblFechaAlta.gridy = 6;
        getContentPane().add(lblFechaAlta, gbc_lblFechaAlta);
        
        lblValorFechaAlta = new JLabel("");
        GridBagConstraints gbc_lblValorFechaAlta = new GridBagConstraints();
        gbc_lblValorFechaAlta.anchor = GridBagConstraints.WEST;
        gbc_lblValorFechaAlta.gridwidth = 2;
        gbc_lblValorFechaAlta.insets = new Insets(0, 0, 5, 0);
        gbc_lblValorFechaAlta.gridx = 1;
        gbc_lblValorFechaAlta.gridy = 6;
        getContentPane().add(lblValorFechaAlta, gbc_lblValorFechaAlta);
        
        lblNivel = new JLabel("Nivel:");
        GridBagConstraints gbc_lblNivel = new GridBagConstraints();
        gbc_lblNivel.anchor = GridBagConstraints.EAST;
        gbc_lblNivel.insets = new Insets(0, 0, 5, 5);
        gbc_lblNivel.gridx = 0;
        gbc_lblNivel.gridy = 7;
        getContentPane().add(lblNivel, gbc_lblNivel);
        
        lblValorNivel = new JLabel("");
        GridBagConstraints gbc_lblValorNivel = new GridBagConstraints();
        gbc_lblValorNivel.anchor = GridBagConstraints.WEST;
        gbc_lblValorNivel.gridwidth = 2;
        gbc_lblValorNivel.insets = new Insets(0, 0, 5, 0);
        gbc_lblValorNivel.gridx = 1;
        gbc_lblValorNivel.gridy = 7;
        getContentPane().add(lblValorNivel, gbc_lblValorNivel);
        
        btnCancelar = new JButton("Cancelar");
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnCancelar.insets = new Insets(0, 0, 0, 10);
        gbc_btnCancelar.gridx = 2;
        gbc_btnCancelar.gridy = 9;
        getContentPane().add(btnCancelar, gbc_btnCancelar);

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cleanForm(true, true, true);
                setVisible(false);
            }
        });

        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
                cleanForm(true, true, true);
            }
        });
	}
	
	private void populateForm(String nomEdicion, String nomPatrocinio) {
		try {
			DTPatrocinio patrocinio = this.controlEvt.getPatrocinio(nomEdicion, nomPatrocinio);
			
			String cantidadReg = String.valueOf(patrocinio.getCantidadRegistros());
			this.lblValorCantidadRegistros.setText(cantidadReg);
            
			this.lblValorCodigo.setText(patrocinio.getCodigo());
			
            String fechaAltaStr = patrocinio.getFechaAlta().format(format);
            this.lblValorFechaAlta.setText(fechaAltaStr);
			
			String monto = String.valueOf(patrocinio.getMonto());
			this.lblValorMonto.setText(monto);
			
			this.lblValorNivel.setText(patrocinio.getNivelPatrocinio().toString());
		} catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Consulta de Patrocinio",
                    JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private void populatePatrocinios(String nomEdicion) {
		try {
			DTEdicion edicion = this.controlEvt.getEdicion(nomEdicion);
			
			List<String> patrocinios = edicion.getPatrocinios();
			String[] patrocinios_str;
			if (patrocinios == null || patrocinios.isEmpty()) {
				patrocinios_str = new String[1];
				patrocinios_str[0] = "--- Seleccionar Patrocinio ---";
			} else {
				patrocinios_str = new String[patrocinios.size() + 1];
				patrocinios_str[0] = "--- Seleccionar Patrocinio ---";
				System.arraycopy(patrocinios.toArray(), 0, patrocinios_str, 1, patrocinios.size());
			}
			
			comboBoxPatrocinio.removeAllItems();
			comboBoxPatrocinio.setModel(new DefaultComboBoxModel<>(patrocinios_str));
		} catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Consulta de Patrocinio",
                    JOptionPane.ERROR_MESSAGE);
		}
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

            this.comboBoxEdicion.removeAllItems();
            this.comboBoxEdicion.setModel(new DefaultComboBoxModel<>(ediciones_str));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Consulta de Patrocinio",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void populateComboBoxes() {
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

        this.comboBoxEventos.removeAllItems();
        this.comboBoxEventos.setModel(new DefaultComboBoxModel<>(eventos_str));
    }
	
	private void cleanForm(boolean eventos, boolean ediciones, boolean patrocinios) {
		if (eventos) {
            if (this.comboBoxEventos.getItemCount() > 0)
                this.comboBoxEventos.setSelectedIndex(0);
             this.comboBoxEventos.removeAllItems();
		}
		
		if (eventos || ediciones) {
            if (this.comboBoxEdicion.getItemCount() > 0)
                this.comboBoxEdicion.setSelectedIndex(0);
             this.comboBoxEdicion.removeAllItems();
		}
		
		if (eventos || ediciones || patrocinios) {
            if (this.comboBoxPatrocinio.getItemCount() > 0)
                this.comboBoxPatrocinio.setSelectedIndex(0);
             this.comboBoxPatrocinio.removeAllItems();
		}
		
		this.lblValorMonto.setText("");
		this.lblValorCodigo.setText("");
		this.lblValorFechaAlta.setText("");
		this.lblValorCantidadRegistros.setText("");
		this.lblValorNivel.setText("");
	}

	public void realizarConsulta(String nomEvento, String nomEdicion, String nomPatrocinio) {
		
		populateComboBoxes();
		comboBoxEventos.setSelectedItem(nomEvento);
		comboBoxEdicion.setSelectedItem(nomEdicion);
		comboBoxPatrocinio.setSelectedItem(nomPatrocinio);
	}
}
