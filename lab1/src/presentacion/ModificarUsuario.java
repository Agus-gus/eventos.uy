package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SwingConstants;
import javax.swing.JTextPane;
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
    private JButton btnAceptar;
    private JButton btnCancelar;
    private JTextPane txtpNombre;
    private JLabel lblUsuarios;
    private JLabel lblEmail;
    private JLabel lblNombre;

    // Asistente    
    private JLabel lblApellido;
    private JLabel lblFechaNacimiento;
    private JTextPane txtpApellido;
    private JTextPane txtpFechaNacimiento;
    // Organizador
    private JLabel lblDescripcion;
    private JLabel lblLink;
    private JTextPane txtpDescripcion;
    private JTextPane txtpLink;
    private JLabel lblNickname;
    private JLabel lblNicknameUsuario;
    private JLabel lblEmailUsuario;
    private JSpinner spinnerFecha;
    private SpinnerDateModel modelFecha;

    public 	ModificarUsuario(IControladorUsuarios icu) {
        this.icu = icu;

        setTitle("Consulta de Usuario");
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setBounds(30, 40, 380, 450);

        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 100, 120, 120, 0 };
        gridBagLayout.rowHeights = new int[] { 30, 30, 30, 0, 0, 0, 0, 0, 0 };
        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0, Double.MIN_VALUE };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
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
            			lblEmail.setVisible(true);
            			txtpEmail.setText(dtu.getEmail());
            			txtpEmail.setVisible(true);
            			if (dtu instanceof DTAsistente) {
            				DTAsistente asistente = (DTAsistente) dtu;
							lblApellido.setVisible(true);
							txtpApellido.setText(asistente.getApellido());
							txtpApellido.setVisible(true);
							lblFechaNacimiento.setVisible(true);
							txtpFechaNacimiento.setText(asistente.getFechaNacimiento().toString());
							txtpFechaNacimiento.setVisible(true);
							lblInstitucion.setVisible(true);
							txtpInstitucion.setText(asistente.getInstitucion());
							txtpInstitucion.setVisible(true);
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
						JOptionPane.showMessageDialog(null, error.getMessage(), "Consulta de Usuario", JOptionPane.ERROR_MESSAGE);
					} catch (Exception error) {
						JOptionPane.showMessageDialog(null, "Error al consultar el usuario: " + error.getMessage(),
								"Consulta de Usuario", JOptionPane.ERROR_MESSAGE);
					}
            	}
            	
            }
        });
        
        GridBagConstraints gbc_Usuarios = new GridBagConstraints();
        gbc_Usuarios.gridwidth = 2;
        gbc_Usuarios.fill = GridBagConstraints.BOTH;
        gbc_Usuarios.insets = new Insets(5, 5, 5, 15);
        gbc_Usuarios.gridx = 1;
        gbc_Usuarios.gridy = 0;
        getContentPane().add(Usuarios, gbc_Usuarios);

        lblNickname = new JLabel("Nickname:");
        GridBagConstraints gbc_lblNickname = new GridBagConstraints();
        gbc_lblNickname.anchor = GridBagConstraints.EAST;
        gbc_lblNickname.insets = new Insets(0, 0, 5, 5);
        gbc_lblNickname.gridx = 0;
        gbc_lblNickname.gridy = 1;
        getContentPane().add(lblNickname, gbc_lblNickname);
        
        lblNicknameUsuario = new JLabel();
        GridBagConstraints gbc_lblNicknameUsuario = new GridBagConstraints();
        gbc_lblNicknameUsuario.gridwidth = 2;
        gbc_lblNicknameUsuario.insets = new Insets(0, 0, 5, 0);
        gbc_lblNicknameUsuario.gridx = 1;
        gbc_lblNicknameUsuario.gridy = 1;
        getContentPane().add(lblNicknameUsuario, gbc_lblNicknameUsuario);

        lblEmail = new JLabel("Email:");
        GridBagConstraints gbc_lblEmail = new GridBagConstraints();
        gbc_lblEmail.anchor = GridBagConstraints.EAST;
        gbc_lblEmail.insets = new Insets(5, 5, 5, 5);
        gbc_lblEmail.gridx = 0;
        gbc_lblEmail.gridy = 2;
        getContentPane().add(lblEmail, gbc_lblEmail);
                                                
        lblEmailUsuario = new JLabel();
        GridBagConstraints gbc_lblEmailUsuario = new GridBagConstraints();
        gbc_lblEmailUsuario.gridwidth = 2;
        gbc_lblEmailUsuario.insets = new Insets(0, 0, 5, 0);
        gbc_lblEmailUsuario.gridx = 1;
        gbc_lblEmailUsuario.gridy = 2;
        getContentPane().add(lblEmailUsuario, gbc_lblEmailUsuario);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setVisible(false);
        lblNombre.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblNombre = new GridBagConstraints();
        gbc_lblNombre.fill = GridBagConstraints.BOTH;
        gbc_lblNombre.insets = new Insets(5, 5, 5, 5);
        gbc_lblNombre.gridx = 0;
        gbc_lblNombre.gridy = 3;
        getContentPane().add(lblNombre, gbc_lblNombre);

        txtpNombre = new JTextPane();
        txtpNombre.setVisible(false);
        txtpNombre.setColumns(10);
        GridBagConstraints gbc_txtpNombre = new GridBagConstraints();
        gbc_txtpNombre.gridwidth = 2;
        gbc_txtpNombre.fill = GridBagConstraints.BOTH;
        gbc_txtpNombre.insets = new Insets(5, 5, 5, 15);
        gbc_txtpNombre.gridx = 1;
        gbc_txtpNombre.gridy = 3;
        getContentPane().add(txtpNombre, gbc_txtpNombre);
        
        // CAMPOS ORGANIZADOR
            //descripción
        lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setVerticalAlignment(SwingConstants.TOP);
        lblDescripcion.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDescripcion.setVisible(false);
        
            //fecha nacimiento
        lblFechaNacimiento = new JLabel("Fecha nacimiento:");
        lblFechaNacimiento.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblfechanacimiento = new GridBagConstraints();
        gbc_lblfechanacimiento.anchor = GridBagConstraints.EAST;
        gbc_lblfechanacimiento.insets = new Insets(5, 5, 5, 5);
        gbc_lblfechanacimiento.gridx = 0;
        gbc_lblfechanacimiento.gridy = 5;
        getContentPane().add(lblFechaNacimiento, gbc_lblfechanacimiento);

        spinnerFecha = new JSpinner(modelFecha);
		JSpinner.DateEditor de_spinnerFecha = new JSpinner.DateEditor(spinnerFecha, "dd/MM/yyyy");
		spinnerFecha.setEditor(de_spinnerFecha);

        GridBagConstraints gbc_spinnerFecha = new GridBagConstraints();
        gbc_spinnerFecha.fill = GridBagConstraints.HORIZONTAL;
        gbc_spinnerFecha.anchor = GridBagConstraints.WEST;
        gbc_spinnerFecha.insets = new Insets(0, 0, 5, 5);
        gbc_spinnerFecha.gridx = 1;
        gbc_spinnerFecha.gridy = 5;
        getContentPane().add(spinnerFecha, gbc_spinnerFecha);

        spinnerFecha.setValue(Date.from(LocalDate.of(2000, 1, 1).atStartOfDay(ZoneId.systemDefault()).toInstant()));

        GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
        gbc_lblDescripcion.anchor = GridBagConstraints.EAST;
        gbc_lblDescripcion.fill = GridBagConstraints.BOTH;
        gbc_lblDescripcion.insets = new Insets(5, 5, 5, 5);
        gbc_lblDescripcion.gridx = 0;
        gbc_lblDescripcion.gridy = 8;
        getContentPane().add(lblDescripcion, gbc_lblDescripcion);

        txtpDescripcion = new JTextPane();
        txtpDescripcion.setColumns(10);
        txtpDescripcion.setVisible(false);
        GridBagConstraints gbc_txtpDescripcion = new GridBagConstraints();
        gbc_txtpDescripcion.gridwidth = 2;
        gbc_txtpDescripcion.fill = GridBagConstraints.BOTH;
        gbc_txtpDescripcion.insets = new Insets(5, 5, 5, 15);
        gbc_txtpDescripcion.gridx = 1;
        gbc_txtpDescripcion.gridy = 8;
        getContentPane().add(txtpDescripcion, gbc_txtpDescripcion);
        
            //link
        lblLink = new JLabel("Link:");
        lblLink.setHorizontalAlignment(SwingConstants.RIGHT);
        lblLink.setVisible(false);

        GridBagConstraints gbc_lblLink = new GridBagConstraints();
        gbc_lblLink.fill = GridBagConstraints.BOTH;
        gbc_lblLink.insets = new Insets(5, 5, 5, 5);
        gbc_lblLink.gridx = 0;
        gbc_lblLink.gridy = 6;
        getContentPane().add(lblLink, gbc_lblLink);

        txtpLink = new JTextPane();
        txtpLink.setColumns(10);
        txtpLink.setVisible(false);
        GridBagConstraints gbc_txtpLink = new GridBagConstraints();
        gbc_txtpLink.gridwidth = 2;
        gbc_txtpLink.fill = GridBagConstraints.BOTH;
        gbc_txtpLink.insets = new Insets(5, 5, 5, 15);
        gbc_txtpLink.gridx = 1;
        gbc_txtpLink.gridy = 6;
        getContentPane().add(txtpLink, gbc_txtpLink);
                                
        // CAMPOS ASISTENTE
            //apellido
        lblApellido = new JLabel("Apellido:");
        lblApellido.setHorizontalAlignment(SwingConstants.RIGHT);
        lblApellido.setVisible(false);

        GridBagConstraints gbc_lblApellido = new GridBagConstraints();
        gbc_lblApellido.fill = GridBagConstraints.HORIZONTAL;
        gbc_lblApellido.insets = new Insets(5, 5, 5, 5);
        gbc_lblApellido.gridx = 0;
        gbc_lblApellido.gridy = 4;
        getContentPane().add(lblApellido, gbc_lblApellido);

        txtpApellido = new JTextPane();
        txtpApellido.setColumns(10);
        txtpApellido.setVisible(false);
        GridBagConstraints gbc_txtpApellido = new GridBagConstraints();
        gbc_txtpApellido.gridwidth = 2;
        gbc_txtpApellido.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtpApellido.insets = new Insets(5, 5, 5, 15);
        gbc_txtpApellido.gridx = 1;
        gbc_txtpApellido.gridy = 4;
        getContentPane().add(txtpApellido, gbc_txtpApellido);

        

        




        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
				Usuarios.setSelectedIndex(-1);;
                setVisible(false);
            }
        });
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.BOTH;
        gbc_btnCancelar.insets = new Insets(5, 5, 0, 15);
        gbc_btnCancelar.gridx = 2;
        gbc_btnCancelar.gridy = 10;
        getContentPane().add(btnCancelar, gbc_btnCancelar);
        
        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
    	    public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
    	    	limpiarCampos();
				Usuarios.setSelectedIndex(-1);;
    	    }
        });
    }

    private void limpiarCampos() {
        txtpEmail.setText("");
        txtpNombre.setText("");
        txtpApellido.setText("");
        txtpFechaNacimiento.setText("");
        txtpDescripcion.setText("");
        txtpLink.setText("");
        txtpInstitucion.setText("");

        lblEmail.setVisible(false);
        lblNombre.setVisible(false);
        txtpEmail.setVisible(false);
        txtpNombre.setVisible(false);
        lblApellido.setVisible(false);
        lblFechaNacimiento.setVisible(false);
        lblInstitucion.setVisible(false);
        lblDescripcion.setVisible(false);
        lblLink.setVisible(false);
        txtpApellido.setVisible(false);
        txtpDescripcion.setVisible(false);
        txtpFechaNacimiento.setVisible(false);
        txtpLink.setVisible(false);
        txtpInstitucion.setVisible(false);
    }

    public void cargarUsuarios() {
		List<String> usuarios = this.icu.listarUsuarios();
		usuarios.add(0, "");
		Usuarios.setModel(new DefaultComboBoxModel<String>((usuarios.toArray(new String[0]))));
    }
}