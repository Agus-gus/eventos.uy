package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

import excepciones.UsuarioNicknameRepetido;
import excepciones.UsuarioEmailRepetido;
import logica.controladores.IControladorUsuarios;
import logica.controladores.IControladorEventos;


import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;

import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.awt.event.ActionEvent;
import logica.datatypes.DTUsuario;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTCategoria;
import javax.swing.JTextArea;
import javax.swing.JList;
import javax.swing.JScrollPane;


@SuppressWarnings("serial")
public class AltaDeEvento extends JInternalFrame {
	private JTextField NombreField;
	private JTextField SiglaField;
	private JTextArea DescArea;
	private JSpinner dateSpinner;
	private JList<String> CatsList;
	
	public AltaDeEvento(IControladorEventos ice) {
		setTitle("Alta de Evento");
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setBounds(10, 40, 360, 150);
        setSize(358, 383);
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{0, 58, 112, 15, 112, 9, 0};
		gridBagLayout.rowHeights = new int[]{41, 0, 0, 0, 0, 112, 41, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 1.0, 1.0, 1.0, 0.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		JLabel lblNewLabel = new JLabel("Nombre:");
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.anchor = GridBagConstraints.SOUTHEAST;
		gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel.gridx = 1;
		gbc_lblNewLabel.gridy = 0;
		getContentPane().add(lblNewLabel, gbc_lblNewLabel);
		
		NombreField = new JTextField();
		GridBagConstraints gbc_nombreField = new GridBagConstraints();
		gbc_nombreField.anchor = GridBagConstraints.SOUTH;
		gbc_nombreField.gridwidth = 3;
		gbc_nombreField.insets = new Insets(0, 0, 5, 5);
		gbc_nombreField.fill = GridBagConstraints.HORIZONTAL;
		gbc_nombreField.gridx = 2;
		gbc_nombreField.gridy = 0;
		getContentPane().add(NombreField, gbc_nombreField);
		NombreField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Descripción:");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
		gbc_lblNewLabel_1.gridheight = 2;
		gbc_lblNewLabel_1.anchor = GridBagConstraints.EAST;
		gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_1.gridx = 1;
		gbc_lblNewLabel_1.gridy = 1;
		getContentPane().add(lblNewLabel_1, gbc_lblNewLabel_1);
		
		JTextArea DescArea = new JTextArea();
		this.DescArea = DescArea;
		DescArea.setTabSize(2);
		DescArea.setRows(2);
		DescArea.setColumns(20);
		DescArea.setLineWrap(true);
		DescArea.setWrapStyleWord(true);
		
		GridBagConstraints gbc_DescArea = new GridBagConstraints();
		gbc_DescArea.gridwidth = 3;
		gbc_DescArea.gridheight = 2;
		gbc_DescArea.insets = new Insets(0, 0, 5, 5);
		gbc_DescArea.fill = GridBagConstraints.BOTH;
		gbc_DescArea.gridx = 2;
		gbc_DescArea.gridy = 1;
		getContentPane().add(DescArea, gbc_DescArea);
		
		JLabel lblNewLabel_2 = new JLabel("Fecha De Alta:");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lblNewLabel_2 = new GridBagConstraints();
		gbc_lblNewLabel_2.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_2.gridx = 1;
		gbc_lblNewLabel_2.gridy = 3;
		getContentPane().add(lblNewLabel_2, gbc_lblNewLabel_2);
		
		SpinnerDateModel model = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);
        dateSpinner = new JSpinner(model);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy");
        dateSpinner.setEditor(editor);

        GridBagConstraints gbc_dateSpinner = new GridBagConstraints();
        gbc_dateSpinner.gridwidth = 2;
        gbc_dateSpinner.fill = GridBagConstraints.BOTH;
        gbc_dateSpinner.insets = new Insets(5, 5, 5, 15);
        gbc_dateSpinner.gridx = 2;
        gbc_dateSpinner.gridy = 3;
        getContentPane().add(dateSpinner, gbc_dateSpinner);

		
		JLabel lblNewLabel_3 = new JLabel("Sigla:");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lblNewLabel_3 = new GridBagConstraints();
		gbc_lblNewLabel_3.anchor = GridBagConstraints.EAST;
		gbc_lblNewLabel_3.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_3.gridx = 1;
		gbc_lblNewLabel_3.gridy = 4;
		getContentPane().add(lblNewLabel_3, gbc_lblNewLabel_3);
		
		SiglaField = new JTextField();
		GridBagConstraints gbc_siglaField = new GridBagConstraints();
		gbc_siglaField.gridwidth = 3;
		gbc_siglaField.insets = new Insets(0, 0, 5, 5);
		gbc_siglaField.fill = GridBagConstraints.HORIZONTAL;
		gbc_siglaField.gridx = 2;
		gbc_siglaField.gridy = 4;
		getContentPane().add(SiglaField, gbc_siglaField);
		SiglaField.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("Categorías:");
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lblNewLabel_4 = new GridBagConstraints();
		gbc_lblNewLabel_4.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_4.gridx = 1;
		gbc_lblNewLabel_4.gridy = 5;
		getContentPane().add(lblNewLabel_4, gbc_lblNewLabel_4);
		
		JList<String> CatsList = new JList<String>();
		this.CatsList = CatsList;
		JScrollPane scrollPane = new JScrollPane(CatsList);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		GridBagConstraints gbc_CatsList = new GridBagConstraints();
		gbc_CatsList.gridwidth = 3;
		gbc_CatsList.insets = new Insets(0, 0, 5, 5);
		gbc_CatsList.fill = GridBagConstraints.BOTH;
		gbc_CatsList.gridx = 2;
		gbc_CatsList.gridy = 5;
		getContentPane().add(scrollPane, gbc_CatsList);
		
		JButton btnAceptar = new JButton("Aceptar");
		btnAceptar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				aceptarActionPerformed(ice);
			}
		});
		GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
		gbc_btnAceptar.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnAceptar.insets = new Insets(0, 0, 0, 5);
		gbc_btnAceptar.gridx = 2;
		gbc_btnAceptar.gridy = 6;
		getContentPane().add(btnAceptar, gbc_btnAceptar);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelarActionPerformed();
			}
		});
		GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
		gbc_btnCancelar.insets = new Insets(0, 0, 0, 5);
		gbc_btnCancelar.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnCancelar.gridx = 4;
		gbc_btnCancelar.gridy = 6;
		getContentPane().add(btnCancelar, gbc_btnCancelar);
		
		// Agregar listener para limpiar campos al cerrar la ventana
		this.addInternalFrameListener(new InternalFrameAdapter() {
			@Override
			public void internalFrameClosing(InternalFrameEvent e) {
				limpiarFormulario();
			}
			
			@Override
			public void internalFrameClosed(InternalFrameEvent e) {
				limpiarFormulario();
			}
		});
	}
	
	private void cancelarActionPerformed() {
		limpiarFormulario();
		this.setVisible(false);
	}
	
	private void limpiarFormulario() {
		NombreField.setText("");
		SiglaField.setText("");
		// Reset spinner to current date
		dateSpinner.setValue(new Date());
		// Clear description area
		DescArea.setText("");
		// Clear categories list selection
		CatsList.clearSelection();
	}
	
	private void aceptarActionPerformed(IControladorEventos ice) {
		String mensaje = validarCampos();
		if (!mensaje.isEmpty()) {
			JOptionPane.showMessageDialog(this, mensaje, "Campo faltante", JOptionPane.WARNING_MESSAGE);
			return;
		}
		String nombre = NombreField.getText().trim();
		String sigla = SiglaField.getText().trim();
		String descripcion = DescArea.getText().trim();
		List<String> categoriasSeleccionadas = CatsList.getSelectedValuesList();
        Date alta = (Date) this.dateSpinner.getValue();
        LocalDate fechaAlta = alta.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

		// Gracias comapnero Copiloto por sus comentarios
		// Convertir los nombres de categorías seleccionadas a objetos DTCategoria
		List<String> categorias = new java.util.ArrayList<>();
		for (String nombreCat : categoriasSeleccionadas) {
			DTCategoria nCat = new DTCategoria();
			categorias.add(nombreCat);
		}
        
		DTEvento nuevoEvento = new DTEvento();
		nuevoEvento.setNombre(nombre);
		nuevoEvento.setSigla(sigla);
		nuevoEvento.setDescripcion(descripcion);
		nuevoEvento.setCategorias((java.util.ArrayList<String>) categorias);
		nuevoEvento.setFechaAlta(fechaAlta);

		try {
			ice.altaEvento(nuevoEvento);
			JOptionPane.showMessageDialog(this, "Evento creado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
			limpiarFormulario();
			this.setVisible(false);
		} catch (excepciones.EventoYaExiste ex) {
			JOptionPane.showMessageDialog(this, "Ya existe un evento con ese nombre.", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private String validarCampos() {
		if (NombreField.getText().trim().isEmpty()) {
			return "Debe ingresar un nombre para el evento";
		}
		
		if (DescArea.getText().trim().isEmpty()) {
			return "Debe ingresar una descripción para el evento";
		}
		
		if (SiglaField.getText().trim().isEmpty()) {
			return "Debe ingresar una sigla para el evento";
		}
		
		if (CatsList.getSelectedIndex() == -1) {
			return "Debe seleccionar al menos una categoría";
		}
		
		return "";
	}

	void cargarCategorias(IControladorEventos ice) {
		List<String> categorias = ice.listarCategorias();
		if (categorias != null && !categorias.isEmpty()) {
			// Convertir DTCategoria a String[] usando los nombres
			String[] nombresCategorias = new String[categorias.size()];
			for (int i = 0; i < categorias.size(); i++) {
				nombresCategorias[i] = categorias.get(i);
			}
			CatsList.setListData(nombresCategorias);
		} else {
			CatsList.setListData(new String[] {"No hay categorías disponibles"});
		}
	}

}