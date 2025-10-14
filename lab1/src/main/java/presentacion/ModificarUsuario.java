package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SwingConstants;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.SpinnerDateModel;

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

import excepciones.UsuarioNoExiste;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTUsuario;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTOrganizador;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class ModificarUsuario extends JInternalFrame {

	private IControladorUsuarios icu;

	private JComboBox<String> Usuarios;
	private DTUsuario dtu;
	private JButton btnCancelar;
	private JTextField txtpNombre;
	private JLabel lblUsuarios;
	private JLabel lblNombre;

	// Asistente
	private JLabel lblApellido;
	private JLabel lblFechaNacimiento;
	private JTextField txtpApellido;
	// Organizador
	private JLabel lblDescripcion;
	private JLabel lblLink;
	private JTextField txtpDescripcion;
	private JTextField txtpLink;
	private JSpinner spinnerFecha;
	private SpinnerDateModel modelFecha;
	private JButton btnAceptar;

	public ModificarUsuario(IControladorUsuarios icu) {
		this.icu = icu;

		setTitle("Modificar Usuario");
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setBounds(30, 40, 380, 320);

		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[] { 100, 100, 0, 80, 0 };
		gridBagLayout.rowHeights = new int[] { 30, 30, 33, 32, 30, 30, 30, 0, 30};
		gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0, 0.0, 0.0 };
		gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0 };
		getContentPane().setLayout(gridBagLayout);

		lblUsuarios = new JLabel("Usuarios existentes:");
		lblUsuarios.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lblUsuarios = new GridBagConstraints();
		gbc_lblUsuarios.fill = GridBagConstraints.BOTH;
		gbc_lblUsuarios.insets = new Insets(5, 5, 5, 5);
		gbc_lblUsuarios.gridx = 0;
		gbc_lblUsuarios.gridy = 0;
		getContentPane().add(lblUsuarios, gbc_lblUsuarios);

		Usuarios = new JComboBox<>();
		Usuarios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limpiarCampos();
				if (Usuarios.getSelectedIndex() > 0) {
					String nickname = (String) Usuarios.getSelectedItem();
					try {
						DTUsuario dtu = icu.getUsuario(nickname);
						btnAceptar.setVisible(true);
						lblNombre.setVisible(true);
						txtpNombre.setText(dtu.getNombre());
						txtpNombre.setVisible(true);
						if (dtu instanceof DTAsistente) {
							DTAsistente asistente = (DTAsistente) dtu;
							lblApellido.setVisible(true);
							txtpApellido.setText(asistente.getApellido());
							txtpApellido.setVisible(true);
							lblFechaNacimiento.setVisible(true);
                            spinnerFecha.setVisible(true);
                            Date fecha = Date.from(asistente.getFechaNacimiento().atStartOfDay(ZoneId.systemDefault()).toInstant());
                            spinnerFecha.setValue(fecha);
						} else {
							DTOrganizador organizador = (DTOrganizador) dtu;
							lblDescripcion.setVisible(true);
							txtpDescripcion.setText(organizador.getDescripcion());
							txtpDescripcion.setVisible(true);
							lblLink.setVisible(true);
							txtpLink.setText(organizador.getLink());
							txtpLink.setVisible(true);
						}
					} catch (UsuarioNoExiste error) {
						JOptionPane.showMessageDialog(null, error.getMessage(), "Modificar Usuario",
								JOptionPane.ERROR_MESSAGE);
					} catch (Exception error) {
						JOptionPane.showMessageDialog(null, "Error al consultar el usuario: " + error.getMessage(),
								"Modificar Usuario", JOptionPane.ERROR_MESSAGE);
					}
				} else {
					limpiarCampos();
				}

			}
		});

		GridBagConstraints gbc_Usuarios = new GridBagConstraints();
		gbc_Usuarios.gridwidth = 3;
		gbc_Usuarios.fill = GridBagConstraints.BOTH;
		gbc_Usuarios.insets = new Insets(5, 5, 5, 15);
		gbc_Usuarios.gridx = 1;
		gbc_Usuarios.gridy = 0;
		getContentPane().add(Usuarios, gbc_Usuarios);

		lblNombre = new JLabel("Nombre:");
		lblNombre.setVisible(false);
		lblNombre.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lblNombre = new GridBagConstraints();
		gbc_lblNombre.fill = GridBagConstraints.BOTH;
		gbc_lblNombre.insets = new Insets(5, 5, 5, 5);
		gbc_lblNombre.gridx = 0;
		gbc_lblNombre.gridy = 1;
		getContentPane().add(lblNombre, gbc_lblNombre);

		txtpNombre = new JTextField();
		txtpNombre.setVisible(false);
		txtpNombre.setColumns(10);
		GridBagConstraints gbc_txtpNombre = new GridBagConstraints();
		gbc_txtpNombre.gridwidth = 3;
		gbc_txtpNombre.fill = GridBagConstraints.BOTH;
		gbc_txtpNombre.insets = new Insets(5, 5, 5, 15);
		gbc_txtpNombre.gridx = 1;
		gbc_txtpNombre.gridy = 1;
		getContentPane().add(txtpNombre, gbc_txtpNombre);
		
				// CAMPOS ORGANIZADOR
				// descripción
				lblDescripcion = new JLabel("Descripción:");
				lblDescripcion.setVerticalAlignment(SwingConstants.TOP);
				lblDescripcion.setHorizontalAlignment(SwingConstants.RIGHT);
				lblDescripcion.setVisible(false);
				
						GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
						gbc_lblDescripcion.anchor = GridBagConstraints.EAST;
						gbc_lblDescripcion.fill = GridBagConstraints.BOTH;
						gbc_lblDescripcion.insets = new Insets(5, 5, 5, 5);
						gbc_lblDescripcion.gridx = 0;
						gbc_lblDescripcion.gridy = 2;
						getContentPane().add(lblDescripcion, gbc_lblDescripcion);
		
				// link
				lblLink = new JLabel("Link:");
				lblLink.setHorizontalAlignment(SwingConstants.RIGHT);
				lblLink.setVisible(false);
						
								txtpDescripcion = new JTextField();
								txtpDescripcion.setColumns(10);
								txtpDescripcion.setVisible(false);
								GridBagConstraints gbc_txtpDescripcion = new GridBagConstraints();
								gbc_txtpDescripcion.gridwidth = 3;
								gbc_txtpDescripcion.fill = GridBagConstraints.BOTH;
								gbc_txtpDescripcion.insets = new Insets(5, 5, 5, 15);
								gbc_txtpDescripcion.gridx = 1;
								gbc_txtpDescripcion.gridy = 2;
								getContentPane().add(txtpDescripcion, gbc_txtpDescripcion);
				
						GridBagConstraints gbc_lblLink = new GridBagConstraints();
						gbc_lblLink.fill = GridBagConstraints.BOTH;
						gbc_lblLink.insets = new Insets(5, 5, 5, 5);
						gbc_lblLink.gridx = 0;
						gbc_lblLink.gridy = 3;
						getContentPane().add(lblLink, gbc_lblLink);

		// CAMPOS ASISTENTE
        // fecha nacimiento
		lblFechaNacimiento = new JLabel("Fecha nacimiento:");
		lblFechaNacimiento.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lblfechanacimiento = new GridBagConstraints();
		gbc_lblfechanacimiento.anchor = GridBagConstraints.EAST;
		gbc_lblfechanacimiento.insets = new Insets(5, 5, 5, 5);
		gbc_lblfechanacimiento.gridx = 0;
		gbc_lblfechanacimiento.gridy = 3;
		getContentPane().add(lblFechaNacimiento, gbc_lblfechanacimiento);
        lblFechaNacimiento.setVisible(false);

        modelFecha = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);

		spinnerFecha = new JSpinner(modelFecha);
		JSpinner.DateEditor de_spinnerFecha = new JSpinner.DateEditor(spinnerFecha, "dd/MM/yyyy");
		spinnerFecha.setEditor(de_spinnerFecha);
        spinnerFecha.setVisible(false);

		GridBagConstraints gbc_spinnerFecha = new GridBagConstraints();
		gbc_spinnerFecha.gridwidth = 2;
		gbc_spinnerFecha.fill = GridBagConstraints.HORIZONTAL;
		gbc_spinnerFecha.anchor = GridBagConstraints.WEST;
		gbc_spinnerFecha.insets = new Insets(0, 5, 5, 5);
		gbc_spinnerFecha.gridx = 1;
		gbc_spinnerFecha.gridy = 3;
		getContentPane().add(spinnerFecha, gbc_spinnerFecha);

		spinnerFecha.setValue(Date.from(LocalDate.of(2000, 1, 1).atStartOfDay(ZoneId.systemDefault()).toInstant()));

        //apellido
		lblApellido = new JLabel("Apellido:");
		lblApellido.setHorizontalAlignment(SwingConstants.RIGHT);
		lblApellido.setVisible(false);

		GridBagConstraints gbc_lblApellido = new GridBagConstraints();
		gbc_lblApellido.fill = GridBagConstraints.HORIZONTAL;
		gbc_lblApellido.insets = new Insets(5, 5, 5, 5);
		gbc_lblApellido.gridx = 0;
		gbc_lblApellido.gridy = 2;
		getContentPane().add(lblApellido, gbc_lblApellido);

		txtpApellido = new JTextField();
		txtpApellido.setColumns(10);
		txtpApellido.setVisible(false);
		GridBagConstraints gbc_txtpApellido = new GridBagConstraints();
		gbc_txtpApellido.gridwidth = 3;
		gbc_txtpApellido.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtpApellido.insets = new Insets(5, 5, 5, 15);
		gbc_txtpApellido.gridx = 1;
		gbc_txtpApellido.gridy = 2;
		getContentPane().add(txtpApellido, gbc_txtpApellido);
        
        txtpLink = new JTextField();
        txtpLink.setColumns(10);
        txtpLink.setVisible(false);
        GridBagConstraints gbc_txtpLink = new GridBagConstraints();
        gbc_txtpLink.gridwidth = 3;
        gbc_txtpLink.fill = GridBagConstraints.BOTH;
        gbc_txtpLink.insets = new Insets(5, 5, 5, 15);
        gbc_txtpLink.gridx = 1;
        gbc_txtpLink.gridy = 3;
        getContentPane().add(txtpLink, gbc_txtpLink);
        
        btnAceptar = new JButton("Aceptar");
        GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
        gbc_btnAceptar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnAceptar.insets = new Insets(5, 5, 5, 5);
        gbc_btnAceptar.gridx = 2;
        gbc_btnAceptar.gridy = 7;
        getContentPane().add(btnAceptar, gbc_btnAceptar);
        btnAceptar.setVisible(false);
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modificarUsuario();
            }
        });
        
        btnCancelar = new JButton("Cancelar");
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.BOTH;
        gbc_btnCancelar.insets = new Insets(5, 5, 5, 15);
        gbc_btnCancelar.gridx = 3;
        gbc_btnCancelar.gridy = 7;
        getContentPane().add(btnCancelar, gbc_btnCancelar);
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
                Usuarios.setSelectedIndex(-1);
                ;
                setVisible(false);
            }
        });

		this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
			public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
				limpiarCampos();
				Usuarios.setSelectedIndex(-1);
			}
		});
	}

	private void limpiarCampos() {
		txtpNombre.setText("");
		txtpApellido.setText("");
		txtpDescripcion.setText("");
		txtpLink.setText("");
        spinnerFecha.setValue(Date.from(LocalDate.of(2000, 1, 1).atStartOfDay(ZoneId.systemDefault()).toInstant()));

		lblNombre.setVisible(false);
		txtpNombre.setVisible(false);
		lblApellido.setVisible(false);
		lblFechaNacimiento.setVisible(false);
		lblDescripcion.setVisible(false);
		lblLink.setVisible(false);
		txtpApellido.setVisible(false);
		txtpDescripcion.setVisible(false);
		txtpLink.setVisible(false);
        spinnerFecha.setVisible(false);


		btnAceptar.setVisible(false);
	}

	public void cargarUsuarios() {
		List<String> usuarios = this.icu.listarUsuarios();
		usuarios.add(0, "--- Seleccione un Usuario ---");
		Usuarios.setModel(new DefaultComboBoxModel<String>((usuarios.toArray(new String[0]))));
	}

    private boolean validarCampos() {
        try{dtu = icu.getUsuario((String) Usuarios.getSelectedItem()
        );}catch(Exception e){}
        boolean valido = true;
        if (Usuarios.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un usuario", "Error en la selección",
					JOptionPane.ERROR_MESSAGE);
            valido = false;
        }
        if (txtpNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un nombre", "Error en la entrada",
					JOptionPane.ERROR_MESSAGE);
            valido = false;
        }
        if (dtu instanceof DTAsistente){
            if (txtpApellido.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar un apellido", "Error en la entrada",
						JOptionPane.ERROR_MESSAGE);
                valido = false;
            }
        }else{
            if (dtu instanceof DTOrganizador){
                if (txtpDescripcion.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Debe ingresar una descripción", "Error en la entrada",
                            JOptionPane.ERROR_MESSAGE);
                    valido = false;
                }
            }
        }
        return valido;
    }

    private boolean esIgual() {
        try{
            dtu = icu.getUsuario((String) Usuarios.getSelectedItem());
        }catch(Exception e){
            e.printStackTrace();
        }
        boolean igual = true;
        if (!txtpNombre.getText().trim().equals(dtu.getNombre())) {
            igual = false;
        }
        if (dtu instanceof DTAsistente) {
            DTAsistente asistente = (DTAsistente) dtu;
            if (!txtpApellido.getText().trim().equals(asistente.getApellido())) {
                igual = false;
            }
			LocalDate fechaSpinner = ((Date) spinnerFecha.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            if (!fechaSpinner.equals(asistente.getFechaNacimiento())) {
                igual = false;
            }
        } else {
            DTOrganizador organizador = (DTOrganizador) dtu;
            if (!txtpDescripcion.getText().trim().equals(organizador.getDescripcion())) {
                igual = false;
            }
            if (!(txtpLink.getText().trim().equals(organizador.getLink()) || txtpLink.getText() == "" && organizador.getLink() == null)) {
                igual = false;
            }
        }
        return igual;
    }

    private void modificarUsuario() {
        if (validarCampos()){
            if (!esIgual()){
                try {
                    dtu = icu.getUsuario((String) Usuarios.getSelectedItem());
                    dtu.setNombre(txtpNombre.getText().trim());
                    if (dtu instanceof DTAsistente) {
                        DTAsistente asistente = (DTAsistente) dtu;
                        asistente.setApellido(txtpApellido.getText().trim());
						LocalDate fechaSpinner = ((Date) spinnerFecha.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                        asistente.setFechaNacimiento(fechaSpinner);
                    } else {
                        DTOrganizador organizador = (DTOrganizador) dtu;
                        organizador.setDescripcion(txtpDescripcion.getText().trim());
                        organizador.setLink(txtpLink.getText().trim());
                    }
                    icu.modificarUsuario(dtu);
					JOptionPane.showMessageDialog(this, "Usuario modificado con éxito", "Modificar Usuario",
							JOptionPane.INFORMATION_MESSAGE);
					limpiarCampos();
					Usuarios.setSelectedIndex(-1);
					setVisible(false);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(this, "Error al modificar el usuario: " + ex.getMessage(),
							"Modificar Usuario", JOptionPane.ERROR_MESSAGE);
				}
			}else{
				JOptionPane.showMessageDialog(this, "No se realizaron cambios en el usuario", "Modificar Usuario",
						JOptionPane.INFORMATION_MESSAGE);
			}
		}
        dtu = null;
	}
}