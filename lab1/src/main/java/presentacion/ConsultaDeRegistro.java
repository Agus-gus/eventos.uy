package presentacion;

import java.awt.GridBagLayout;

import javax.swing.JFrame;
import javax.swing.JInternalFrame;


import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTRegistro;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;

@SuppressWarnings("serial")
public class ConsultaDeRegistro extends JInternalFrame {
	private IControladorUsuarios controlUsr;
	
	private GridBagLayout gridBagLayout;

    private JComboBox<String> comboBoxAsistentes;
    private JComboBox<String> comboBoxRegistros;

    //label titulos
    private JLabel lblAsistentes;
    private JLabel lblRegistros;
    private JLabel lblFechaAlta;
    private JLabel lblCosto;
    private JLabel lblPatrocinador;
    private JLabel lblCodigo;
    private JLabel lblTipoRegistro;

    //label valores

    private JLabel lblValorFechaAlta;
    private JLabel lblValorCosto;
    private JLabel lblValorPatrocinador;
    private JLabel lblValorCodigo;
    private JLabel lblValorTipoRegistro;

    private JButton btnCancelar;

	public ConsultaDeRegistro(IControladorUsuarios ICU) {
		this.controlUsr = ICU;


		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Consulta de Registro");
        setBounds(10, 40, 585, 381);

        gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 120, 120, 120, 120 };
        gridBagLayout.rowHeights = new int[] { 32, 32, 32, 32, 32, 32, 32, 32, 32};
        gridBagLayout.columnWeights = new double[] { 1.0, 1.0, 1.0, 1.0 };
        gridBagLayout.rowWeights = new double[] {1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0};
        getContentPane().setLayout(gridBagLayout);

        lblAsistentes = new JLabel("Asistente:");
        GridBagConstraints gbc_lblAsistentes = new GridBagConstraints();
        gbc_lblAsistentes.anchor = GridBagConstraints.EAST;
        gbc_lblAsistentes.insets = new Insets(0, 0, 5, 5);
        gbc_lblAsistentes.gridx = 0;
        gbc_lblAsistentes.gridy = 1;
        getContentPane().add(lblAsistentes, gbc_lblAsistentes);

        comboBoxAsistentes = new JComboBox<String>();
        GridBagConstraints gbc_comboBox = new GridBagConstraints();
        gbc_comboBox.gridwidth = 3;
        gbc_comboBox.insets = new Insets(0, 0, 5, 5);
        gbc_comboBox.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBox.gridx = 1;
        gbc_comboBox.gridy = 1;
        getContentPane().add(comboBoxAsistentes, gbc_comboBox);

        comboBoxAsistentes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(comboBoxAsistentes.getSelectedIndex() > 0){
                    String nickAsistente = (String) comboBoxAsistentes.getSelectedItem();
                    populateRegistros(nickAsistente);
                } else{
                    clearCombos(false, true);
                }
                clearForm();
            }
        });
        
        lblRegistros = new JLabel("Registro:");
        GridBagConstraints gbc_lblRegistros = new GridBagConstraints();
        gbc_lblRegistros.anchor = GridBagConstraints.EAST;
        gbc_lblRegistros.insets = new Insets(0, 0, 5, 5);
        gbc_lblRegistros.gridx = 0;
        gbc_lblRegistros.gridy = 2;
        getContentPane().add(lblRegistros, gbc_lblRegistros);
        
        comboBoxRegistros = new JComboBox<String>();
        GridBagConstraints gbc_comboBox_1 = new GridBagConstraints();
        gbc_comboBox_1.gridwidth = 3;
        gbc_comboBox_1.insets = new Insets(0, 0, 5, 5);
        gbc_comboBox_1.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBox_1.gridx = 1;
        gbc_comboBox_1.gridy = 2;
        getContentPane().add(comboBoxRegistros, gbc_comboBox_1);

        comboBoxRegistros.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(comboBoxRegistros.getSelectedIndex() > 0){
                    String registro = (String) comboBoxRegistros.getSelectedItem();
                    String asistente = (String) comboBoxAsistentes.getSelectedItem();
                    populateForm(asistente, registro);
                } else{
                    clearForm();
                }
            }

        });

        lblFechaAlta = new JLabel("Fecha de Alta:");
        GridBagConstraints gbc_lblFechaAlta = new GridBagConstraints();
        gbc_lblFechaAlta.anchor = GridBagConstraints.EAST;
        gbc_lblFechaAlta.insets = new Insets(0, 0, 5, 5);
        gbc_lblFechaAlta.gridx = 0;
        gbc_lblFechaAlta.gridy = 4;
        getContentPane().add(lblFechaAlta, gbc_lblFechaAlta);
        
                lblValorFechaAlta = new JLabel("");
                GridBagConstraints gbc_lblValorFechaAlta = new GridBagConstraints();
                gbc_lblValorFechaAlta.anchor = GridBagConstraints.WEST;
                gbc_lblValorFechaAlta.insets = new Insets(0, 0, 5, 5);
                gbc_lblValorFechaAlta.gridx = 1;
                gbc_lblValorFechaAlta.gridy = 4;
                getContentPane().add(lblValorFechaAlta, gbc_lblValorFechaAlta);

        lblCosto = new JLabel("Costo:");
        GridBagConstraints gbc_lblCosto = new GridBagConstraints();
        gbc_lblCosto.anchor = GridBagConstraints.EAST;
        gbc_lblCosto.insets = new Insets(0, 0, 5, 5);
        gbc_lblCosto.gridx = 0;
        gbc_lblCosto.gridy = 5;
        getContentPane().add(lblCosto, gbc_lblCosto);
        
                lblValorCosto = new JLabel("");
                GridBagConstraints gbc_lblValorCosto = new GridBagConstraints();
                gbc_lblValorCosto.anchor = GridBagConstraints.WEST;
                gbc_lblValorCosto.insets = new Insets(0, 0, 5, 0);
                gbc_lblValorCosto.gridx = 1;
                gbc_lblValorCosto.gridy = 5;
                getContentPane().add(lblValorCosto, gbc_lblValorCosto);


        lblPatrocinador = new JLabel("Patrocinador:");
        GridBagConstraints gbc_lblPatrocinador = new GridBagConstraints();
        gbc_lblPatrocinador.anchor = GridBagConstraints.EAST;
        gbc_lblPatrocinador.insets = new Insets(0, 0, 5, 5);
        gbc_lblPatrocinador.gridx = 0;
        gbc_lblPatrocinador.gridy = 6;
        getContentPane().add(lblPatrocinador, gbc_lblPatrocinador);
        
                lblValorPatrocinador = new JLabel("");
                GridBagConstraints gbc_lblValorPatrocinador = new GridBagConstraints();
                gbc_lblValorPatrocinador.anchor = GridBagConstraints.WEST;
                gbc_lblValorPatrocinador.gridwidth = 2;
                gbc_lblValorPatrocinador.insets = new Insets(0, 0, 5, 0);
                gbc_lblValorPatrocinador.gridx = 1;
                gbc_lblValorPatrocinador.gridy = 6;
                getContentPane().add(lblValorPatrocinador, gbc_lblValorPatrocinador);

        lblCodigo = new JLabel("Código:");
        GridBagConstraints gbc_lblCodigo = new GridBagConstraints();
        gbc_lblCodigo.anchor = GridBagConstraints.EAST;
        gbc_lblCodigo.insets = new Insets(0, 0, 5, 5);
        gbc_lblCodigo.gridx = 0;
        gbc_lblCodigo.gridy = 7;
        getContentPane().add(lblCodigo, gbc_lblCodigo);
        
                lblValorCodigo = new JLabel("");
                GridBagConstraints gbc_lblValorCodigo = new GridBagConstraints();
                gbc_lblValorCodigo.gridwidth = 2;
                gbc_lblValorCodigo.anchor = GridBagConstraints.WEST;
                gbc_lblValorCodigo.insets = new Insets(0, 0, 5, 0);
                gbc_lblValorCodigo.gridx = 1;
                gbc_lblValorCodigo.gridy = 7;
                getContentPane().add(lblValorCodigo, gbc_lblValorCodigo);
                        
                                lblTipoRegistro = new JLabel("Tipo de Registro:");
                                GridBagConstraints gbc_lblTipoRegistro = new GridBagConstraints();
                                gbc_lblTipoRegistro.anchor = GridBagConstraints.EAST;
                                gbc_lblTipoRegistro.insets = new Insets(0, 0, 5, 5);
                                gbc_lblTipoRegistro.gridx = 0;
                                gbc_lblTipoRegistro.gridy = 8;
                                getContentPane().add(lblTipoRegistro, gbc_lblTipoRegistro);
                
                        lblValorTipoRegistro = new JLabel("");
                        GridBagConstraints gbc_lblValorTipoRegistro = new GridBagConstraints();
                        gbc_lblValorTipoRegistro.anchor = GridBagConstraints.WEST;
                        gbc_lblValorTipoRegistro.insets = new Insets(0, 0, 5, 0);
                        gbc_lblValorTipoRegistro.gridx = 1;
                        gbc_lblValorTipoRegistro.gridy = 8;
                        getContentPane().add(lblValorTipoRegistro, gbc_lblValorTipoRegistro);
                        
                        btnCancelar = new JButton("Cancelar");
                        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
                        gbc_btnCancelar.fill = GridBagConstraints.HORIZONTAL;
                        gbc_btnCancelar.gridwidth = 3;
                        gbc_btnCancelar.insets = new Insets(0, 0, 10, 10);
                        gbc_btnCancelar.gridx = 1;
                        gbc_btnCancelar.gridy = 10;
                        getContentPane().add(btnCancelar, gbc_btnCancelar);

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearCombos(true, true);
                clearForm();
                setVisible(false);
            }
        });
           

	}

    // funciones auxiliares

    public void populateAsistentes (){
    	clearCombos(true, true);
    	clearForm();
        List<String> asistentes = this.controlUsr.listarAsistentes();
        String[] asistentes_str;
        if (asistentes != null && asistentes.size() != 0) {
            asistentes_str = new String[asistentes.size() + 1];
            asistentes_str[0] = "--- Seleccionar Asistente ---";
            System.arraycopy(asistentes.toArray(new String[0]), 0, asistentes_str, 1, asistentes.size());
        } else {
            asistentes_str = new String[1];
            asistentes_str[0] = "--- Seleccionar Asistente ---";
        }
        
        comboBoxAsistentes.setModel(new DefaultComboBoxModel<String>(asistentes_str));
        
    }


    private void populateRegistros(String nickAsistente) {
        List<String> registros = this.controlUsr.listarRegistrosDe(nickAsistente);
        String[] registros_str;
        if (registros != null && registros.size() != 0) {
            registros_str = new String[registros.size() + 1];
            registros_str[0] = "--- Seleccionar Registro ---";
            System.arraycopy(registros.toArray(new String[0]), 0, registros_str, 1, registros.size());
        } else {
            registros_str = new String[1];
            registros_str[0] = "--- Seleccionar Registro ---";
        }
       
        comboBoxRegistros.setModel(new DefaultComboBoxModel<String>(registros_str));
    }

    private void populateForm(String nickAsistente, String registro) {
        try{
            DTRegistro reg = this.controlUsr.getRegistro(nickAsistente, registro);
            lblValorFechaAlta.setText(reg.getFechaReg().toString());
            lblValorCosto.setText(String.valueOf(reg.getCosto()));
            if(reg.getNombreInstitucion() != null){
                lblValorPatrocinador.setText(reg.getNombreInstitucion());
                lblValorCodigo.setText(reg.getCodigo());
            } else {
                lblValorPatrocinador.setText("No se utilizó ningun patrocinio para este registro");
                lblValorCodigo.setText("No se utilizó ningun patrocinio para este registro");
            }
            lblValorTipoRegistro.setText(reg.getTipoRegistro());
        } catch(Exception e){
            JOptionPane.showMessageDialog(
					this,
					e.getMessage(),
					"Error",
					JOptionPane.ERROR_MESSAGE);
        }
        
    }

    private void clearCombos(boolean clearAsistentes, boolean clearRegistros) {
        if (clearAsistentes) {
            if(comboBoxAsistentes.getItemCount() > 0){
                comboBoxAsistentes.setSelectedIndex(0);
                comboBoxAsistentes.removeAllItems();
            }
            
        }
        if (clearRegistros || clearAsistentes) {
            if(comboBoxRegistros.getItemCount() > 0){
                comboBoxRegistros.setSelectedIndex(0);
                comboBoxRegistros.removeAllItems();
            }
        }
    }
    
    private void clearForm() {
    	lblValorCodigo.setText("");
        lblValorFechaAlta.setText("");
        lblValorCosto.setText("");
        lblValorPatrocinador.setText("");
        lblValorTipoRegistro.setText("");
    }

    public void seleccionarRegistro(String nickname, String nombreEdicion) {
    	clearCombos(true, true);
    	clearForm();
    	populateAsistentes();
    	this.comboBoxAsistentes.setSelectedItem(nickname);
    	this.comboBoxRegistros.setSelectedItem(nombreEdicion);
    }

}
