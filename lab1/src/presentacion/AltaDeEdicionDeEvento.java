package presentacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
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

import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTEdicion;

@SuppressWarnings("serial")
public class AltaDeEdicionDeEvento extends JInternalFrame {

    private IControladorEventos controlEvt;
    private IControladorUsuarios controlUsr;

    private GridBagLayout gridBagLayout;

    private JTextField textFieldNombre;
    private JTextField textFieldSigla;
    private JTextField textFieldPais;
    private JTextField textFieldCiudad;

    private JLabel lblEventos;
    private JLabel lblOrganizadores;
    private JLabel lblSigla;
    private JLabel lblNombre;
    private JLabel lblPais;
    private JLabel lblCiudad;
    private JLabel lblInicio;
    private JLabel lblFin;
    private JLabel lblAlta;

    private JComboBox<String> comboBoxEventos;
    private JComboBox<String> comboBoxOrganizadores;

    private SpinnerDateModel modelInicio;
    private SpinnerDateModel modelFin;
    private SpinnerDateModel modelAlta;

    private JSpinner spinnerInicio;
    private JSpinner spinnerFin;
    private JSpinner spinnerAlta;

    private JButton btnAceptar;
    private JButton btnCancelar;

    public AltaDeEdicionDeEvento(IControladorUsuarios icu, IControladorEventos ice) {
        controlUsr = icu;
        controlEvt = ice;

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Alta de Edicion de Evento");
        setBounds(10, 40, 390, 387);

        gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 113, 119, 119, 0, 0 };
        gridBagLayout.rowHeights = new int[] { 30, 30, 33, 32, 30, 30, 30, 30, 30, 0, 0, 0 };
        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0, 0.0, Double.MIN_VALUE };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                Double.MIN_VALUE };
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
        gbc_comboBoxEventos.gridwidth = 2;
        gbc_comboBoxEventos.insets = new Insets(10, 0, 5, 5);
        gbc_comboBoxEventos.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxEventos.gridx = 1;
        gbc_comboBoxEventos.gridy = 0;
        getContentPane().add(comboBoxEventos, gbc_comboBoxEventos);

        lblOrganizadores = new JLabel("Organizadores:");
        GridBagConstraints gbc_lblOrganizadores = new GridBagConstraints();
        gbc_lblOrganizadores.anchor = GridBagConstraints.EAST;
        gbc_lblOrganizadores.insets = new Insets(0, 0, 5, 5);
        gbc_lblOrganizadores.gridx = 0;
        gbc_lblOrganizadores.gridy = 1;
        getContentPane().add(lblOrganizadores, gbc_lblOrganizadores);

        comboBoxOrganizadores = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxOrganizadores = new GridBagConstraints();
        gbc_comboBoxOrganizadores.gridwidth = 2;
        gbc_comboBoxOrganizadores.insets = new Insets(0, 0, 5, 5);
        gbc_comboBoxOrganizadores.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxOrganizadores.gridx = 1;
        gbc_comboBoxOrganizadores.gridy = 1;
        getContentPane().add(comboBoxOrganizadores, gbc_comboBoxOrganizadores);

        lblNombre = new JLabel("Nombre:");
        GridBagConstraints gbc_lblNombre = new GridBagConstraints();
        gbc_lblNombre.anchor = GridBagConstraints.EAST;
        gbc_lblNombre.insets = new Insets(0, 0, 5, 5);
        gbc_lblNombre.gridx = 0;
        gbc_lblNombre.gridy = 2;
        getContentPane().add(lblNombre, gbc_lblNombre);

        textFieldNombre = new JTextField();
        GridBagConstraints gbc_textFieldNombre = new GridBagConstraints();
        gbc_textFieldNombre.gridwidth = 2;
        gbc_textFieldNombre.insets = new Insets(0, 0, 5, 5);
        gbc_textFieldNombre.fill = GridBagConstraints.HORIZONTAL;
        gbc_textFieldNombre.gridx = 1;
        gbc_textFieldNombre.gridy = 2;
        getContentPane().add(textFieldNombre, gbc_textFieldNombre);
        textFieldNombre.setColumns(10);

        lblSigla = new JLabel("Sigla:");
        GridBagConstraints gbc_lblSigla = new GridBagConstraints();
        gbc_lblSigla.anchor = GridBagConstraints.EAST;
        gbc_lblSigla.insets = new Insets(0, 0, 5, 5);
        gbc_lblSigla.gridx = 0;
        gbc_lblSigla.gridy = 3;
        getContentPane().add(lblSigla, gbc_lblSigla);

        textFieldSigla = new JTextField();
        textFieldSigla.setColumns(10);
        GridBagConstraints gbc_textFieldSigla = new GridBagConstraints();
        gbc_textFieldSigla.gridwidth = 2;
        gbc_textFieldSigla.insets = new Insets(0, 0, 5, 5);
        gbc_textFieldSigla.fill = GridBagConstraints.HORIZONTAL;
        gbc_textFieldSigla.gridx = 1;
        gbc_textFieldSigla.gridy = 3;
        getContentPane().add(textFieldSigla, gbc_textFieldSigla);

        lblPais = new JLabel("Pais:");
        lblPais.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblPais = new GridBagConstraints();
        gbc_lblPais.anchor = GridBagConstraints.EAST;
        gbc_lblPais.insets = new Insets(0, 0, 5, 5);
        gbc_lblPais.gridx = 0;
        gbc_lblPais.gridy = 4;
        getContentPane().add(lblPais, gbc_lblPais);

        textFieldPais = new JTextField();
        textFieldPais.setColumns(10);
        GridBagConstraints gbc_textFieldPais = new GridBagConstraints();
        gbc_textFieldPais.gridwidth = 2;
        gbc_textFieldPais.insets = new Insets(0, 0, 5, 5);
        gbc_textFieldPais.fill = GridBagConstraints.HORIZONTAL;
        gbc_textFieldPais.gridx = 1;
        gbc_textFieldPais.gridy = 4;
        getContentPane().add(textFieldPais, gbc_textFieldPais);

        lblCiudad = new JLabel("Ciudad:");
        GridBagConstraints gbc_lblCiudad = new GridBagConstraints();
        gbc_lblCiudad.anchor = GridBagConstraints.EAST;
        gbc_lblCiudad.insets = new Insets(0, 0, 5, 5);
        gbc_lblCiudad.gridx = 0;
        gbc_lblCiudad.gridy = 5;
        getContentPane().add(lblCiudad, gbc_lblCiudad);

        textFieldCiudad = new JTextField();
        GridBagConstraints gbc_textFieldCiudad = new GridBagConstraints();
        gbc_textFieldCiudad.gridwidth = 2;
        gbc_textFieldCiudad.insets = new Insets(0, 0, 5, 5);
        gbc_textFieldCiudad.fill = GridBagConstraints.HORIZONTAL;
        gbc_textFieldCiudad.gridx = 1;
        gbc_textFieldCiudad.gridy = 5;
        getContentPane().add(textFieldCiudad, gbc_textFieldCiudad);
        textFieldCiudad.setColumns(10);

        lblInicio = new JLabel("Fecha de Inicio:");
        GridBagConstraints gbc_lblInicio = new GridBagConstraints();
        gbc_lblInicio.anchor = GridBagConstraints.EAST;
        gbc_lblInicio.insets = new Insets(0, 0, 5, 5);
        gbc_lblInicio.gridx = 0;
        gbc_lblInicio.gridy = 6;
        getContentPane().add(lblInicio, gbc_lblInicio);

        modelInicio = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);

        spinnerInicio = new JSpinner(modelInicio);
        JSpinner.DateEditor de_spinnerInicio = new JSpinner.DateEditor(spinnerInicio, "dd/MM/yyyy");
        spinnerInicio.setEditor(de_spinnerInicio);

        GridBagConstraints gbc_spinnerInicio = new GridBagConstraints();
        gbc_spinnerInicio.fill = GridBagConstraints.HORIZONTAL;
        gbc_spinnerInicio.anchor = GridBagConstraints.WEST;
        gbc_spinnerInicio.insets = new Insets(0, 0, 5, 5);
        gbc_spinnerInicio.gridx = 1;
        gbc_spinnerInicio.gridy = 6;
        getContentPane().add(spinnerInicio, gbc_spinnerInicio);

        spinnerInicio.setValue(Date.from(
                LocalDate.of(2000, 1, 1)
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()));

        lblFin = new JLabel("Fecha de Fin:");
        lblFin.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblFin = new GridBagConstraints();
        gbc_lblFin.anchor = GridBagConstraints.EAST;
        gbc_lblFin.insets = new Insets(0, 0, 5, 5);
        gbc_lblFin.gridx = 0;
        gbc_lblFin.gridy = 7;
        getContentPane().add(lblFin, gbc_lblFin);

        modelFin = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);

        spinnerFin = new JSpinner(modelFin);
        JSpinner.DateEditor de_spinnerFin = new JSpinner.DateEditor(spinnerFin, "dd/MM/yyyy");
        spinnerFin.setEditor(de_spinnerFin);

        GridBagConstraints gbc_spinnerFin = new GridBagConstraints();
        gbc_spinnerFin.fill = GridBagConstraints.HORIZONTAL;
        gbc_spinnerFin.anchor = GridBagConstraints.WEST;
        gbc_spinnerFin.insets = new Insets(0, 0, 5, 5);
        gbc_spinnerFin.gridx = 1;
        gbc_spinnerFin.gridy = 7;
        getContentPane().add(spinnerFin, gbc_spinnerFin);

        lblAlta = new JLabel("Fecha de Alta:");
        lblAlta.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblAlta = new GridBagConstraints();
        gbc_lblAlta.anchor = GridBagConstraints.EAST;
        gbc_lblAlta.insets = new Insets(0, 0, 5, 5);
        gbc_lblAlta.gridx = 0;
        gbc_lblAlta.gridy = 8;

        getContentPane().add(lblAlta, gbc_lblAlta);
        gbc_spinnerFin.insets = new Insets(0, 0, 5, 5);
        gbc_spinnerFin.gridx = 1;
        gbc_spinnerFin.gridy = 8;

        spinnerFin.setValue(Date.from(
                LocalDate.of(2000, 1, 1)
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()));

        modelAlta = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);

        spinnerAlta = new JSpinner(modelAlta);
        JSpinner.DateEditor de_spinnerAlta = new JSpinner.DateEditor(spinnerAlta, "dd/MM/yyyy");
        spinnerAlta.setEditor(de_spinnerAlta);

        GridBagConstraints gbc_spinnerAlta = new GridBagConstraints();
        gbc_spinnerAlta.fill = GridBagConstraints.HORIZONTAL;
        gbc_spinnerAlta.anchor = GridBagConstraints.WEST;
        gbc_spinnerAlta.insets = new Insets(0, 0, 5, 5);
        gbc_spinnerAlta.gridx = 1;
        gbc_spinnerAlta.gridy = 8;
        getContentPane().add(spinnerAlta, gbc_spinnerAlta);

        spinnerAlta.setValue(Date.from(
                LocalDate.of(2000, 1, 1)
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()));

        btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                cmdAltaDeEdicionDeEventoActionPerformed(arg0);
            }
        });
        GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
        gbc_btnAceptar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnAceptar.insets = new Insets(0, 0, 0, 5);
        gbc_btnAceptar.gridx = 1;
        gbc_btnAceptar.gridy = 10;
        getContentPane().add(btnAceptar, gbc_btnAceptar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent eve) {
                clearForm();
                setVisible(false);
            }
        });
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnCancelar.insets = new Insets(0, 0, 0, 5);
        gbc_btnCancelar.gridx = 2;
        gbc_btnCancelar.gridy = 10;
        getContentPane().add(btnCancelar, gbc_btnCancelar);

        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent eve) {
                clearForm();
            }
        });
    }

    private void cmdAltaDeEdicionDeEventoActionPerformed(ActionEvent arg0) {
        String nickname = null;
        if (this.comboBoxOrganizadores.getSelectedIndex() > 0)
            nickname = (String) this.comboBoxOrganizadores.getSelectedItem();

        String nomEvento = null;
        if (this.comboBoxEventos.getSelectedIndex() > 0)
            nomEvento = (String) this.comboBoxEventos.getSelectedItem();

        String nombre = this.textFieldNombre.getText();
        String sigla = this.textFieldSigla.getText();
        String pais = this.textFieldPais.getText();
        String ciudad = this.textFieldCiudad.getText();

        Date inicio = (Date) this.spinnerInicio.getValue();
        LocalDate fechaInicio = inicio.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        Date fin = (Date) this.spinnerFin.getValue();
        LocalDate fechaFin = fin.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        Date alta = (Date) this.spinnerAlta.getValue();
        LocalDate fechaAlta = alta.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        if (fechaFin.isBefore(fechaInicio)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error: La fecha de fin no puede ser anterior a la fecha de inicio.",
                    "Error en fechas",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (fechaAlta.isAfter(fechaInicio) || fechaAlta.isAfter(fechaFin)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error: La fecha de alta no puede ser posterior a las fechas de inicio/fin.",
                    "Error en fechas",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (checkForm()) {
            try {
                DTEdicion dtEdicion = new DTEdicion();
                dtEdicion.setOrganizador(nickname);
                dtEdicion.setNombre(nombre);
                dtEdicion.setSigla(sigla);
                dtEdicion.setPais(pais);
                dtEdicion.setCiudad(ciudad);
                dtEdicion.setFechaInicio(fechaInicio);
                dtEdicion.setFechaFin(fechaFin);
                dtEdicion.setFechaAlta(fechaAlta);
                dtEdicion.setEvento(nomEvento);

                controlEvt.getEvento(nomEvento);
                controlUsr.getOrganizador(nickname);

                controlEvt.altaEdicion(dtEdicion);

                JOptionPane.showMessageDialog(
                        this,
                        "La Edición fue creada con éxito.",
                        "Alta de Edición de Evento",
                        JOptionPane.INFORMATION_MESSAGE);
                this.setVisible(false);
                clearForm();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        this,
                        e.getMessage(),
                        "Alta de Edición de Evento",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private Boolean checkForm() {
        StringBuilder camposFaltantes = new StringBuilder();
        Boolean isValid = true;

        if (this.comboBoxEventos.getSelectedIndex() <= 0) {
            agregarCampoFaltante(camposFaltantes, "Evento");
            isValid = false;
        }
        if (this.comboBoxOrganizadores.getSelectedIndex() <= 0) {
            agregarCampoFaltante(camposFaltantes, "Organizador");
            isValid = false;
        }
        if (this.textFieldNombre.getText().trim().equals("")) {
            agregarCampoFaltante(camposFaltantes, "Nombre");
            isValid = false;
        }
        if (this.textFieldSigla.getText().trim().equals("")) {
            agregarCampoFaltante(camposFaltantes, "Sigla");
            isValid = false;
        }
        if (this.textFieldPais.getText().trim().equals("")) {
            agregarCampoFaltante(camposFaltantes, "Pais");
            isValid = false;
        }
        if (this.textFieldCiudad.getText().trim().equals("")) {
            agregarCampoFaltante(camposFaltantes, "Ciudad");
            isValid = false;
        }
        if (this.spinnerInicio.getValue() == null) {
            agregarCampoFaltante(camposFaltantes, "Fecha de Inicio");
            isValid = false;
        }
        if (this.spinnerFin.getValue() == null) {
            agregarCampoFaltante(camposFaltantes, "Fecha de Fin");
            isValid = false;
        }
        if (this.spinnerAlta.getValue() == null) {
            agregarCampoFaltante(camposFaltantes, "Fecha de Alta");
            isValid = false;
        }

        if (!isValid) {
            JOptionPane.showMessageDialog(
                    this,
                    "Faltan los campos: " + camposFaltantes.toString(),
                    "Alta de Edición de Evento",
                    JOptionPane.ERROR_MESSAGE);
        }

        return isValid;
    }

    private void agregarCampoFaltante(StringBuilder builder, String campo) {
        if (builder.length() == 0) {
            builder.append(campo);
        } else {
            builder.append(", ").append(campo);
        }
    }

    private void clearForm() {
        textFieldNombre.setText("");
        textFieldSigla.setText("");
        textFieldPais.setText("");
        textFieldCiudad.setText("");

        if (this.comboBoxEventos.getItemCount() > 0)
        	this.comboBoxEventos.setSelectedIndex(0);
        this.comboBoxEventos.removeAllItems();

        if (this.comboBoxOrganizadores.getItemCount() > 0)
        	this.comboBoxOrganizadores.setSelectedIndex(0);
        this.comboBoxOrganizadores.removeAllItems();

        spinnerInicio.setValue(Date.from(
                LocalDate.of(2000, 1, 1)
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()));

        spinnerFin.setValue(Date.from(
                LocalDate.of(2000, 1, 1)
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()));

        spinnerAlta.setValue(Date.from(
                LocalDate.of(2000, 1, 1)
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()));
    }

    public void populateComboBoxes() {
        List<String> eventos = controlEvt.listarEventos();
        List<String> organizadores = controlUsr.listarOrganizadores();

        String[] str_evts;
        if (eventos != null) {
            str_evts = new String[eventos.size() + 1];
            str_evts[0] = "--- Seleccione un Evento ---";
            System.arraycopy(eventos.toArray(new String[0]), 0, str_evts, 1, eventos.size());
        } else {
            str_evts = new String[1];
            str_evts[0] = "--- Seleccione un Evento ---";
        }

        String[] str_orgs;
        if (organizadores != null) {
            str_orgs = new String[organizadores.size() + 1];
            str_orgs[0] = "--- Seleccione un Organizador ---";
            System.arraycopy(organizadores.toArray(new String[0]), 0, str_orgs, 1, organizadores.size());
        } else {
            str_orgs = new String[1];
            str_orgs[0] = "--- Seleccione un Organizador ---";
        }

        comboBoxEventos.setModel(new DefaultComboBoxModel<>(str_evts));
        comboBoxOrganizadores.setModel(new DefaultComboBoxModel<>(str_orgs));
    }

}
