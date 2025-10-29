package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;

import excepciones.EdicionNoExiste;
import excepciones.PatrocinioNoExiste;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTPatrocinio;
import logica.datatypes.DTEvento;
import logica.enums.NivelPatrocinio;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;

@SuppressWarnings("serial")
public class AltaPatrocinio extends JInternalFrame {

	private IControladorEventos ice;
	private IControladorUsuarios icu;

	private GridBagLayout gridBagLayout;

	private JLabel lblEventos;
	private JComboBox<String> comboBoxEventos;
	private JLabel lblEdiciones;
	private JComboBox<String> comboBoxEdiciones;
	private JLabel lblInstitucion;
	private JComboBox<String> comboBoxInstitucion;
	private JLabel lblTipoRegistro;
	private JComboBox<String> comboBoxTipoRegistros;
	private JTextField txtFieldMonto;
	private JLabel lblMonto;
	private JRadioButton btnBronce;
	private JRadioButton btnPlata;
	private JRadioButton btnOro;
	private JRadioButton btnPlatino;
	private JLabel lblNivPatrocinio;
	private JLabel lblCantReg;
	private JTextField txtFieldCantReg;
	private JLabel lblCodigoPatrocinio;
	private JTextField txtFieldCodigoPatrocinio;
	private JButton btnAceptar;
	private JButton btnCancelar;
	private JLabel lblAlta;
	private SpinnerDateModel modelAlta;
	private JSpinner spinnerAlta;

	public AltaPatrocinio(IControladorEventos ice, IControladorUsuarios icu) {

		this.ice = ice;
		this.icu = icu;

		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setTitle("Alta de Patrocinio");
		setBounds(10, 40, 390, 387);
		setSize(450, 400);

		gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[] { 125, 100, 80, 0, 0, 0 };
		gridBagLayout.rowHeights = new int[] { 30, 30, 33, 32, 30, 30, 30, 0, 30, 30, 0, 0, 0 };
		gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0,
				Double.MIN_VALUE };
		getContentPane().setLayout(gridBagLayout);

		lblEventos = new JLabel("Eventos:");
		GridBagConstraints gbc_lblEventos = new GridBagConstraints();
		gbc_lblEventos.anchor = GridBagConstraints.EAST;
		gbc_lblEventos.insets = new Insets(10, 0, 5, 5);
		gbc_lblEventos.gridx = 0;
		gbc_lblEventos.gridy = 0;
		getContentPane().add(lblEventos, gbc_lblEventos);
		;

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
				limpiarCampos(true, false);
				if (comboBoxEventos.getSelectedIndex() > 0) {
					String nomEvento = (String) comboBoxEventos.getSelectedItem();
					cargarEdiciones(nomEvento);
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
				limpiarCampos(false, true);
				if (comboBoxEdiciones.getSelectedIndex() > 0) {
					cargarInstituciones();
					cargarTipoRegistros(comboBoxEdiciones.getSelectedItem().toString());
				}
			}
		});

		lblInstitucion = new JLabel("Institución:");
		GridBagConstraints gbc_lblInstitucion = new GridBagConstraints();
		gbc_lblInstitucion.anchor = GridBagConstraints.EAST;
		gbc_lblInstitucion.insets = new Insets(0, 0, 5, 5);
		gbc_lblInstitucion.gridx = 0;
		gbc_lblInstitucion.gridy = 2;
		getContentPane().add(lblInstitucion, gbc_lblInstitucion);

		comboBoxInstitucion = new JComboBox<String>();
		GridBagConstraints gbc_comboBoxInstitucion = new GridBagConstraints();
		gbc_comboBoxInstitucion.gridwidth = 3;
		gbc_comboBoxInstitucion.insets = new Insets(0, 0, 5, 10);
		gbc_comboBoxInstitucion.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBoxInstitucion.gridx = 1;
		gbc_comboBoxInstitucion.gridy = 2;
		getContentPane().add(comboBoxInstitucion, gbc_comboBoxInstitucion);

		lblTipoRegistro = new JLabel("Tipo De Registro:");
		GridBagConstraints gbc_lblTipoRegistro = new GridBagConstraints();
		gbc_lblTipoRegistro.anchor = GridBagConstraints.EAST;
		gbc_lblTipoRegistro.insets = new Insets(0, 0, 5, 5);
		gbc_lblTipoRegistro.gridx = 0;
		gbc_lblTipoRegistro.gridy = 3;
		getContentPane().add(lblTipoRegistro, gbc_lblTipoRegistro);

		comboBoxTipoRegistros = new JComboBox<String>();
		GridBagConstraints gbc_comboBoxTipoRegistros = new GridBagConstraints();
		gbc_comboBoxTipoRegistros.gridwidth = 3;
		gbc_comboBoxTipoRegistros.insets = new Insets(0, 0, 5, 10);
		gbc_comboBoxTipoRegistros.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBoxTipoRegistros.gridx = 1;
		gbc_comboBoxTipoRegistros.gridy = 3;
		getContentPane().add(comboBoxTipoRegistros, gbc_comboBoxTipoRegistros);
		comboBoxTipoRegistros.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (comboBoxTipoRegistros.getSelectedIndex() > 0) {
					btnAceptar.setEnabled(true);
				} else {
					btnAceptar.setEnabled(false);
				}
			}
		});

		lblCantReg = new JLabel("Cantidad de Registros:");
		lblCantReg.setHorizontalAlignment(SwingConstants.CENTER);
		GridBagConstraints gbc_lblCantReg = new GridBagConstraints();
		gbc_lblCantReg.anchor = GridBagConstraints.EAST;
		gbc_lblCantReg.insets = new Insets(0, 0, 5, 5);
		gbc_lblCantReg.gridx = 0;
		gbc_lblCantReg.gridy = 4;
		getContentPane().add(lblCantReg, gbc_lblCantReg);

		txtFieldCantReg = new JTextField();
		txtFieldCantReg.setColumns(10);
		GridBagConstraints gbc_txtFieldCantReg = new GridBagConstraints();
		gbc_txtFieldCantReg.insets = new Insets(0, 0, 5, 5);
		gbc_txtFieldCantReg.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtFieldCantReg.gridx = 1;
		gbc_txtFieldCantReg.gridy = 4;
		getContentPane().add(txtFieldCantReg, gbc_txtFieldCantReg);

		lblMonto = new JLabel("Monto:");
		GridBagConstraints gbc_lblMonto = new GridBagConstraints();
		gbc_lblMonto.insets = new Insets(0, 0, 5, 5);
		gbc_lblMonto.anchor = GridBagConstraints.EAST;
		gbc_lblMonto.gridx = 0;
		gbc_lblMonto.gridy = 5;
		getContentPane().add(lblMonto, gbc_lblMonto);

		txtFieldMonto = new JTextField();
		GridBagConstraints gbc_txtFieldMonto = new GridBagConstraints();
		gbc_txtFieldMonto.insets = new Insets(0, 0, 5, 5);
		gbc_txtFieldMonto.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtFieldMonto.gridx = 1;
		gbc_txtFieldMonto.gridy = 5;
		getContentPane().add(txtFieldMonto, gbc_txtFieldMonto);
		txtFieldMonto.setColumns(10);

		lblNivPatrocinio = new JLabel("Nivel de Patrocinio:");
		GridBagConstraints gbc_lblNivPatrocinio = new GridBagConstraints();
		gbc_lblNivPatrocinio.anchor = GridBagConstraints.EAST;
		gbc_lblNivPatrocinio.insets = new Insets(0, 0, 5, 5);
		gbc_lblNivPatrocinio.gridx = 0;
		gbc_lblNivPatrocinio.gridy = 6;
		getContentPane().add(lblNivPatrocinio, gbc_lblNivPatrocinio);

		btnBronce = new JRadioButton("Bronce");
		btnBronce.setHorizontalAlignment(SwingConstants.LEFT);
		GridBagConstraints gbc_btnBronce = new GridBagConstraints();
		gbc_btnBronce.insets = new Insets(0, 0, 5, 5);
		gbc_btnBronce.gridx = 1;
		gbc_btnBronce.gridy = 6;
		getContentPane().add(btnBronce, gbc_btnBronce);
		btnBronce.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnOro.setSelected(false);
				btnPlata.setSelected(false);
				btnPlatino.setSelected(false);
			}
		});

		btnOro = new JRadioButton("Oro    ");
		btnOro.setHorizontalAlignment(SwingConstants.LEFT);
		GridBagConstraints gbc_btnOro = new GridBagConstraints();
		gbc_btnOro.anchor = GridBagConstraints.WEST;
		gbc_btnOro.insets = new Insets(0, 0, 5, 5);
		gbc_btnOro.gridx = 2;
		gbc_btnOro.gridy = 6;
		getContentPane().add(btnOro, gbc_btnOro);
		btnOro.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnBronce.setSelected(false);
				btnPlata.setSelected(false);
				btnPlatino.setSelected(false);
			}
		});

		btnPlata = new JRadioButton("Plata   ");
		GridBagConstraints gbc_btnPlata = new GridBagConstraints();
		gbc_btnPlata.insets = new Insets(0, 0, 5, 5);
		gbc_btnPlata.gridx = 1;
		gbc_btnPlata.gridy = 7;
		getContentPane().add(btnPlata, gbc_btnPlata);
		btnPlata.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnBronce.setSelected(false);
				btnOro.setSelected(false);
				btnPlatino.setSelected(false);
			}
		});

		btnPlatino = new JRadioButton("Platino");
		GridBagConstraints gbc_btnPlatino = new GridBagConstraints();
		gbc_btnPlatino.anchor = GridBagConstraints.WEST;
		gbc_btnPlatino.insets = new Insets(0, 0, 5, 5);
		gbc_btnPlatino.gridx = 2;
		gbc_btnPlatino.gridy = 7;
		getContentPane().add(btnPlatino, gbc_btnPlatino);
		btnPlatino.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnBronce.setSelected(false);
				btnOro.setSelected(false);
				btnPlata.setSelected(false);
			}
		});

		modelAlta = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);

		lblCodigoPatrocinio = new JLabel("Código de Patrocinio:");
		GridBagConstraints gbc_lblCodigoPatrocinio = new GridBagConstraints();
		gbc_lblCodigoPatrocinio.anchor = GridBagConstraints.EAST;
		gbc_lblCodigoPatrocinio.insets = new Insets(0, 0, 5, 5);
		gbc_lblCodigoPatrocinio.gridx = 0;
		gbc_lblCodigoPatrocinio.gridy = 8;
		getContentPane().add(lblCodigoPatrocinio, gbc_lblCodigoPatrocinio);

		txtFieldCodigoPatrocinio = new JTextField();
		txtFieldCodigoPatrocinio.setColumns(10);
		GridBagConstraints gbc_txtFieldCodigoPatrocinio = new GridBagConstraints();
		gbc_txtFieldCodigoPatrocinio.insets = new Insets(0, 0, 5, 5);
		gbc_txtFieldCodigoPatrocinio.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtFieldCodigoPatrocinio.gridx = 1;
		gbc_txtFieldCodigoPatrocinio.gridy = 8;
		getContentPane().add(txtFieldCodigoPatrocinio, gbc_txtFieldCodigoPatrocinio);

		lblAlta = new JLabel("Fecha de Alta:");
		lblAlta.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lblAlta = new GridBagConstraints();
		gbc_lblAlta.anchor = GridBagConstraints.EAST;
		gbc_lblAlta.insets = new Insets(0, 0, 5, 5);
		gbc_lblAlta.gridx = 0;
		gbc_lblAlta.gridy = 9;
		getContentPane().add(lblAlta, gbc_lblAlta);

		spinnerAlta = new JSpinner(modelAlta);
		JSpinner.DateEditor de_spinnerAlta = new JSpinner.DateEditor(spinnerAlta, "dd/MM/yyyy");
		spinnerAlta.setEditor(de_spinnerAlta);

		GridBagConstraints gbc_spinnerAlta = new GridBagConstraints();
		gbc_spinnerAlta.fill = GridBagConstraints.HORIZONTAL;
		gbc_spinnerAlta.anchor = GridBagConstraints.WEST;
		gbc_spinnerAlta.insets = new Insets(0, 0, 5, 5);
		gbc_spinnerAlta.gridx = 1;
		gbc_spinnerAlta.gridy = 9;
		getContentPane().add(spinnerAlta, gbc_spinnerAlta);

		spinnerAlta.setValue(Date.from(LocalDate.of(2000, 1, 1).atStartOfDay(ZoneId.systemDefault()).toInstant()));

		btnAceptar = new JButton("Aceptar");
		GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
		gbc_btnAceptar.insets = new Insets(0, 0, 5, 5);
		gbc_btnAceptar.gridx = 2;
		gbc_btnAceptar.gridy = 10;
		getContentPane().add(btnAceptar, gbc_btnAceptar);
		btnAceptar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				darDeAlta();
			}
		});

		btnCancelar = new JButton("Cancelar");
		GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
		gbc_btnCancelar.insets = new Insets(0, 0, 5, 5);
		gbc_btnCancelar.gridx = 3;
		gbc_btnCancelar.gridy = 10;
		getContentPane().add(btnCancelar, gbc_btnCancelar);
		btnCancelar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cancelar();
			}
		});

		this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
			public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
				cancelar();
			}
		});

	}

	public void cargarEventos() {
		List<String> eventos = this.ice.listarEventos();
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

	private void cargarEdiciones(String nomEvento) {
		try {
			DTEvento evento = this.ice.getEvento(nomEvento);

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
			JOptionPane.showMessageDialog(this, e.getMessage(), "No se encontraron ediciones",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void cargarInstituciones() {
		List<String> instituciones = this.icu.listarInstituciones();
		String[] instituciones_str;

		if (instituciones == null || instituciones.isEmpty()) {
			instituciones_str = new String[1];
			instituciones_str[0] = "--- Seleccionar Institución ---";
		} else {
			instituciones_str = new String[instituciones.size() + 1];
			instituciones_str[0] = "--- Seleccionar Institución ---";
			System.arraycopy(instituciones.toArray(), 0, instituciones_str, 1, instituciones.size());
		}
		this.comboBoxInstitucion.setModel(new DefaultComboBoxModel<>(instituciones_str));
	}

	private void cargarTipoRegistros(String nomEdicion) {
		try {
			DTEdicion dtEdicion = this.ice.getEdicion(nomEdicion);
			List<String> registros = dtEdicion.getTiposRegistro();	
			String[] registros_str;

			if (registros == null || registros.isEmpty()) {
				registros_str = new String[1];
				registros_str[0] = "--- Seleccionar Tipo de Registro ---";
			} else {
				registros_str = new String[registros.size() + 1];
				registros_str[0] = "--- Seleccionar Tipo de Registro ---";
				System.arraycopy(registros.toArray(), 0, registros_str, 1, registros.size());
			}
			this.comboBoxTipoRegistros.setModel(new DefaultComboBoxModel<>(registros_str));
		} catch (EdicionNoExiste e) {
			JOptionPane.showMessageDialog(this, e.getMessage(), "Error al cargar tipos de registro",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public String getSeleccion() {
		if (btnBronce.isSelected())
			return "Bronce";
		if (btnOro.isSelected())
			return "Oro";
		if (btnPlata.isSelected())
			return "Plata";
		if (btnPlatino.isSelected())
			return "Platino";
		return "None";
	}

	private void limpiarCampos(boolean eventos, boolean ediciones) {
		if (eventos) {
			this.comboBoxEdiciones.setSelectedIndex(-1);
			this.comboBoxEdiciones.removeAllItems();
			this.comboBoxInstitucion.setSelectedIndex(-1);
			this.comboBoxInstitucion.removeAllItems();
			this.comboBoxTipoRegistros.setSelectedIndex(-1);
			this.comboBoxTipoRegistros.removeAllItems();
		}
		if (ediciones) {
			this.comboBoxInstitucion.setSelectedIndex(-1);
			this.comboBoxInstitucion.removeAllItems();
			this.comboBoxTipoRegistros.setSelectedIndex(-1);
			this.comboBoxTipoRegistros.removeAllItems();
		}
	}

	private void cancelar() {
		limpiarCampos(true, false);
		comboBoxEventos.setSelectedIndex(-1);
		txtFieldCantReg.setText("");
		txtFieldMonto.setText("");
		btnBronce.setSelected(false);
		btnOro.setSelected(false);
		btnPlata.setSelected(false);
		btnPlatino.setSelected(false);
		txtFieldCodigoPatrocinio.setText("");
		btnAceptar.setEnabled(false);
		setVisible(false);
	}

	private boolean patrocinioRepetido() {
		try{
			DTEdicion dtEdicion = ice.getEdicion((String) comboBoxEdiciones.getSelectedItem());
			for (String nomPatrocinio : dtEdicion.getPatrocinios()) {
				try {
					DTPatrocinio patrocinio = ice.getPatrocinio((String) comboBoxEdiciones.getSelectedItem(), nomPatrocinio);
					if (patrocinio.getTipoRegistro().equals((String) comboBoxTipoRegistros.getSelectedItem()))
						return true;
				} catch (PatrocinioNoExiste e) {
				}
			}
		} catch (EdicionNoExiste e) {
		}
		return false;
	}

	private boolean validarCampos() {
		if (comboBoxEventos.getSelectedIndex() <= 0) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar un evento", "Error en la selección",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (comboBoxEdiciones.getSelectedIndex() <= 0) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar una edición", "Error en la selección",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (comboBoxInstitucion.getSelectedIndex() <= 0) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar una institución", "Error en la selección",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (comboBoxTipoRegistros.getSelectedIndex() <= 0) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar un tipo de registro", "Error en la selección",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}else if (patrocinioRepetido()) {
			JOptionPane.showMessageDialog(this, "Ya existe un patrocinio para el tipo de registro seleccionado", "Error en la selección",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (txtFieldCantReg.getText().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Debe ingresar una cantidad de registros", "Error en el ingreso",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		try {
			int cantReg = Integer.parseInt(txtFieldCantReg.getText());
			if (cantReg <= 0) {
				JOptionPane.showMessageDialog(this, "La cantidad de registros debe ser un número positivo",
						"Error en el ingreso", JOptionPane.ERROR_MESSAGE);
				return false;
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "La cantidad de registros debe ser un número entero", "Error en el ingreso",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (txtFieldMonto.getText().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Debe ingresar un monto", "Error en el ingreso",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		try {
			float monto = Float.parseFloat(txtFieldMonto.getText());
			if (monto <= 0) {
				JOptionPane.showMessageDialog(this, "El monto debe ser un número positivo", "Error en el ingreso",
						JOptionPane.ERROR_MESSAGE);
				return false;
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "El monto debe ser un número válido", "Error en el ingreso",
					JOptionPane.ERROR_MESSAGE);
		}
		if (getSeleccion().equals("None")) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar un nivel de patrocinio", "Error en la selección",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (txtFieldCodigoPatrocinio.getText().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Debe ingresar un código de patrocinio", "Error en el ingreso",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private void darDeAlta(){
		if (validarCampos()) {
			DTPatrocinio dtPatrocinio = new DTPatrocinio();
			dtPatrocinio.setEdicion((String) comboBoxEdiciones.getSelectedItem());
			dtPatrocinio.setInstitucion((String) comboBoxInstitucion.getSelectedItem());
			dtPatrocinio.setTipoRegistro((String) comboBoxTipoRegistros.getSelectedItem());
			dtPatrocinio.setCantidadRegistros(Integer.parseInt(txtFieldCantReg.getText()));
			dtPatrocinio.setMonto(Float.parseFloat(txtFieldMonto.getText()));
			dtPatrocinio.setNivelPatrocinio(NivelPatrocinio.parseNivel(getSeleccion()));
			dtPatrocinio.setCodigo(txtFieldCodigoPatrocinio.getText());
			dtPatrocinio.setFechaAlta(
					((Date) spinnerAlta.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
			try {
				ice.altaPatrocinio(dtPatrocinio);
				cancelar();
				JOptionPane.showMessageDialog(AltaPatrocinio.this, "Patrocinio creado con éxito",
						"Alta de Patrocinio", JOptionPane.INFORMATION_MESSAGE);
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(AltaPatrocinio.this, ex.getMessage(), "Error al crear Patrocinio",
						JOptionPane.ERROR_MESSAGE);
			}
		}
	}
}