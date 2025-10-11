package presentacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import excepciones.EdicionNoExiste;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;

@SuppressWarnings("serial")
public class ConsultaDeEdicionDeEvento extends JInternalFrame {

    private IControladorEventos controlEvt;
    private ConsultaDeTipoDeRegistro consultaTDR;

    private DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private GridBagLayout gridBagLayout;

    private JComboBox<String> comboBoxEventos;
    private JComboBox<String> comboBoxEdiciones;

    // Lables titulos
    private JLabel lblEventos;
    private JLabel lblSigla;
    private JLabel lblCiudad;
    private JLabel lblPais;
    private JLabel lblFechaDeInicio;
    private JLabel lblFechaDeFin;
    private JLabel lblOrganizador;
    private JLabel lblTiposDeRegistro;
    private JLabel lblRegistros;
    private JLabel lblPatrocinios;
    private JLabel lblEdiciones;
    private JLabel lblFechaDeAlta;

    // Labels valores
    private JLabel lblNombreSigla;
    private JLabel lblNombreCiudad;
    private JLabel lblNombrePais;
    private JLabel lblValorFechaDeInicio;
    private JLabel lblValorFechaDeFin;
    private JLabel lblOrgNickname;
    private JLabel lblValorFechaDeAlta;

    private JList<String> listTipoDeRegistro;
    private JList<String> listRegistros;
    private JList<String> listPatrocinios;

    private JButton btnConsultaDePatrocinio;
    private JButton btnConsultaDeTipoDeRegistro;
    private JButton btnCancelar;
    private JLabel lblEstado;
    private JLabel lblNombreEstado;

    public ConsultaDeEdicionDeEvento(IControladorEventos ice, ConsultaDeTipoDeRegistro consultaTDeR,
            ConsultaDePatrocinio consultaP) {
        controlEvt = ice;
        this.consultaTDR = consultaTDeR;

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setTitle("Consulta de Edicion de Evento");
        setBounds(10, 20, 490, 660);

        gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 120, 120, 120, 120 };
        gridBagLayout.rowHeights = new int[] { 32, 30, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32 };
        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0, 0.0 };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0 };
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
                    clearForm(false, true);
                    String nomEvento = (String) comboBoxEventos.getSelectedItem();
                    populateEdiciones(nomEvento);
                } else {
                    clearForm(false, true);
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
                    populateForm(nomEdicion);
                } else {
                    clearForm(false, false);
                }
            }
        });

        lblSigla = new JLabel("Sigla:");
        GridBagConstraints gbc_lblSigla = new GridBagConstraints();
        gbc_lblSigla.anchor = GridBagConstraints.EAST;
        gbc_lblSigla.insets = new Insets(0, 0, 5, 5);
        gbc_lblSigla.gridx = 0;
        gbc_lblSigla.gridy = 2;
        getContentPane().add(lblSigla, gbc_lblSigla);

        lblNombreSigla = new JLabel("");
        GridBagConstraints gbc_lblNombreSigla = new GridBagConstraints();
        gbc_lblNombreSigla.anchor = GridBagConstraints.WEST;
        gbc_lblNombreSigla.insets = new Insets(0, 0, 5, 5);
        gbc_lblNombreSigla.gridx = 1;
        gbc_lblNombreSigla.gridy = 2;
        getContentPane().add(lblNombreSigla, gbc_lblNombreSigla);
        
        lblEstado = new JLabel("Estado:");
        GridBagConstraints gbc_lblEstado = new GridBagConstraints();
        gbc_lblEstado.anchor = GridBagConstraints.EAST;
        gbc_lblEstado.insets = new Insets(0, 0, 5, 5);
        gbc_lblEstado.gridx = 2;
        gbc_lblEstado.gridy = 2;
        getContentPane().add(lblEstado, gbc_lblEstado);
        
        lblNombreEstado = new JLabel("");
        GridBagConstraints gbc_lblNombreEstado = new GridBagConstraints();
        gbc_lblNombreEstado.anchor = GridBagConstraints.WEST;
        gbc_lblNombreEstado.insets = new Insets(0, 0, 5, 0);
        gbc_lblNombreEstado.gridx = 3;
        gbc_lblNombreEstado.gridy = 2;
        getContentPane().add(lblNombreEstado, gbc_lblNombreEstado);

        lblCiudad = new JLabel("Ciudad:");
        GridBagConstraints gbc_lblCiudad = new GridBagConstraints();
        gbc_lblCiudad.anchor = GridBagConstraints.EAST;
        gbc_lblCiudad.insets = new Insets(0, 0, 5, 5);
        gbc_lblCiudad.gridx = 0;
        gbc_lblCiudad.gridy = 3;
        getContentPane().add(lblCiudad, gbc_lblCiudad);

        lblNombreCiudad = new JLabel("");
        GridBagConstraints gbc_lblNombreCiudad = new GridBagConstraints();
        gbc_lblNombreCiudad.anchor = GridBagConstraints.WEST;
        gbc_lblNombreCiudad.insets = new Insets(0, 0, 5, 5);
        gbc_lblNombreCiudad.gridx = 1;
        gbc_lblNombreCiudad.gridy = 3;
        getContentPane().add(lblNombreCiudad, gbc_lblNombreCiudad);

        lblPais = new JLabel("Pais:");
        GridBagConstraints gbc_lblPais = new GridBagConstraints();
        gbc_lblPais.anchor = GridBagConstraints.EAST;
        gbc_lblPais.insets = new Insets(0, 0, 5, 5);
        gbc_lblPais.gridx = 2;
        gbc_lblPais.gridy = 3;
        getContentPane().add(lblPais, gbc_lblPais);

        lblNombrePais = new JLabel("");
        GridBagConstraints gbc_lblNombrePais = new GridBagConstraints();
        gbc_lblNombrePais.anchor = GridBagConstraints.WEST;
        gbc_lblNombrePais.insets = new Insets(0, 0, 5, 0);
        gbc_lblNombrePais.gridx = 3;
        gbc_lblNombrePais.gridy = 3;
        getContentPane().add(lblNombrePais, gbc_lblNombrePais);

        lblFechaDeInicio = new JLabel("Fecha de Inicio:");
        GridBagConstraints gbc_lblFechaDeInicio = new GridBagConstraints();
        gbc_lblFechaDeInicio.anchor = GridBagConstraints.EAST;
        gbc_lblFechaDeInicio.insets = new Insets(0, 0, 5, 5);
        gbc_lblFechaDeInicio.gridx = 0;
        gbc_lblFechaDeInicio.gridy = 4;
        getContentPane().add(lblFechaDeInicio, gbc_lblFechaDeInicio);

        lblValorFechaDeInicio = new JLabel("");
        GridBagConstraints gbc_labelValorFechaDeInicio = new GridBagConstraints();
        gbc_labelValorFechaDeInicio.anchor = GridBagConstraints.WEST;
        gbc_labelValorFechaDeInicio.insets = new Insets(0, 0, 5, 5);
        gbc_labelValorFechaDeInicio.gridx = 1;
        gbc_labelValorFechaDeInicio.gridy = 4;
        getContentPane().add(lblValorFechaDeInicio, gbc_labelValorFechaDeInicio);

        lblFechaDeFin = new JLabel("Fecha de Fin:");
        GridBagConstraints gbc_lblFechaDeFin = new GridBagConstraints();
        gbc_lblFechaDeFin.anchor = GridBagConstraints.EAST;
        gbc_lblFechaDeFin.insets = new Insets(0, 0, 5, 5);
        gbc_lblFechaDeFin.gridx = 2;
        gbc_lblFechaDeFin.gridy = 4;
        getContentPane().add(lblFechaDeFin, gbc_lblFechaDeFin);

        lblValorFechaDeFin = new JLabel("");
        lblValorFechaDeFin.setHorizontalAlignment(SwingConstants.LEFT);
        GridBagConstraints gbc_lblValorFechaDeFin = new GridBagConstraints();
        gbc_lblValorFechaDeFin.anchor = GridBagConstraints.WEST;
        gbc_lblValorFechaDeFin.insets = new Insets(0, 0, 5, 0);
        gbc_lblValorFechaDeFin.gridx = 3;
        gbc_lblValorFechaDeFin.gridy = 4;
        getContentPane().add(lblValorFechaDeFin, gbc_lblValorFechaDeFin);

        lblOrganizador = new JLabel("Organizador:");
        GridBagConstraints gbc_lblOrganizador = new GridBagConstraints();
        gbc_lblOrganizador.anchor = GridBagConstraints.EAST;
        gbc_lblOrganizador.insets = new Insets(0, 0, 5, 5);
        gbc_lblOrganizador.gridx = 0;
        gbc_lblOrganizador.gridy = 5;
        getContentPane().add(lblOrganizador, gbc_lblOrganizador);

        lblOrgNickname = new JLabel("");
        GridBagConstraints gbc_lblOrgNickname = new GridBagConstraints();
        gbc_lblOrgNickname.anchor = GridBagConstraints.WEST;
        gbc_lblOrgNickname.insets = new Insets(0, 0, 5, 5);
        gbc_lblOrgNickname.gridx = 1;
        gbc_lblOrgNickname.gridy = 5;
        getContentPane().add(lblOrgNickname, gbc_lblOrgNickname);

        lblFechaDeAlta = new JLabel("Fecha de Alta:");
        GridBagConstraints gbc_lblFechaDeAlta = new GridBagConstraints();
        gbc_lblFechaDeAlta.anchor = GridBagConstraints.EAST;
        gbc_lblFechaDeAlta.insets = new Insets(0, 0, 5, 5);
        gbc_lblFechaDeAlta.gridx = 2;
        gbc_lblFechaDeAlta.gridy = 5;
        getContentPane().add(lblFechaDeAlta, gbc_lblFechaDeAlta);

        lblValorFechaDeAlta = new JLabel("");
        GridBagConstraints gbc_labelValorFechaAlta = new GridBagConstraints();
        gbc_labelValorFechaAlta.anchor = GridBagConstraints.WEST;
        gbc_labelValorFechaAlta.insets = new Insets(0, 0, 5, 0);
        gbc_labelValorFechaAlta.gridx = 3;
        gbc_labelValorFechaAlta.gridy = 5;
        getContentPane().add(lblValorFechaDeAlta, gbc_labelValorFechaAlta);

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

        lblTiposDeRegistro = new JLabel("Tipos de Registro:");
        GridBagConstraints gbc_lblTiposDeRegistro = new GridBagConstraints();
        gbc_lblTiposDeRegistro.anchor = GridBagConstraints.EAST;
        gbc_lblTiposDeRegistro.insets = new Insets(0, 0, 5, 5);
        gbc_lblTiposDeRegistro.gridx = 0;
        gbc_lblTiposDeRegistro.gridy = 6;
        getContentPane().add(lblTiposDeRegistro, gbc_lblTiposDeRegistro);

        listTipoDeRegistro = new JList<String>();
        GridBagConstraints gbc_listTipoDeRegistro = new GridBagConstraints();
        gbc_listTipoDeRegistro.gridwidth = 3;
        gbc_listTipoDeRegistro.insets = new Insets(0, 0, 5, 10);
        gbc_listTipoDeRegistro.fill = GridBagConstraints.BOTH;
        gbc_listTipoDeRegistro.gridx = 1;
        gbc_listTipoDeRegistro.gridy = 6;
        getContentPane().add(listTipoDeRegistro, gbc_listTipoDeRegistro);
        listTipoDeRegistro.setModel(new DefaultListModel<String>());

        listTipoDeRegistro.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                String selectedValue = listTipoDeRegistro.getSelectedValue();
                if (selectedValue != null)
                    btnConsultaDeTipoDeRegistro.setEnabled(true);
            }
        });

        lblPatrocinios = new JLabel("Patrocinios:");
        GridBagConstraints gbc_lblPatrocinios = new GridBagConstraints();
        gbc_lblPatrocinios.anchor = GridBagConstraints.EAST;
        gbc_lblPatrocinios.insets = new Insets(0, 0, 5, 5);
        gbc_lblPatrocinios.gridx = 0;
        gbc_lblPatrocinios.gridy = 8;
        getContentPane().add(lblPatrocinios, gbc_lblPatrocinios);

        listPatrocinios = new JList<String>();
        GridBagConstraints gbc_listPatrocinio = new GridBagConstraints();
        gbc_listPatrocinio.gridwidth = 3;
        gbc_listPatrocinio.insets = new Insets(0, 0, 5, 10);
        gbc_listPatrocinio.fill = GridBagConstraints.BOTH;
        gbc_listPatrocinio.gridx = 1;
        gbc_listPatrocinio.gridy = 8;
        getContentPane().add(listPatrocinios, gbc_listPatrocinio);
        listPatrocinios.setModel(new DefaultListModel<String>());

        listPatrocinios.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    String selectedValue = listPatrocinios.getSelectedValue();
                    if (selectedValue != null)
                        btnConsultaDePatrocinio.setEnabled(true);
                }
            }
        });

        btnConsultaDePatrocinio = new JButton("Consulta de Patrocinio");
        GridBagConstraints gbc_btnConsultaDePatrocinio = new GridBagConstraints();
        gbc_btnConsultaDePatrocinio.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnConsultaDePatrocinio.gridwidth = 3;
        gbc_btnConsultaDePatrocinio.insets = new Insets(5, 0, 5, 10);
        gbc_btnConsultaDePatrocinio.gridx = 1;
        gbc_btnConsultaDePatrocinio.gridy = 9;
        getContentPane().add(btnConsultaDePatrocinio, gbc_btnConsultaDePatrocinio);
        btnConsultaDePatrocinio.setEnabled(false);

        btnConsultaDePatrocinio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    setIcon(true);
                } catch (PropertyVetoException e1) {
                    e1.printStackTrace();
                }

                consultaP.setVisible(true);

                consultaP.realizarConsulta(
                        (String) comboBoxEventos.getSelectedItem(),
                        (String) comboBoxEdiciones.getSelectedItem(),
                        listPatrocinios.getSelectedValue());
            }
        });

        btnConsultaDeTipoDeRegistro = new JButton("Consulta de Tipo de Registro");
        GridBagConstraints gbc_btnConsultaDeTipo = new GridBagConstraints();
        gbc_btnConsultaDeTipo.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnConsultaDeTipo.gridwidth = 3;
        gbc_btnConsultaDeTipo.insets = new Insets(0, 0, 5, 10);
        gbc_btnConsultaDeTipo.gridx = 1;
        gbc_btnConsultaDeTipo.gridy = 10;
        getContentPane().add(btnConsultaDeTipoDeRegistro, gbc_btnConsultaDeTipo);
        btnConsultaDeTipoDeRegistro.setEnabled(false);

        btnConsultaDeTipoDeRegistro.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    setIcon(true);
                } catch (PropertyVetoException e1) {
                    e1.printStackTrace();
                }

                consultaTDR.setVisible(true);

                consultaTDR.realizarConsulta(
                        (String) comboBoxEventos.getSelectedItem(),
                        (String) comboBoxEdiciones.getSelectedItem(),
                        listTipoDeRegistro.getSelectedValue());
            }
        });

        btnCancelar = new JButton("Cancelar");
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnCancelar.gridwidth = 3;
        gbc_btnCancelar.insets = new Insets(0, 0, 10, 10);
        gbc_btnCancelar.gridx = 1;
        gbc_btnCancelar.gridy = 11;
        getContentPane().add(btnCancelar, gbc_btnCancelar);

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearForm(true, true);
                setVisible(false);
            }
        });

        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
                clearForm(true, true);
            }
        });
    }

    private void populateForm(String nomEdicion) {
        try {
            DTEdicion edicion = controlEvt.getEdicion(nomEdicion);

            this.lblNombreSigla.setText(edicion.getSigla());
            this.lblNombreCiudad.setText(edicion.getCiudad());
            this.lblNombrePais.setText(edicion.getPais());
            this.lblOrgNickname.setText(edicion.getOrganizador());
            this.lblNombreEstado.setText(edicion.getEstado());

            String fechaInicio = LocalDate
                    .parse(edicion.getFechaInicio())
                    .format(format);
            String fechaFin = LocalDate
                    .parse(edicion.getFechaFin())
                    .format(format);
            String fechaAlta = LocalDate
                    .parse(edicion.getFechaAlta())
                    .format(format);

            this.lblValorFechaDeInicio.setText(fechaInicio);
            this.lblValorFechaDeFin.setText(fechaFin);
            this.lblValorFechaDeAlta.setText(fechaAlta);

            DefaultListModel<String> model_tipos_reg = (DefaultListModel<String>) this.listTipoDeRegistro.getModel();
            model_tipos_reg.clear();
            for (String tipoRegistro : edicion.getTiposRegistro())
                model_tipos_reg.addElement(tipoRegistro);

            DefaultListModel<String> model_registros = (DefaultListModel<String>) this.listRegistros.getModel();
            model_registros.clear();
            for (String registro : edicion.getRegistros())
                model_registros.addElement(registro);

            DefaultListModel<String> model_patrocinios = (DefaultListModel<String>) this.listPatrocinios.getModel();
            model_patrocinios.clear();
            for (String patrocinio : edicion.getPatrocinios())
                model_patrocinios.addElement(patrocinio);
        } catch (EdicionNoExiste e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Alta de Edición de Evento",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /*
     * NOTE: La funcion asume que nombreEvento es el nombre de un Evento existente
     * en la plataforma.
     * Esto es dado que el nombreEvento es seleccionado desde el comboBoxEventos.
     */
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

            this.comboBoxEdiciones.setModel(new DefaultComboBoxModel<>(ediciones_str));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Alta de Edición de Evento",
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

        this.comboBoxEventos.setModel(new DefaultComboBoxModel<>(eventos_str));
    }

    private void clearForm(boolean clearEvt, boolean clearEdc) {
        if (clearEvt) {
            if (this.comboBoxEventos.getItemCount() > 0)
                this.comboBoxEventos.setSelectedIndex(0);
            this.comboBoxEventos.removeAllItems();
        }

        if (clearEvt || clearEdc) {
            if (this.comboBoxEdiciones.getItemCount() > 0)
                this.comboBoxEdiciones.setSelectedIndex(0);
            this.comboBoxEdiciones.removeAllItems();
        }

        this.lblNombreSigla.setText("");
        this.lblNombreCiudad.setText("");
        this.lblNombrePais.setText("");
        this.lblValorFechaDeAlta.setText("");
        this.lblValorFechaDeInicio.setText("");
        this.lblValorFechaDeFin.setText("");
        this.lblOrgNickname.setText("");

        if (this.listRegistros.getModel() instanceof DefaultListModel)
            ((DefaultListModel<String>) this.listRegistros.getModel()).clear();

        if (this.listPatrocinios.getModel() instanceof DefaultListModel)
            ((DefaultListModel<String>) this.listPatrocinios.getModel()).clear();

        if (this.listTipoDeRegistro.getModel() instanceof DefaultListModel)
            ((DefaultListModel<String>) this.listTipoDeRegistro.getModel()).clear();

        this.btnConsultaDePatrocinio.setEnabled(false);
        this.btnConsultaDeTipoDeRegistro.setEnabled(false);
    }

    public void seleccionarEdicion(String nombreEvento, String nombreEdicion) {
        clearForm(true, true);
        populateComboBoxes();
        this.comboBoxEventos.setSelectedItem(nombreEvento);
        this.comboBoxEdiciones.setSelectedItem(nombreEdicion);
    }
}
