package presentacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.SwingConstants;

import logica.controladores.IControladorEventos;
import javax.swing.JTextArea;

@SuppressWarnings("serial")
public class ConsultaDeTipoDeRegistro extends JInternalFrame {
	private IControladorEventos controlEvt;
	
	private GridBagLayout gridBagLayout;
	
	private JComboBox<String> comboBoxEventos;
	private JComboBox<String> comboBoxEdiciones;
	private JComboBox<String> comboBoxTipoRegistros;
	
	
	//Labels Titulos
	private JLabel lblEventos;
	private JLabel lblEdiciones;
	private JLabel lblTipoRegistro;
	private JLabel lblSigla;
    private JLabel lblPais;
    private JLabel lblCupos;
    private JLabel lblFechaDeFin;
    private JLabel lblCosto;
    private JLabel lblDescripcion;
    private JLabel lblRegistros;
    private JLabel lblPatrocinios;
    private JLabel lblFechaDeAlta;
	
 // Labels valores
    private JLabel lblNombreSigla;
    private JLabel lblNombreCiudad;
    private JLabel lblNombrePais;
    private JTextArea lblValorCosto;
    private JTextArea lblValorCupos;
    private JLabel lblOrgNickname;
    private JLabel lblValorFechaDeAlta;
    private JTextArea lblTextDescripcion;

    private JList<String> listDescripcion;
    private JList<String> listRegistros;
    private JList<String> listPatrocinios;

    private JButton btnConsultaDePatrocinio;
    private JButton btnConsultaDeTipoDeRegistro;
    private JButton btnCancelar;
    
	public ConsultaDeTipoDeRegistro(IControladorEventos ICE) {
		controlEvt = ICE;
		

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Consulta de Tipo de Registro");
        setBounds(10, 40, 490, 660);

        gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 120, 120, 120, 120 };
        gridBagLayout.rowHeights = new int[] { 32, 30, 32, 32, 32, 32, 0, 32, 0, 32, 32, 32, 32, 32 };
        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0, 0.0 };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0 };
        getContentPane().setLayout(gridBagLayout);
        

        lblEventos = new JLabel("Eventos:");
        GridBagConstraints gbc_lblEventos = new GridBagConstraints();
        gbc_lblEventos.anchor = GridBagConstraints.EAST;
        gbc_lblEventos.insets = new Insets(10, 0, 5, 5);
        gbc_lblEventos.gridx = 0;
        gbc_lblEventos.gridy = 0;
        getContentPane().add(lblEventos, gbc_lblEventos);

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
                    //populateEdiciones(nomEvento);
                } else {
                    //clearForm(false, true);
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
                    String nomEdicion = (String) comboBoxEdiciones.getSelectedItem();
                    //populateForm(nomEdicion);
                } else {
                    //clearForm(false, false);
                }
            }
        });

        
        
        
        lblTipoRegistro = new JLabel("TipoDeRegistro");
        GridBagConstraints gbc_lblTipoRegistro = new GridBagConstraints();
        gbc_lblTipoRegistro.anchor = GridBagConstraints.EAST;
        gbc_lblTipoRegistro.insets = new Insets(0, 0, 5, 5);
        gbc_lblTipoRegistro.gridx = 0;
        gbc_lblTipoRegistro.gridy = 2;
        getContentPane().add(lblTipoRegistro, gbc_lblTipoRegistro);
        
        comboBoxTipoRegistros = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxTipoRegistros = new GridBagConstraints();
        gbc_comboBoxTipoRegistros.gridwidth = 3;
        gbc_comboBoxTipoRegistros.insets = new Insets(0, 0, 5, 10);
        gbc_comboBoxTipoRegistros.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxTipoRegistros.gridx = 1;
        gbc_comboBoxTipoRegistros.gridy = 2;
        getContentPane().add(comboBoxTipoRegistros, gbc_comboBoxTipoRegistros);
        comboBoxTipoRegistros.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboBoxTipoRegistros.getSelectedIndex() > 0) {
                    String tipoReg = (String) comboBoxTipoRegistros.getSelectedItem();
                    //populateForm(nomEdicion);
                } else {
                    //clearForm(false, false);
                }
            }
        });
        
               lblDescripcion = new JLabel("Descripcion:");
                GridBagConstraints gbc_lblDescricpcion = new GridBagConstraints();
                gbc_lblDescricpcion.anchor = GridBagConstraints.EAST;
                gbc_lblDescricpcion.insets = new Insets(0, 0, 5, 5);
                gbc_lblDescricpcion.gridx = 0;
                gbc_lblDescricpcion.gridy = 3;
                getContentPane().add(lblDescripcion, gbc_lblDescricpcion);
                
                lblTextDescripcion = new JTextArea();
                GridBagConstraints gbc_textDescripcion = new GridBagConstraints();
                gbc_textDescripcion.gridheight = 3;
                gbc_textDescripcion.insets = new Insets(0, 0, 5, 0);
                gbc_textDescripcion.fill = GridBagConstraints.BOTH;
                gbc_textDescripcion.gridwidth = 3;
                gbc_textDescripcion.gridx = 1;
                gbc_textDescripcion.gridy = 3;
                getContentPane().add(lblTextDescripcion, gbc_textDescripcion);
        
        
        
                
                        lblCosto = new JLabel("Costo:");
                        GridBagConstraints gbc_lblCosto = new GridBagConstraints();
                        gbc_lblCosto.anchor = GridBagConstraints.EAST;
                        gbc_lblCosto.insets = new Insets(0, 0, 5, 5);
                        gbc_lblCosto.gridx = 0;
                        gbc_lblCosto.gridy = 6;
                        getContentPane().add(lblCosto, gbc_lblCosto);
        
        lblValorCosto = new JTextArea();
        GridBagConstraints gbc_valorCosto = new GridBagConstraints();
        gbc_valorCosto.insets = new Insets(0, 0, 5, 5);
        gbc_valorCosto.fill = GridBagConstraints.BOTH;
        gbc_valorCosto.gridx = 1;
        gbc_valorCosto.gridy = 6;
        getContentPane().add(lblValorCosto, gbc_valorCosto);
        
        
        lblCupos = new JLabel("Cupos");
        GridBagConstraints gbc_lblCupos = new GridBagConstraints();
        gbc_lblCupos.anchor = GridBagConstraints.EAST;
        gbc_lblCupos.insets = new Insets(0, 0, 5, 5);
        gbc_lblCupos.gridx = 2;
        gbc_lblCupos.gridy = 6;
        getContentPane().add(lblCupos, gbc_lblCupos);
        
        lblValorCupos = new JTextArea();
        GridBagConstraints gbc_valorCupos = new GridBagConstraints();
        gbc_valorCupos.insets = new Insets(0, 0, 5, 0);
        gbc_valorCupos.fill = GridBagConstraints.BOTH;
        gbc_valorCupos.gridx = 3;
        gbc_valorCupos.gridy = 6;
        getContentPane().add(lblValorCupos, gbc_valorCupos);
        
        lblRegistros = new JLabel("Registros:");
        GridBagConstraints gbc_lblRegistros = new GridBagConstraints();
        gbc_lblRegistros.anchor = GridBagConstraints.EAST;
        gbc_lblRegistros.insets = new Insets(0, 0, 5, 5);
        gbc_lblRegistros.gridx = 0;
        gbc_lblRegistros.gridy = 7;
        getContentPane().add(lblRegistros, gbc_lblRegistros);
        
                listRegistros = new JList<String>();
                GridBagConstraints gbc_listRegisros = new GridBagConstraints();
                gbc_listRegisros.gridwidth = 3;
                gbc_listRegisros.insets = new Insets(0, 0, 5, 10);
                gbc_listRegisros.fill = GridBagConstraints.BOTH;
                gbc_listRegisros.gridx = 1;
                gbc_listRegisros.gridy = 7;
                getContentPane().add(listRegistros, gbc_listRegisros);
                listRegistros.setModel(new DefaultListModel<String>());
        
                lblPatrocinios = new JLabel("Patrocinios:");
                GridBagConstraints gbc_lblPatrocinios = new GridBagConstraints();
                gbc_lblPatrocinios.anchor = GridBagConstraints.EAST;
                gbc_lblPatrocinios.insets = new Insets(0, 0, 5, 5);
                gbc_lblPatrocinios.gridx = 0;
                gbc_lblPatrocinios.gridy = 9;
                getContentPane().add(lblPatrocinios, gbc_lblPatrocinios);
        
                listPatrocinios = new JList<String>();
                GridBagConstraints gbc_listPatrocinio = new GridBagConstraints();
                gbc_listPatrocinio.gridwidth = 3;
                gbc_listPatrocinio.insets = new Insets(0, 0, 5, 10);
                gbc_listPatrocinio.fill = GridBagConstraints.BOTH;
                gbc_listPatrocinio.gridx = 1;
                gbc_listPatrocinio.gridy = 9;
                getContentPane().add(listPatrocinios, gbc_listPatrocinio);
                listPatrocinios.setModel(new DefaultListModel<String>());
                
                listPatrocinios.addListSelectionListener(e -> {
                    if (!e.getValueIsAdjusting()) {
                    	boolean hasSelection = listPatrocinios.getSelectedValue() != null;
                        btnConsultaDePatrocinio.setEnabled(hasSelection);
                    }
                });
                

        btnConsultaDePatrocinio = new JButton("Consulta de Patrocinio");
        GridBagConstraints gbc_btnConsultaDePatrocinio = new GridBagConstraints();
        gbc_btnConsultaDePatrocinio.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnConsultaDePatrocinio.gridwidth = 3;
        gbc_btnConsultaDePatrocinio.insets = new Insets(5, 0, 5, 10);
        gbc_btnConsultaDePatrocinio.gridx = 1;
        gbc_btnConsultaDePatrocinio.gridy = 11;
        getContentPane().add(btnConsultaDePatrocinio, gbc_btnConsultaDePatrocinio);
        btnConsultaDePatrocinio.setEnabled(false);

        btnConsultaDeTipoDeRegistro = new JButton("Consulta de Tipo de Registro");
        GridBagConstraints gbc_btnConsultaDeTipo = new GridBagConstraints();
        gbc_btnConsultaDeTipo.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnConsultaDeTipo.gridwidth = 3;
        gbc_btnConsultaDeTipo.insets = new Insets(0, 0, 5, 10);
        gbc_btnConsultaDeTipo.gridx = 1;
        gbc_btnConsultaDeTipo.gridy = 12;
        getContentPane().add(btnConsultaDeTipoDeRegistro, gbc_btnConsultaDeTipo);
        btnConsultaDeTipoDeRegistro.setEnabled(false);

        btnCancelar = new JButton("Cancelar");
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnCancelar.gridwidth = 3;
        gbc_btnCancelar.insets = new Insets(0, 0, 10, 10);
        gbc_btnCancelar.gridx = 1;
        gbc_btnCancelar.gridy = 13;
        getContentPane().add(btnCancelar, gbc_btnCancelar);

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //clearForm(true, true);
                setVisible(false);
            }
        });
	}
}