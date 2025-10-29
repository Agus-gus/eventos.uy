package presentacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

import excepciones.EventoNoExiste;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTEvento;

@SuppressWarnings("serial")
public class ConsultaDeEvento extends JInternalFrame {
	private IControladorEventos controlEvt;
	private ConsultaDeEdicionDeEvento consultaEdicionFrame;
	
	private GridBagLayout gridBagLayout;
	private JTextField NomField;
	private JTextArea DescField;
	private JTextField FechaField;
	private JTextField SiglaField;
	private JTextArea CatsField;
	private JComboBox<String> comboBoxEventos;
	private JComboBox<String> EdicionescomboBox;
	private JButton EdicionesButton;
    
	public ConsultaDeEvento(IControladorEventos ICE, ConsultaDeEdicionDeEvento consultaEdicion) {
		controlEvt = ICE;
		consultaEdicionFrame = consultaEdicion;
		

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Consulta de Evento");
        setBounds(10, 40, 366, 467);

        gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 84, 226, 16 };
        gridBagLayout.rowHeights = new int[] { 5, 30, 25, 30, 30, 30, 30, 30, 30, 32, 32, 0, 32, 0 };
        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0 };
        gridBagLayout.rowWeights = new double[] { 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0 };
        getContentPane().setLayout(gridBagLayout);
        
        JLabel lblEvento = new JLabel("Evento:");
        lblEvento.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblEvento = new GridBagConstraints();
        gbc_lblEvento.anchor = GridBagConstraints.EAST;
        gbc_lblEvento.insets = new Insets(0, 0, 5, 5);
        gbc_lblEvento.gridx = 0;
        gbc_lblEvento.gridy = 1;
        getContentPane().add(lblEvento, gbc_lblEvento);
        
        comboBoxEventos = new JComboBox<String>();
        comboBoxEventos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String eventoSeleccionado = (String) comboBoxEventos.getSelectedItem();
                if (eventoSeleccionado != null && !eventoSeleccionado.equals("--- Seleccionar Evento ---")) {
                    cargarConsulta(eventoSeleccionado);
                } else {
                    // Limpiar campos cuando se selecciona la opción por defecto
                    limpiarCampos();
                }
            }
        });
        GridBagConstraints gbc_comboBoxEventos = new GridBagConstraints();
        gbc_comboBoxEventos.insets = new Insets(0, 0, 5, 5);
        gbc_comboBoxEventos.fill = GridBagConstraints.BOTH;
        gbc_comboBoxEventos.gridx = 1;
        gbc_comboBoxEventos.gridy = 1;
        getContentPane().add(comboBoxEventos, gbc_comboBoxEventos);
        
        JLabel NomLabel = new JLabel("Nombre:");
        NomLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_NomLabel = new GridBagConstraints();
        gbc_NomLabel.anchor = GridBagConstraints.EAST;
        gbc_NomLabel.insets = new Insets(0, 0, 5, 5);
        gbc_NomLabel.gridx = 0;
        gbc_NomLabel.gridy = 3;
        getContentPane().add(NomLabel, gbc_NomLabel);
        
        NomField = new JTextField();
        NomField.setEditable(false);
        NomField.setFocusable(false);
        GridBagConstraints gbc_nomField = new GridBagConstraints();
        gbc_nomField.insets = new Insets(0, 0, 5, 5);
        gbc_nomField.fill = GridBagConstraints.BOTH;
        gbc_nomField.gridx = 1;
        gbc_nomField.gridy = 3;
        getContentPane().add(NomField, gbc_nomField);
        NomField.setColumns(10);
        
        JLabel DescLabel = new JLabel("Descripción:");
        GridBagConstraints gbc_DescLabel = new GridBagConstraints();
        gbc_DescLabel.gridheight = 2;
        gbc_DescLabel.anchor = GridBagConstraints.EAST;
        gbc_DescLabel.insets = new Insets(0, 0, 5, 5);
        gbc_DescLabel.gridx = 0;
        gbc_DescLabel.gridy = 4;
        getContentPane().add(DescLabel, gbc_DescLabel);
        
        DescField = new JTextArea();
        DescField.setEditable(false);
        DescField.setFocusable(false);
        DescField.setLineWrap(true);
        DescField.setWrapStyleWord(true);
        GridBagConstraints gbc_descField = new GridBagConstraints();
        gbc_descField.gridheight = 2;
        gbc_descField.insets = new Insets(0, 0, 5, 5);
        gbc_descField.fill = GridBagConstraints.BOTH;
        gbc_descField.gridx = 1;
        gbc_descField.gridy = 4;
        getContentPane().add(DescField, gbc_descField);
        
        JLabel FechaLabel = new JLabel("Fecha de Alta:");
        FechaLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_FechaLabel = new GridBagConstraints();
        gbc_FechaLabel.anchor = GridBagConstraints.EAST;
        gbc_FechaLabel.insets = new Insets(0, 0, 5, 5);
        gbc_FechaLabel.gridx = 0;
        gbc_FechaLabel.gridy = 6;
        getContentPane().add(FechaLabel, gbc_FechaLabel);
        
        FechaField = new JTextField();
        FechaField.setEditable(false);
        FechaField.setFocusable(false);
        GridBagConstraints gbc_fechaField = new GridBagConstraints();
        gbc_fechaField.insets = new Insets(0, 0, 5, 5);
        gbc_fechaField.fill = GridBagConstraints.BOTH;
        gbc_fechaField.gridx = 1;
        gbc_fechaField.gridy = 6;
        getContentPane().add(FechaField, gbc_fechaField);
        FechaField.setColumns(10);
        
        JLabel SiglaLabel = new JLabel("Sigla");
        SiglaLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_SiglaLabel = new GridBagConstraints();
        gbc_SiglaLabel.anchor = GridBagConstraints.EAST;
        gbc_SiglaLabel.insets = new Insets(0, 0, 5, 5);
        gbc_SiglaLabel.gridx = 0;
        gbc_SiglaLabel.gridy = 7;
        getContentPane().add(SiglaLabel, gbc_SiglaLabel);
        
        SiglaField = new JTextField();
        SiglaField.setEditable(false);
        SiglaField.setFocusable(false);
        GridBagConstraints gbc_siglaField = new GridBagConstraints();
        gbc_siglaField.insets = new Insets(0, 0, 5, 5);
        gbc_siglaField.fill = GridBagConstraints.BOTH;
        gbc_siglaField.gridx = 1;
        gbc_siglaField.gridy = 7;
        getContentPane().add(SiglaField, gbc_siglaField);
        SiglaField.setColumns(10);
        
        JLabel CatsLabel = new JLabel("Categorías:");
        GridBagConstraints gbc_CatsLabel = new GridBagConstraints();
        gbc_CatsLabel.gridheight = 2;
        gbc_CatsLabel.anchor = GridBagConstraints.EAST;
        gbc_CatsLabel.insets = new Insets(0, 0, 5, 5);
        gbc_CatsLabel.gridx = 0;
        gbc_CatsLabel.gridy = 8;
        getContentPane().add(CatsLabel, gbc_CatsLabel);
        
        CatsField = new JTextArea();
        CatsField.setEditable(false);
        CatsField.setFocusable(false);
        CatsField.setLineWrap(true);
        CatsField.setWrapStyleWord(true);
        GridBagConstraints gbc_catsField = new GridBagConstraints();
        gbc_catsField.gridheight = 2;
        gbc_catsField.insets = new Insets(0, 0, 5, 5);
        gbc_catsField.fill = GridBagConstraints.BOTH;
        gbc_catsField.gridx = 1;
        gbc_catsField.gridy = 8;
        getContentPane().add(CatsField, gbc_catsField);
        
        JLabel EdicionesLabel = new JLabel("Ediciones:");
        EdicionesLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_EdicionesLabel = new GridBagConstraints();
        gbc_EdicionesLabel.anchor = GridBagConstraints.EAST;
        gbc_EdicionesLabel.insets = new Insets(0, 0, 5, 5);
        gbc_EdicionesLabel.gridx = 0;
        gbc_EdicionesLabel.gridy = 10;
        getContentPane().add(EdicionesLabel, gbc_EdicionesLabel);
        
        EdicionescomboBox = new JComboBox<String>();
        EdicionescomboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String edicionSeleccionada = (String) EdicionescomboBox.getSelectedItem();
                if (edicionSeleccionada != null && !edicionSeleccionada.equals("--- Seleccionar Edición ---")) {
                    EdicionesButton.setEnabled(true); // Activar botón cuando se selecciona una edición
                } else {
                    EdicionesButton.setEnabled(false); // Desactivar botón cuando se selecciona la opción por defecto
                }
            }
        });
        GridBagConstraints gbc_EdicionescomboBox = new GridBagConstraints();
        gbc_EdicionescomboBox.insets = new Insets(0, 0, 5, 5);
        gbc_EdicionescomboBox.fill = GridBagConstraints.BOTH;
        gbc_EdicionescomboBox.gridx = 1;
        gbc_EdicionescomboBox.gridy = 10;
        getContentPane().add(EdicionescomboBox, gbc_EdicionescomboBox);
        
        EdicionesButton = new JButton("Consultar Edición");
        EdicionesButton.setEnabled(false); // Inicialmente desactivado
        EdicionesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	try {
					setIcon(true);
				} catch (PropertyVetoException e1) {}
                abrirConsultaEdicion();
            }
        });
        GridBagConstraints gbc_EdicionesButton = new GridBagConstraints();
        gbc_EdicionesButton.fill = GridBagConstraints.BOTH;
        gbc_EdicionesButton.insets = new Insets(0, 0, 5, 5);
        gbc_EdicionesButton.gridx = 1;
        gbc_EdicionesButton.gridy = 12;
        getContentPane().add(EdicionesButton, gbc_EdicionesButton);
        
        // Agregar listener para limpiar campos al cerrar la ventana
        this.addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(InternalFrameEvent e) {
                limpiarCampos();
                // Resetear combobox a la opción por defecto
                comboBoxEventos.setSelectedIndex(0);
            }
            
            @Override
            public void internalFrameClosed(InternalFrameEvent e) {
                limpiarCampos();
                // Resetear combobox a la opción por defecto
                comboBoxEventos.setSelectedIndex(0);
            }
        });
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

        this.comboBoxEventos.setModel(new DefaultComboBoxModel<>(eventos_str));
    }
	
	 
    private void cargarConsulta(String nombreEvento) {
        try {
            DTEvento evento = this.controlEvt.getEvento(nombreEvento);
            
                NomField.setText(evento.getNombre());
                DescField.setText(evento.getDescripcion());
                
                // Convertir LocalDate a String con formato legible
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                FechaField.setText(evento.getFechaAlta().format(formatter));
                
                SiglaField.setText(evento.getSigla());
                
                // Convertir List<String> a String separado por comas
                List<String> categorias = evento.getCategorias();
                if (categorias != null && !categorias.isEmpty()) {
                    String categoriasStr = String.join(", ", categorias);
                    CatsField.setText(categoriasStr);
                } else {
                    CatsField.setText("Sin categorías");
                }
                
                // Cargar ediciones en el ComboBox de ediciones
                List<String> ediciones = evento.getEdiciones();
                String[] ediciones_str;
                if (ediciones != null && ediciones.size() != 0) {
                    ediciones_str = new String[ediciones.size() + 1];
                    ediciones_str[0] = "--- Seleccionar Edición ---";
                    System.arraycopy(ediciones.toArray(new String[0]), 0, ediciones_str, 1, ediciones.size());
                } else {
                    ediciones_str = new String[1];
                    ediciones_str[0] = "";
                }
                EdicionescomboBox.setModel(new DefaultComboBoxModel<>(ediciones_str));
        } catch (EventoNoExiste e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Evento no encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Limpia todos los campos de texto de la interfaz
     */
    private void limpiarCampos() {
        NomField.setText("");
        DescField.setText("");
        FechaField.setText("");
        SiglaField.setText("");
        CatsField.setText("");
        // Resetear ComboBox de ediciones a la opción por defecto
        if (EdicionescomboBox.getItemCount() > 0) {
            EdicionescomboBox.setSelectedIndex(0);
        }
        EdicionesButton.setEnabled(false); // Desactivar botón al limpiar campos
    }
    
    /**
     * Abre la ventana de consulta de edición de evento con el evento y edición ya seleccionados
     */
    private void abrirConsultaEdicion() {
        String eventoSeleccionado = (String) comboBoxEventos.getSelectedItem();
        String edicionSeleccionada = (String) EdicionescomboBox.getSelectedItem();
        
        if (eventoSeleccionado != null && !eventoSeleccionado.equals("--- Seleccionar Evento ---") &&
            edicionSeleccionada != null && !edicionSeleccionada.equals("--- Seleccionar Edición ---")) {
            
            // Hacer visible la ventana de consulta de edición
            consultaEdicionFrame.setVisible(true);
            
            // Establecer las selecciones en la otra ventana
            consultaEdicionFrame.seleccionarEdicion(eventoSeleccionado, edicionSeleccionada);
        }
    }
    
}