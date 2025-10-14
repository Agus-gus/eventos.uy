package presentacion;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import excepciones.UsuarioEmailRepetido;
import excepciones.UsuarioNicknameRepetido;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTUsuario;

@SuppressWarnings("serial")
public class AltaDeUsuario extends JInternalFrame {

    private IControladorUsuarios controlUsr;

    private JTextField textFieldNickname;
    private JTextField textFieldEmail;
    private JTextField textFieldNombre;
    private JTextField textFieldPassword;
    private JTextField textFieldConfirmePassword;
    private JLabel lblIngreseNickname;
    private JLabel lblIngreseEmail;
    private JLabel lblIngreseNombre;
    private JLabel lblIngresePassword;
    private JLabel lblConfirmePassword;

    private JLabel lblTipoUsuario;
    private JButton btnAsistente;
    private JButton btnOrganizador;
    boolean creandoAsistente = true;

    // Asistente
    private JLabel lblApellido;
    private JLabel lblFechaNacimiento;
    private JLabel lblInstitucion;
    private JTextField textFieldApellido;
    private JSpinner dateSpinner;
    private JComboBox<String> comboBoxInstitucion;
    // Organizador
    private JLabel lblDescripcion;
    private JLabel lblLink;
    private JTextField textFieldDescripcion;
    private JTextField textFieldLink;

    private JButton btnAceptar;
    private JButton btnCancelar;

    /**
     * Create the frame.
     */
    public AltaDeUsuario(IControladorUsuarios icu) {
        // Se inicializa con el controlador de usuarios
        controlUsr = icu;

        // Propiedades del JInternalFrame como dimensión, posición dentro del frame,
        // etc.
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Alta de Usuario");
        setBounds(10, 40, 360, 150);
        setSize(480, 360);

        // En este caso utilizaremos el GridBagLayout que permite armar una grilla
        // en donde las filas y columnas no son uniformes.
        // Conviene trabajar este componente desde la vista de diseño gráfico y sólo
        // manipular los valores para ajustar alguna cosa.
        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 100, 175, 175 };
        gridBagLayout.rowHeights = new int[] { 30, 30, 30, 30, 30, 30, 30, 30, 30, 30 };
        gridBagLayout.columnWeights = new double[] { 0.0, 0.0, 0.0, Double.MIN_VALUE };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
        getContentPane().setLayout(gridBagLayout);

        // Una etiqueta (JLabel) indicando que en el siguiente campo debe ingresarse
        // el nickname del usuario. El texto está alineado horizontalmente a la derecha
        // para
        // que quede casi pegado al campo de texto.
        lblIngreseNickname = new JLabel("Nickname:");
        lblIngreseNickname.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseNickname = new GridBagConstraints();
        gbc_lblIngreseNickname.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseNickname.insets = new Insets(5, 5, 5, 5);
        gbc_lblIngreseNickname.gridx = 0;
        gbc_lblIngreseNickname.gridy = 0;
        getContentPane().add(lblIngreseNickname, gbc_lblIngreseNickname);

        // Una campo de texto (JTextField) para ingresar el nickname del usuario.
        // Por defecto es posible ingresar cualquier string.
        textFieldNickname = new JTextField();
        GridBagConstraints gbc_textFieldNickname = new GridBagConstraints();
        gbc_textFieldNickname.gridwidth = 2;
        gbc_textFieldNickname.fill = GridBagConstraints.BOTH;
        gbc_textFieldNickname.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldNickname.gridx = 1;
        gbc_textFieldNickname.gridy = 0;
        getContentPane().add(textFieldNickname, gbc_textFieldNickname);
        textFieldNickname.setColumns(10);

        // Una etiqueta (JLabel) indicando que en el siguiente campo debe ingresarse
        // el nickname del usuario. El texto está alineado horizontalmente a la derecha
        // para
        // que quede casi pegado al campo de texto.
        lblIngreseEmail = new JLabel("Email:");
        lblIngreseEmail.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseEmail = new GridBagConstraints();
        gbc_lblIngreseEmail.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseEmail.insets = new Insets(5, 5, 5, 5);
        gbc_lblIngreseEmail.gridx = 0;
        gbc_lblIngreseEmail.gridy = 1;
        getContentPane().add(lblIngreseEmail, gbc_lblIngreseEmail);

        // Una campo de texto (JTextField) para ingresar el email del usuario.
        // Por defecto es posible ingresar cualquier string.
        textFieldEmail = new JTextField();
        GridBagConstraints gbc_textFieldEmail = new GridBagConstraints();
        gbc_textFieldEmail.gridwidth = 2;
        gbc_textFieldEmail.fill = GridBagConstraints.BOTH;
        gbc_textFieldEmail.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldEmail.gridx = 1;
        gbc_textFieldEmail.gridy = 1;
        getContentPane().add(textFieldEmail, gbc_textFieldEmail);
        textFieldEmail.setColumns(10);

        // Una etiqueta (JLabel) indicando que en el siguiente campo debe ingresarse
        // el nombre del usuario. El texto está alineado horizontalmente a la derecha
        // para
        // que quede casi pegado al campo de texto.
        lblIngreseNombre = new JLabel("Nombre:");
        lblIngreseNombre.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseNombre = new GridBagConstraints();
        gbc_lblIngreseNombre.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseNombre.insets = new Insets(5, 5, 5, 5);
        gbc_lblIngreseNombre.gridx = 0;
        gbc_lblIngreseNombre.gridy = 2;
        getContentPane().add(lblIngreseNombre, gbc_lblIngreseNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setColumns(10);
        GridBagConstraints gbc_textFieldNombre = new GridBagConstraints();
        gbc_textFieldNombre.gridwidth = 2;
        gbc_textFieldNombre.fill = GridBagConstraints.BOTH;
        gbc_textFieldNombre.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldNombre.gridx = 1;
        gbc_textFieldNombre.gridy = 2;
        getContentPane().add(textFieldNombre, gbc_textFieldNombre);

        lblIngresePassword = new JLabel("Contraseña:");
        lblIngresePassword.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngresePassword = new GridBagConstraints();
        gbc_lblIngresePassword.fill = GridBagConstraints.BOTH;
        gbc_lblIngresePassword.insets = new Insets(5, 5, 5, 5);
        gbc_lblIngresePassword.gridx = 0;
        gbc_lblIngresePassword.gridy = 3;
        getContentPane().add(lblIngresePassword, gbc_lblIngresePassword);

        textFieldPassword = new JTextField();
        textFieldPassword.setColumns(10);
        GridBagConstraints gbc_textFieldPassword = new GridBagConstraints();
        gbc_textFieldPassword.gridwidth = 2;
        gbc_textFieldPassword.fill = GridBagConstraints.BOTH;
        gbc_textFieldPassword.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldPassword.gridx = 1;
        gbc_textFieldPassword.gridy = 3;
        getContentPane().add(textFieldPassword, gbc_textFieldPassword);

        lblConfirmePassword = new JLabel("Confirme contraseña:");
        lblConfirmePassword.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblConfirmePassword = new GridBagConstraints();
        gbc_lblConfirmePassword.fill = GridBagConstraints.HORIZONTAL;
        gbc_lblConfirmePassword.insets = new Insets(5, 5, 5, 5);
        gbc_lblConfirmePassword.gridx = 0;
        gbc_lblConfirmePassword.gridy = 4;
        getContentPane().add(lblConfirmePassword, gbc_lblConfirmePassword);

        textFieldConfirmePassword = new JTextField();
        textFieldConfirmePassword.setColumns(10);
        GridBagConstraints gbc_textFieldConfirmePassword = new GridBagConstraints();
        gbc_textFieldConfirmePassword.gridwidth = 2;
        gbc_textFieldConfirmePassword.fill = GridBagConstraints.HORIZONTAL;
        gbc_textFieldConfirmePassword.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldConfirmePassword.gridx = 1;
        gbc_textFieldConfirmePassword.gridy = 4;
        getContentPane().add(textFieldConfirmePassword, gbc_textFieldConfirmePassword);

        lblTipoUsuario = new JLabel("Tipo de Usuario:");
        lblTipoUsuario.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblTipoUsuario = new GridBagConstraints();
        gbc_lblTipoUsuario.fill = GridBagConstraints.BOTH;
        gbc_lblTipoUsuario.insets = new Insets(5, 20, 5, 5);
        gbc_lblTipoUsuario.gridx = 0;
        gbc_lblTipoUsuario.gridy = 5;
        getContentPane().add(lblTipoUsuario, gbc_lblTipoUsuario);

        btnAsistente = new JButton("Asistente");
        btnAsistente.setFocusPainted(false);
        btnAsistente.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!creandoAsistente || !lblApellido.isVisible()) {
                    lblDescripcion.setVisible(false);
                    textFieldDescripcion.setVisible(false);
                    textFieldDescripcion.setText("");
                    lblLink.setVisible(false);
                    textFieldLink.setVisible(false);
                    textFieldLink.setText("");

                    creandoAsistente = true;
                    lblApellido.setVisible(true);
                    textFieldApellido.setVisible(true);
                    lblFechaNacimiento.setVisible(true);
                    dateSpinner.setVisible(true);
                    lblInstitucion.setVisible(true);
                    comboBoxInstitucion.setVisible(true);

                    btnAceptar.setVisible(true);
                    
                    btnAsistente.setBackground(Color.GREEN);
                    btnAsistente.setForeground(UIManager.getColor("Button.foreground"));
                    btnOrganizador.setBackground(UIManager.getColor("Button.background"));
                    btnOrganizador.setForeground(UIManager.getColor("Button.foreground"));
                }
            }
        });
        GridBagConstraints gbc_btnAsistente = new GridBagConstraints();
        gbc_btnAsistente.fill = GridBagConstraints.BOTH;
        gbc_btnAsistente.insets = new Insets(5, 5, 5, 5);
        gbc_btnAsistente.gridx = 1;
        gbc_btnAsistente.gridy = 5;
        getContentPane().add(btnAsistente, gbc_btnAsistente);

        btnOrganizador = new JButton("Organizador");
        btnOrganizador.setFocusPainted(false);
        btnOrganizador.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (creandoAsistente || !lblDescripcion.isVisible()) {
                    lblApellido.setVisible(false);
                    textFieldApellido.setVisible(false);
                    textFieldApellido.setText("");
                    lblFechaNacimiento.setVisible(false);
                    dateSpinner.setVisible(false);
                    dateSpinner.setValue(new Date());
                    lblInstitucion.setVisible(false);
                    comboBoxInstitucion.setVisible(false);
                    comboBoxInstitucion.setSelectedIndex(-1);

                    creandoAsistente = false;
                    lblDescripcion.setVisible(true);
                    textFieldDescripcion.setVisible(true);
                    lblLink.setVisible(true);
                    textFieldLink.setVisible(true);

                    btnAceptar.setVisible(true);
                    btnAsistente.setBackground(UIManager.getColor("Button.background"));
                    btnAsistente.setForeground(UIManager.getColor("Button.foreground"));
                    btnOrganizador.setBackground(Color.GREEN);
                    btnOrganizador.setForeground(UIManager.getColor("Button.foreground"));
                }
            }
        });
        GridBagConstraints gbc_btnOrganizador = new GridBagConstraints();
        gbc_btnOrganizador.fill = GridBagConstraints.BOTH;
        gbc_btnOrganizador.insets = new Insets(5, 5, 5, 15);
        gbc_btnOrganizador.gridx = 2;
        gbc_btnOrganizador.gridy = 5;
        getContentPane().add(btnOrganizador, gbc_btnOrganizador);

        // CAMPOS ASISTENTE
        lblApellido = new JLabel("Apellido:");
        lblApellido.setHorizontalAlignment(SwingConstants.RIGHT);
        lblApellido.setVisible(false);
        GridBagConstraints gbc_lblApellido = new GridBagConstraints();
        gbc_lblApellido.fill = GridBagConstraints.HORIZONTAL;
        gbc_lblApellido.insets = new Insets(5, 5, 5, 5);
        gbc_lblApellido.gridx = 0;
        gbc_lblApellido.gridy = 6;
        getContentPane().add(lblApellido, gbc_lblApellido);

        textFieldApellido = new JTextField();
        textFieldApellido.setColumns(10);
        textFieldApellido.setVisible(false);
        GridBagConstraints gbc_textFieldApellido = new GridBagConstraints();
        gbc_textFieldApellido.gridwidth = 2;
        gbc_textFieldApellido.fill = GridBagConstraints.HORIZONTAL;
        gbc_textFieldApellido.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldApellido.gridx = 1;
        gbc_textFieldApellido.gridy = 6;
        getContentPane().add(textFieldApellido, gbc_textFieldApellido);

        lblFechaNacimiento = new JLabel("Fecha nacimiento:");
        lblFechaNacimiento.setHorizontalAlignment(SwingConstants.RIGHT);
        lblFechaNacimiento.setVisible(false);
        GridBagConstraints gbc_lblfechanacimiento = new GridBagConstraints();
        gbc_lblfechanacimiento.fill = GridBagConstraints.BOTH;
        gbc_lblfechanacimiento.insets = new Insets(5, 5, 5, 5);
        gbc_lblfechanacimiento.gridx = 0;
        gbc_lblfechanacimiento.gridy = 7;
        getContentPane().add(lblFechaNacimiento, gbc_lblfechanacimiento);

        SpinnerDateModel model = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);
        dateSpinner = new JSpinner(model);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy");
        dateSpinner.setEditor(editor);

        dateSpinner.setVisible(false);
        GridBagConstraints gbc_dateSpinner = new GridBagConstraints();
        gbc_dateSpinner.fill = GridBagConstraints.HORIZONTAL;
        gbc_dateSpinner.anchor = GridBagConstraints.WEST;
        gbc_dateSpinner.insets = new Insets(5, 5, 5, 15);
        gbc_dateSpinner.gridx = 1;
        gbc_dateSpinner.gridy = 7;
        getContentPane().add(dateSpinner, gbc_dateSpinner);

        lblInstitucion = new JLabel("Institución:");
        lblInstitucion.setHorizontalAlignment(SwingConstants.RIGHT);
        lblInstitucion.setVisible(false);
        GridBagConstraints gbc_lblInstitucion = new GridBagConstraints();
        gbc_lblInstitucion.fill = GridBagConstraints.BOTH;
        gbc_lblInstitucion.insets = new Insets(5, 5, 5, 5);
        gbc_lblInstitucion.gridx = 0;
        gbc_lblInstitucion.gridy = 8;
        getContentPane().add(lblInstitucion, gbc_lblInstitucion);

        comboBoxInstitucion = new JComboBox<>();
        comboBoxInstitucion.setVisible(false);
        GridBagConstraints gbc_comboBoxInstitucion = new GridBagConstraints();
        gbc_comboBoxInstitucion.gridwidth = 2;
        gbc_comboBoxInstitucion.fill = GridBagConstraints.BOTH;
        gbc_comboBoxInstitucion.insets = new Insets(5, 5, 5, 15);
        gbc_comboBoxInstitucion.gridx = 1;
        gbc_comboBoxInstitucion.gridy = 8;
        getContentPane().add(comboBoxInstitucion, gbc_comboBoxInstitucion);

        // CAMPOS ORGANIZADOR
        lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDescripcion.setVisible(false);
        GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
        gbc_lblDescripcion.fill = GridBagConstraints.BOTH;
        gbc_lblDescripcion.insets = new Insets(5, 5, 5, 5);
        gbc_lblDescripcion.gridx = 0;
        gbc_lblDescripcion.gridy = 6;
        getContentPane().add(lblDescripcion, gbc_lblDescripcion);

        textFieldDescripcion = new JTextField();
        textFieldDescripcion.setColumns(10);
        textFieldDescripcion.setVisible(false);
        GridBagConstraints gbc_textFieldDescripcion = new GridBagConstraints();
        gbc_textFieldDescripcion.gridwidth = 2;
        gbc_textFieldDescripcion.fill = GridBagConstraints.BOTH;
        gbc_textFieldDescripcion.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldDescripcion.gridx = 1;
        gbc_textFieldDescripcion.gridy = 6;
        getContentPane().add(textFieldDescripcion, gbc_textFieldDescripcion);

        lblLink = new JLabel("Link:");
        lblLink.setHorizontalAlignment(SwingConstants.RIGHT);
        lblLink.setVisible(false);
        GridBagConstraints gbc_lblLink = new GridBagConstraints();
        gbc_lblLink.fill = GridBagConstraints.BOTH;
        gbc_lblLink.insets = new Insets(5, 5, 5, 5);
        gbc_lblLink.gridx = 0;
        gbc_lblLink.gridy = 7;
        getContentPane().add(lblLink, gbc_lblLink);

        textFieldLink = new JTextField();
        textFieldLink.setColumns(10);
        textFieldLink.setVisible(false);
        GridBagConstraints gbc_textFieldLink = new GridBagConstraints();
        gbc_textFieldLink.gridwidth = 2;
        gbc_textFieldLink.fill = GridBagConstraints.BOTH;
        gbc_textFieldLink.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldLink.gridx = 1;
        gbc_textFieldLink.gridy = 7;
        getContentPane().add(textFieldLink, gbc_textFieldLink);

        btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                cmdRegistroUsuarioActionPerformed(arg0);
            }
        });
        btnAceptar.setVisible(false); // Inicialmente oculto, se mostrara al seleccionar el tipo de usuario

        GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
        gbc_btnAceptar.fill = GridBagConstraints.BOTH;
        gbc_btnAceptar.insets = new Insets(5, 5, 5, 5);
        gbc_btnAceptar.gridx = 1;
        gbc_btnAceptar.gridy = 9;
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
        gbc_btnCancelar.gridy = 9;
        getContentPane().add(btnCancelar, gbc_btnCancelar);
        
        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
    	    public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
    	    	limpiarFormulario();
    	    }
        });
    }

    protected void cmdRegistroUsuarioActionPerformed(ActionEvent arg0) {
        String nickname = this.textFieldNickname.getText();
        String email = this.textFieldEmail.getText();
        String nombre = this.textFieldNombre.getText();
        String password = this.textFieldPassword.getText();

        if (checkFormulario()) {
            try {
                DTUsuario dtUsuario;
                if (creandoAsistente) {
                    String apellido = this.textFieldApellido.getText();
                    Date dateNacimiento = (Date) this.dateSpinner.getValue();
                    LocalDate fechaNacimiento = dateNacimiento.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

					DTAsistente dtAsist = new DTAsistente();
					dtAsist.setNickname(nickname);
					dtAsist.setEmail(email);
					dtAsist.setNombre(nombre);
					dtAsist.setPassword(password);
					dtAsist.setApellido(apellido);
					dtAsist.setFechaNacimiento(fechaNacimiento);
                    if (this.comboBoxInstitucion.getSelectedIndex() > 0) {
                        String institucion = (String) this.comboBoxInstitucion.getSelectedItem();
                        dtAsist.setInstitucion(institucion);
                    } 
                    dtUsuario = dtAsist;
                } else {
                    String descripcion = this.textFieldDescripcion.getText();
                    String link = this.textFieldLink.getText();
                    DTOrganizador dtOrg = new DTOrganizador();
					dtOrg.setNickname(nickname);
					dtOrg.setEmail(email);
					dtOrg.setNombre(nombre);
					dtOrg.setPassword(password);
					dtOrg.setDescripcion(descripcion);
					dtOrg.setLink(link);
                    
                    dtUsuario = dtOrg;
                }
                controlUsr.altaUsuario(dtUsuario);

                JOptionPane.showMessageDialog(this, "El Usuario se ha creado con éxito", "Alta Usuario",
                        JOptionPane.INFORMATION_MESSAGE);

                limpiarFormulario();
                setVisible(false);

            } catch (UsuarioNicknameRepetido error) {
                JOptionPane.showMessageDialog(this, error.getMessage(), "Alta Usuario", JOptionPane.ERROR_MESSAGE);
            } catch (UsuarioEmailRepetido error) {
                JOptionPane.showMessageDialog(this, error.getMessage(), "Alta Usuario", JOptionPane.ERROR_MESSAGE);
            } catch (Exception error) {
                JOptionPane.showMessageDialog(this, "Error al registrar el usuario: " + error.getMessage(),
                        "Alta Usuario", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private boolean checkFormulario() {
        String nickname = this.textFieldNickname.getText();
        String email = this.textFieldEmail.getText();
        String nombre = this.textFieldNombre.getText();
        String password = this.textFieldPassword.getText();
        String confirmePassword = this.textFieldConfirmePassword.getText();
        // Asistente
        String apellido = this.textFieldApellido.getText();
        // Organizador
        String descripcion = this.textFieldDescripcion.getText();

        List<String> campos = new ArrayList<>();
        String camposFaltantes = "";
        if (nickname.equals("")) {
            campos.add("Nickname");
        }
        if (email.equals("")) {
            campos.add("Email");
        }
        if (nombre.equals("")) {
            campos.add("Nombre");
        }
        if (password.equals("")) {
            campos.add("Contraseña");
        }
        if (confirmePassword.equals("")) {
            campos.add("Confirmación de Contraseña");
        }

        if (creandoAsistente) {
            if (apellido.equals("")) {
                campos.add("Apellido");
            }
        } else {
            if (descripcion.equals("")) {
                campos.add("Descripción");
            }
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
                    "Registrar Usuario",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (!password.equals(confirmePassword)) {
            JOptionPane.showMessageDialog(this, "La contraseña y su confirmación no coinciden",
                    "Registrar Usuario",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private void limpiarFormulario() {
        textFieldNickname.setText("");
        textFieldEmail.setText("");
        textFieldNombre.setText("");
        textFieldApellido.setText("");
        textFieldPassword.setText("");
        textFieldConfirmePassword.setText("");
        dateSpinner.setValue(new Date());
        textFieldDescripcion.setText("");
        textFieldLink.setText("");
        comboBoxInstitucion.setSelectedIndex(-1);

        lblApellido.setVisible(false);
        lblFechaNacimiento.setVisible(false);
        lblInstitucion.setVisible(false);
        lblDescripcion.setVisible(false);
        lblLink.setVisible(false);
        
        textFieldApellido.setVisible(false);
        textFieldDescripcion.setVisible(false);
        dateSpinner.setVisible(false);
        textFieldLink.setVisible(false);
        comboBoxInstitucion.setVisible(false);
        btnAceptar.setVisible(false);

		btnAsistente.setBackground(UIManager.getColor("Button.background"));
		btnAsistente.setForeground(UIManager.getColor("Button.foreground"));
		btnOrganizador.setBackground(UIManager.getColor("Button.background"));
		btnOrganizador.setForeground(UIManager.getColor("Button.foreground"));
    }

    public void cargarInstituciones() {
        List<String> instituciones = controlUsr.listarInstituciones();
        instituciones.add(0, "");
        comboBoxInstitucion.setModel(new DefaultComboBoxModel<String>((instituciones.toArray(new String[0]))));
    }
}
