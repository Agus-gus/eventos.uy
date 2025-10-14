package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.JList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.ListSelectionModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;

import java.beans.PropertyVetoException;

import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;

import excepciones.UsuarioNoExiste;
import excepciones.EdicionNoExiste;
import logica.controladores.IControladorUsuarios;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTUsuario;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTOrganizador;


@SuppressWarnings("serial")
public class ConsultaDeUsuario extends JInternalFrame {

    private IControladorUsuarios controlUsr;
    private IControladorEventos controlEventos;
    private ConsultaDeRegistro consultaDeRegistroInternalFrame;
    private ConsultaDeEdicionDeEvento consultaDeEdicionInternalFrame;

    private JComboBox<String> comboBoxNickname;
    private JLabel textFieldEmail;
    private JLabel textFieldNombre;
    private JLabel lblNickname;
    private JLabel lblEmail;
    private JLabel lblNombre;

    boolean creandoAsistente = true;

    // Asistente    
    private JLabel lblApellido;
    private JLabel lblFechaNacimiento;
    private JLabel lblInstitucion;
    private JLabel textFieldApellido;
    private JLabel textFieldFechaNacimiento;
    private JLabel textFieldInstitucion;
    // Organizador
    private JLabel lblDescripcion;
    private JLabel lblLink;
    private JLabel textFieldDescripcion;
    private JLabel textFieldLink;

    private JLabel lblAsociados;
    private JList<String> listAsociados;
    private JButton btnConsultaAsociados;
    private JButton btnCancelar;

    public ConsultaDeUsuario(IControladorUsuarios icu, IControladorEventos ice, ConsultaDeRegistro consultaDeRegistro, ConsultaDeEdicionDeEvento consultaDeEdicion) {
        controlUsr = icu;
        controlEventos = ice;
        consultaDeRegistroInternalFrame = consultaDeRegistro;
        consultaDeEdicionInternalFrame = consultaDeEdicion;

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Consulta de Usuario");
        setBounds(10, 40, 360, 150);
        setSize(435, 300);

        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 120, 120, 120, 0 };
        gridBagLayout.rowHeights = new int[] { 30, 30, 30, 0, 0 };
        gridBagLayout.columnWeights = new double[] { 0.0, 0.0, 0.0, Double.MIN_VALUE };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
        getContentPane().setLayout(gridBagLayout);

        lblNickname = new JLabel("Nickname:");
        lblNickname.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblNickname = new GridBagConstraints();
        gbc_lblNickname.fill = GridBagConstraints.BOTH;
        gbc_lblNickname.insets = new Insets(5, 5, 5, 5);
        gbc_lblNickname.gridx = 0;
        gbc_lblNickname.gridy = 0;
        getContentPane().add(lblNickname, gbc_lblNickname);

        comboBoxNickname = new JComboBox<>();
        comboBoxNickname.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	limpiarFormulario();
            	if (comboBoxNickname.getSelectedIndex() > 0) {
					String nickname = (String) comboBoxNickname.getSelectedItem();
            		try {
            			DTUsuario usuario = controlUsr.getUsuario(nickname);
            			lblEmail.setVisible(true);
            			textFieldEmail.setText(usuario.getEmail());
            			textFieldEmail.setVisible(true);
            			lblNombre.setVisible(true);
            			textFieldNombre.setText(usuario.getNombre());
            			textFieldNombre.setVisible(true);
            			if (usuario instanceof DTAsistente) {
            				DTAsistente asistente = (DTAsistente) usuario;
							lblApellido.setVisible(true);
							textFieldApellido.setText(asistente.getApellido());
							textFieldApellido.setVisible(true);
							lblFechaNacimiento.setVisible(true);
							textFieldFechaNacimiento.setText(asistente.getFechaNacimiento().toString());
							textFieldFechaNacimiento.setVisible(true);
							lblInstitucion.setVisible(true);
							textFieldInstitucion.setText(asistente.getInstitucion());
							textFieldInstitucion.setVisible(true);

							DefaultListModel<String> model_registros = (DefaultListModel<String>) listAsociados.getModel();
							model_registros.clear();
							for (String registro : asistente.getRegistros())
								model_registros.addElement(registro);
							lblAsociados.setText("Registros");
							btnConsultaAsociados.setText("Consultar Registro");
            			} else {
            				DTOrganizador organizador = (DTOrganizador) usuario;
            				lblDescripcion.setVisible(true);
            				textFieldDescripcion.setText(organizador.getDescripcion());
            				textFieldDescripcion.setVisible(true);
            				lblLink.setVisible(true);
            				textFieldLink.setText(organizador.getLink());
            				textFieldLink.setVisible(true);
							DefaultListModel<String> model_ediciones = (DefaultListModel<String>) listAsociados.getModel();
							model_ediciones.clear();
							for (String edicion : organizador.getEdiciones())
								model_ediciones.addElement(edicion);
							lblAsociados.setText("Ediciones");
							btnConsultaAsociados.setText("Consultar Edicion");
            			}
						lblAsociados.setVisible(true);
						listAsociados.setVisible(true);
						btnConsultaAsociados.setVisible(true);
					} catch (UsuarioNoExiste error) {
						JOptionPane.showMessageDialog(null, error.getMessage(), "Consulta de Usuario", JOptionPane.ERROR_MESSAGE);
					} catch (Exception error) {
						JOptionPane.showMessageDialog(null, "Error al consultar el usuario: " + error.getMessage(),
								"Consulta de Usuario", JOptionPane.ERROR_MESSAGE);
					}
            			
            		
            		
            		
            	}
            	
            }
        });
        GridBagConstraints gbc_comboBoxNickname = new GridBagConstraints();
        gbc_comboBoxNickname.gridwidth = 2;
        gbc_comboBoxNickname.fill = GridBagConstraints.BOTH;
        gbc_comboBoxNickname.insets = new Insets(5, 5, 5, 15);
        gbc_comboBoxNickname.gridx = 1;
        gbc_comboBoxNickname.gridy = 0;
        getContentPane().add(comboBoxNickname, gbc_comboBoxNickname);

        lblEmail = new JLabel("Email:");
        lblEmail.setVisible(false);
        lblEmail.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblEmail = new GridBagConstraints();
        gbc_lblEmail.fill = GridBagConstraints.BOTH;
        gbc_lblEmail.insets = new Insets(5, 5, 5, 5);
        gbc_lblEmail.gridx = 0;
        gbc_lblEmail.gridy = 1;
        getContentPane().add(lblEmail, gbc_lblEmail);

        textFieldEmail = new JLabel();
        textFieldEmail.setVisible(false);
        GridBagConstraints gbc_textFieldEmail = new GridBagConstraints();
        gbc_textFieldEmail.gridwidth = 2;
        gbc_textFieldEmail.fill = GridBagConstraints.BOTH;
        gbc_textFieldEmail.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldEmail.gridx = 1;
        gbc_textFieldEmail.gridy = 1;
        getContentPane().add(textFieldEmail, gbc_textFieldEmail);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setVisible(false);
        lblNombre.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblNombre = new GridBagConstraints();
        gbc_lblNombre.fill = GridBagConstraints.BOTH;
        gbc_lblNombre.insets = new Insets(5, 5, 5, 5);
        gbc_lblNombre.gridx = 0;
        gbc_lblNombre.gridy = 2;
        getContentPane().add(lblNombre, gbc_lblNombre);

        textFieldNombre = new JLabel();
        textFieldNombre.setVisible(false);
        GridBagConstraints gbc_textFieldNombre = new GridBagConstraints();
        gbc_textFieldNombre.gridwidth = 2;
        gbc_textFieldNombre.fill = GridBagConstraints.BOTH;
        gbc_textFieldNombre.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldNombre.gridx = 1;
        gbc_textFieldNombre.gridy = 2;
        getContentPane().add(textFieldNombre, gbc_textFieldNombre);

        // CAMPOS ASISTENTE
        lblApellido = new JLabel("Apellido:");
        lblApellido.setHorizontalAlignment(SwingConstants.RIGHT);
        lblApellido.setVisible(false);
        GridBagConstraints gbc_lblApellido = new GridBagConstraints();
        gbc_lblApellido.fill = GridBagConstraints.HORIZONTAL;
        gbc_lblApellido.insets = new Insets(5, 5, 5, 5);
        gbc_lblApellido.gridx = 0;
        gbc_lblApellido.gridy = 3;
        getContentPane().add(lblApellido, gbc_lblApellido);

        textFieldApellido = new JLabel();
        textFieldApellido.setVisible(false);
        GridBagConstraints gbc_textFieldApellido = new GridBagConstraints();
        gbc_textFieldApellido.gridwidth = 2;
        gbc_textFieldApellido.fill = GridBagConstraints.HORIZONTAL;
        gbc_textFieldApellido.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldApellido.gridx = 1;
        gbc_textFieldApellido.gridy = 3;
        getContentPane().add(textFieldApellido, gbc_textFieldApellido);

        lblFechaNacimiento = new JLabel("Fecha nacimiento:");
        lblFechaNacimiento.setHorizontalAlignment(SwingConstants.RIGHT);
        lblFechaNacimiento.setVisible(false);
        GridBagConstraints gbc_lblfechanacimiento = new GridBagConstraints();
        gbc_lblfechanacimiento.fill = GridBagConstraints.BOTH;
        gbc_lblfechanacimiento.insets = new Insets(5, 5, 5, 5);
        gbc_lblfechanacimiento.gridx = 0;
        gbc_lblfechanacimiento.gridy = 4;
        getContentPane().add(lblFechaNacimiento, gbc_lblfechanacimiento);

        textFieldFechaNacimiento = new JLabel();
        textFieldFechaNacimiento.setVisible(false);
        GridBagConstraints gbc_textFieldFechaNacimiento= new GridBagConstraints();
        gbc_textFieldFechaNacimiento.gridwidth = 2;
        gbc_textFieldFechaNacimiento.fill = GridBagConstraints.BOTH;
        gbc_textFieldFechaNacimiento.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldFechaNacimiento.gridx = 1;
        gbc_textFieldFechaNacimiento.gridy = 4;
        getContentPane().add(textFieldFechaNacimiento, gbc_textFieldFechaNacimiento);

        lblInstitucion = new JLabel("Institución:");
        lblInstitucion.setHorizontalAlignment(SwingConstants.RIGHT);
        lblInstitucion.setVisible(false);
        GridBagConstraints gbc_lblInstitucion = new GridBagConstraints();
        gbc_lblInstitucion.fill = GridBagConstraints.BOTH;
        gbc_lblInstitucion.insets = new Insets(5, 5, 5, 5);
        gbc_lblInstitucion.gridx = 0;
        gbc_lblInstitucion.gridy = 5;
        getContentPane().add(lblInstitucion, gbc_lblInstitucion);

        textFieldInstitucion = new JLabel();
        textFieldInstitucion.setVisible(false);
        GridBagConstraints gbc_textFieldInstitucion = new GridBagConstraints();
        gbc_textFieldInstitucion.gridwidth = 2;
        gbc_textFieldInstitucion.fill = GridBagConstraints.BOTH;
        gbc_textFieldInstitucion.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldInstitucion.gridx = 1;
        gbc_textFieldInstitucion.gridy = 5;
        getContentPane().add(textFieldInstitucion, gbc_textFieldInstitucion);

        // CAMPOS ORGANIZADOR
        lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDescripcion.setVisible(false);
        GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
        gbc_lblDescripcion.fill = GridBagConstraints.BOTH;
        gbc_lblDescripcion.insets = new Insets(5, 5, 5, 5);
        gbc_lblDescripcion.gridx = 0;
        gbc_lblDescripcion.gridy = 3;
        getContentPane().add(lblDescripcion, gbc_lblDescripcion);

        textFieldDescripcion = new JLabel();
        textFieldDescripcion.setVisible(false);
        GridBagConstraints gbc_textFieldDescripcion = new GridBagConstraints();
        gbc_textFieldDescripcion.gridwidth = 2;
        gbc_textFieldDescripcion.fill = GridBagConstraints.BOTH;
        gbc_textFieldDescripcion.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldDescripcion.gridx = 1;
        gbc_textFieldDescripcion.gridy = 3;
        getContentPane().add(textFieldDescripcion, gbc_textFieldDescripcion);

        lblLink = new JLabel("Link:");
        lblLink.setHorizontalAlignment(SwingConstants.RIGHT);
        lblLink.setVisible(false);
        GridBagConstraints gbc_lblLink = new GridBagConstraints();
        gbc_lblLink.fill = GridBagConstraints.BOTH;
        gbc_lblLink.insets = new Insets(5, 5, 5, 5);
        gbc_lblLink.gridx = 0;
        gbc_lblLink.gridy = 4;
        getContentPane().add(lblLink, gbc_lblLink);

        textFieldLink = new JLabel();
        textFieldLink.setVisible(false);
        GridBagConstraints gbc_textFieldLink = new GridBagConstraints();
        gbc_textFieldLink.gridwidth = 2;
        gbc_textFieldLink.fill = GridBagConstraints.BOTH;
        gbc_textFieldLink.insets = new Insets(5, 5, 5, 15);
        gbc_textFieldLink.gridx = 1;
        gbc_textFieldLink.gridy = 4;
        getContentPane().add(textFieldLink, gbc_textFieldLink);

        
        lblAsociados = new JLabel();
        GridBagConstraints gbc_lblAsociados = new GridBagConstraints();
        gbc_lblAsociados.anchor = GridBagConstraints.EAST;
        gbc_lblAsociados.insets = new Insets(0, 0, 5, 5);
        gbc_lblAsociados.gridx = 0;
        gbc_lblAsociados.gridy = 6;
        getContentPane().add(lblAsociados, gbc_lblAsociados);

        listAsociados = new JList<String>();
        listAsociados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        GridBagConstraints gbc_listAsociados = new GridBagConstraints();
        gbc_listAsociados.gridwidth = 3;
        gbc_listAsociados.insets = new Insets(0, 0, 5, 15);
        gbc_listAsociados.fill = GridBagConstraints.BOTH;
        gbc_listAsociados.gridx = 1;
        gbc_listAsociados.gridy = 6;
        listAsociados.addListSelectionListener(new ListSelectionListener() {
        	@Override
        	public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                	btnConsultaAsociados.setEnabled(true);
                }
            }
        });
        getContentPane().add(listAsociados, gbc_listAsociados);
        listAsociados.setModel(new DefaultListModel<String>());
        
        btnConsultaAsociados = new JButton();
        GridBagConstraints gbc_btnConsultaAsociado = new GridBagConstraints();
        gbc_btnConsultaAsociado.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnConsultaAsociado.insets = new Insets(0, 0, 5, 10);
        gbc_btnConsultaAsociado.gridx = 1;
        gbc_btnConsultaAsociado.gridy = 7;
        getContentPane().add(btnConsultaAsociados, gbc_btnConsultaAsociado);
        btnConsultaAsociados.setEnabled(false);
        btnConsultaAsociados.setVisible(false);
        
        btnConsultaAsociados.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	consultarAsociado();
            }
        });
        
        
        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
				comboBoxNickname.setSelectedIndex(-1);;
                setVisible(false);
            }
        });
        
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.BOTH;
        gbc_btnCancelar.insets = new Insets(0, 0, 5, 10);
        gbc_btnCancelar.gridx = 2;
        gbc_btnCancelar.gridy = 7;
        getContentPane().add(btnCancelar, gbc_btnCancelar);
        
        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
    	    public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
    	    	limpiarFormulario();
				comboBoxNickname.setSelectedIndex(-1);;
    	    }
        });
    }

    public void consultarAsociado() {
            	String nombreEdicion = listAsociados.getSelectedValue();
            	if (nombreEdicion != null) {
					if (lblLink.isVisible()) {
						try {
							String nombreEvento = controlEventos.getEdicion(nombreEdicion).getEvento();
							GUIConsultaDeEdicionDeEvento(nombreEvento, nombreEdicion);
						} catch (EdicionNoExiste error) {
							JOptionPane.showMessageDialog(
									this,
									error.getMessage(),
									"Consulta de Usuario",
									JOptionPane.ERROR_MESSAGE);
						}
					} else {
						String nickname = (String) comboBoxNickname.getSelectedItem();
						GUIConsultaDeRegistro(nickname, nombreEdicion);
					}
				}
    	
    }
    
    public void GUIConsultaDeEdicionDeEvento(String nombreEvento, String nombreEdicion) {
                try {
                    setIcon(true);
                } catch (PropertyVetoException e1) {
                    e1.printStackTrace();
                }
                this.consultaDeEdicionInternalFrame.seleccionarEdicion(nombreEvento, nombreEdicion);
                this.consultaDeEdicionInternalFrame.setVisible(true);
    }

    public void GUIConsultaDeRegistro(String nickname, String nombreEdicion) {
                try {
                    setIcon(true);
                } catch (PropertyVetoException e1) {
                    e1.printStackTrace();
                }
                this.consultaDeRegistroInternalFrame.seleccionarRegistro(nickname, nombreEdicion);
                this.consultaDeRegistroInternalFrame.setVisible(true);
    }
    
    private void limpiarFormulario() {
        textFieldEmail.setText("");
        textFieldNombre.setText("");
        textFieldApellido.setText("");
        textFieldFechaNacimiento.setText("");
        textFieldDescripcion.setText("");
        textFieldLink.setText("");
        textFieldInstitucion.setText("");
		lblAsociados.setText("");
		listAsociados.setVisible(true);

        lblEmail.setVisible(false);
        lblNombre.setVisible(false);
        textFieldEmail.setVisible(false);
        textFieldNombre.setVisible(false);
        lblApellido.setVisible(false);
        lblFechaNacimiento.setVisible(false);
        lblInstitucion.setVisible(false);
        lblDescripcion.setVisible(false);
        lblLink.setVisible(false);
        textFieldApellido.setVisible(false);
        textFieldDescripcion.setVisible(false);
        textFieldFechaNacimiento.setVisible(false);
        textFieldLink.setVisible(false);
        textFieldInstitucion.setVisible(false);
		lblAsociados.setVisible(false);
		listAsociados.setVisible(true);

        if (this.listAsociados.getModel() instanceof DefaultListModel)
            ((DefaultListModel<String>) this.listAsociados.getModel()).clear();

        this.btnConsultaAsociados.setEnabled(false);
        this.btnConsultaAsociados.setVisible(false);
    }

    public void cargarUsuarios() {
		List<String> usuarios = controlUsr.listarUsuarios();
		usuarios.add(0, "");
		comboBoxNickname.setModel(new DefaultComboBoxModel<String>((usuarios.toArray(new String[0]))));
    }
}