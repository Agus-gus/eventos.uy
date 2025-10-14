package presentacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;
import java.awt.Insets;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTEdicion;
import logica.datatypes.DTEvento;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTTipoRegistro;

@SuppressWarnings("serial")
public class RegistroAEdicionDeEvento extends JInternalFrame {

    private IControladorEventos controlEvt;
    private IControladorUsuarios controlUsr;

    private GridBagLayout gridBagLayout;

    private JComboBox<String> comboBoxEdicion;
    private JComboBox<String> comboBoxEvento;
    private JComboBox<String> comboBoxTipoDeRegistro;
    private JComboBox<String> comboBoxAsistente;

    private JLabel lblEvento;
    private JLabel lblTipoDeRegistro;
    private JLabel lblAsistentes;

    private JButton btnAceptar;
    private JButton btnCancelar;

    public RegistroAEdicionDeEvento(IControladorUsuarios icu, IControladorEventos ice) {
        controlEvt = ice;
        controlUsr = icu;

        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Registro a Edicion de Evento");
        setBounds(10, 40, 360, 240);

        gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 120, 120, 120 };
        gridBagLayout.rowHeights = new int[] { 30, 30, 30, 30, 30, 30 };
        gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 0.0 };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0 };
        getContentPane().setLayout(gridBagLayout);

        lblEvento = new JLabel("Evento:");
        GridBagConstraints gbc_lblEvento = new GridBagConstraints();
        gbc_lblEvento.anchor = GridBagConstraints.EAST;
        gbc_lblEvento.insets = new Insets(10, 0, 5, 5);
        gbc_lblEvento.gridx = 0;
        gbc_lblEvento.gridy = 0;
        getContentPane().add(lblEvento, gbc_lblEvento);

        comboBoxEvento = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxEventos = new GridBagConstraints();
        gbc_comboBoxEventos.gridwidth = 2;
        gbc_comboBoxEventos.insets = new Insets(10, 0, 5, 10);
        gbc_comboBoxEventos.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxEventos.gridx = 1;
        gbc_comboBoxEventos.gridy = 0;
        getContentPane().add(comboBoxEvento, gbc_comboBoxEventos);

        comboBoxEvento.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboBoxEvento.getSelectedIndex() > 0) {
                    String nomEvento = (String) comboBoxEvento.getSelectedItem();
                    populateEdiciones(nomEvento);
                } else {
                    comboBoxEdicion.removeAllItems();
                    comboBoxTipoDeRegistro.removeAllItems();
                }
            }
        });

        JLabel lblEdicion = new JLabel("Edicion:");
        GridBagConstraints gbc_lblEdicion = new GridBagConstraints();
        gbc_lblEdicion.anchor = GridBagConstraints.EAST;
        gbc_lblEdicion.insets = new Insets(0, 0, 5, 5);
        gbc_lblEdicion.gridx = 0;
        gbc_lblEdicion.gridy = 1;
        getContentPane().add(lblEdicion, gbc_lblEdicion);

        comboBoxEdicion = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxEdicion = new GridBagConstraints();
        gbc_comboBoxEdicion.gridwidth = 2;
        gbc_comboBoxEdicion.insets = new Insets(0, 0, 5, 10);
        gbc_comboBoxEdicion.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxEdicion.gridx = 1;
        gbc_comboBoxEdicion.gridy = 1;
        getContentPane().add(comboBoxEdicion, gbc_comboBoxEdicion);

        comboBoxEdicion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboBoxEdicion.getSelectedIndex() > 0) {
                    String nomEdicion = (String) comboBoxEdicion.getSelectedItem();
                    populateTipoDeRegistros(nomEdicion);
                } else {
                    comboBoxTipoDeRegistro.removeAllItems();
                }
            }
        });

        lblTipoDeRegistro = new JLabel("Tipo de Registro:");
        GridBagConstraints gbc_lblTipoDeRegistro = new GridBagConstraints();
        gbc_lblTipoDeRegistro.anchor = GridBagConstraints.EAST;
        gbc_lblTipoDeRegistro.insets = new Insets(0, 0, 5, 5);
        gbc_lblTipoDeRegistro.gridx = 0;
        gbc_lblTipoDeRegistro.gridy = 2;
        getContentPane().add(lblTipoDeRegistro, gbc_lblTipoDeRegistro);

        comboBoxTipoDeRegistro = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxTipoDeRegistro = new GridBagConstraints();
        gbc_comboBoxTipoDeRegistro.gridwidth = 2;
        gbc_comboBoxTipoDeRegistro.insets = new Insets(0, 0, 5, 10);
        gbc_comboBoxTipoDeRegistro.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxTipoDeRegistro.gridx = 1;
        gbc_comboBoxTipoDeRegistro.gridy = 2;
        getContentPane().add(comboBoxTipoDeRegistro, gbc_comboBoxTipoDeRegistro);

        lblAsistentes = new JLabel("Asistentes:");
        GridBagConstraints gbc_lblAsistentes = new GridBagConstraints();
        gbc_lblAsistentes.anchor = GridBagConstraints.EAST;
        gbc_lblAsistentes.insets = new Insets(0, 0, 5, 5);
        gbc_lblAsistentes.gridx = 0;
        gbc_lblAsistentes.gridy = 3;
        getContentPane().add(lblAsistentes, gbc_lblAsistentes);

        comboBoxAsistente = new JComboBox<String>();
        GridBagConstraints gbc_comboBoxAsistente = new GridBagConstraints();
        gbc_comboBoxAsistente.gridwidth = 2;
        gbc_comboBoxAsistente.insets = new Insets(0, 0, 5, 10);
        gbc_comboBoxAsistente.fill = GridBagConstraints.HORIZONTAL;
        gbc_comboBoxAsistente.gridx = 1;
        gbc_comboBoxAsistente.gridy = 3;
        getContentPane().add(comboBoxAsistente, gbc_comboBoxAsistente);

        btnAceptar = new JButton("Aceptar");
        GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
        gbc_btnAceptar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnAceptar.insets = new Insets(0, 0, 0, 5);
        gbc_btnAceptar.gridx = 1;
        gbc_btnAceptar.gridy = 5;
        getContentPane().add(btnAceptar, gbc_btnAceptar);

        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (checkForm()) {
                    cmdRegistroAEdicionDeEventoActionPerformed(e);
                }
            }
        });

        btnCancelar = new JButton("Cancelar");
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.insets = new Insets(0, 0, 0, 10);
        gbc_btnCancelar.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnCancelar.gridx = 2;
        gbc_btnCancelar.gridy = 5;
        getContentPane().add(btnCancelar, gbc_btnCancelar);

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                clearForm();
            }
        });

        this.addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent e) {
                clearForm();
            }
        });
    }

    public void populateComboBoxes() {
        List<String> eventos = controlEvt.listarEventos();
        List<String> asistentes = controlUsr.listarAsistentes();

        String[] eventos_str;
        if (eventos != null && eventos.size() != 0) {
            eventos_str = new String[eventos.size() + 1];
            eventos_str[0] = "--- Seleccionar Evento ---";
            System.arraycopy(eventos.toArray(new String[0]), 0, eventos_str, 1, eventos.size());
        } else {
            eventos_str = new String[1];
            eventos_str[0] = "--- Seleccionar Evento ---";
        }

        String[] asistentes_str;
        if (asistentes != null && asistentes.size() != 0) {
            asistentes_str = new String[asistentes.size() + 1];
            asistentes_str[0] = "--- Seleccionar Asistente ---";
            System.arraycopy(asistentes.toArray(new String[0]), 0, asistentes_str, 1, asistentes.size());
        } else {
            asistentes_str = new String[1];
            asistentes_str[0] = "--- Seleccionar Asistente ---";
        }

        comboBoxEvento.setModel(new DefaultComboBoxModel<String>(eventos_str));
        comboBoxAsistente.setModel(new DefaultComboBoxModel<String>(asistentes_str));
    }

    private void cmdRegistroAEdicionDeEventoActionPerformed(ActionEvent arg0) {
        String edicion = (String) comboBoxEdicion.getSelectedItem();
        String tipoRegistro = (String) comboBoxTipoDeRegistro.getSelectedItem();
        String asistente = (String) comboBoxAsistente.getSelectedItem();

        if (checkForm()) {
            try {
                DTTipoRegistro dt_tipoRegistro = this.controlEvt.getTipoRegistro(edicion, tipoRegistro);

                DTRegistro dt_registro = new DTRegistro();
                dt_registro.setAsistente(asistente);
                dt_registro.setEdicion(edicion);
                dt_registro.setTipoRegistro(tipoRegistro);
                dt_registro.setCosto(dt_tipoRegistro.getCosto());
                dt_registro.setFechaAlta(LocalDate.now());

                controlUsr.registrarUsuarioAEvento(dt_registro);

                JOptionPane.showMessageDialog(
                        this,
                        "El registro fue realizado con exito.",
                        "Registro a Edicion de Evento",
                        JOptionPane.INFORMATION_MESSAGE);

                this.setVisible(false);
                clearForm();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        this,
                        e.getMessage(),
                        "Registro a Edicion de Evento",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private Boolean checkForm() {
        StringBuilder camposFaltantes = new StringBuilder();
        Boolean isValid = true;

        if (this.comboBoxEvento.getSelectedIndex() <= 0) {
            agregarCampoFaltante(camposFaltantes, "Evento");
            isValid = false;
        }
        if (this.comboBoxEdicion.getSelectedIndex() <= 0) {
            agregarCampoFaltante(camposFaltantes, "Edicion");
            isValid = false;
        }
        if (this.comboBoxTipoDeRegistro.getSelectedIndex() <= 0) {
            agregarCampoFaltante(camposFaltantes, "Tipo de Registro");
            isValid = false;
        }
        if (this.comboBoxAsistente.getSelectedIndex() <= 0) {
            agregarCampoFaltante(camposFaltantes, "Asistente");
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

    private void populateEdiciones(String nomEvento) {
        try {
            DTEvento evento = controlEvt.getEvento(nomEvento);
            List<String> ediciones = evento.getEdiciones();

            String[] ediciones_str;
            if (ediciones != null && !ediciones.isEmpty()) {
                ediciones_str = new String[ediciones.size() + 1];
                ediciones_str[0] = "--- Seleccionar Ediciones ---";
                System.arraycopy(ediciones.toArray(), 0, ediciones_str, 1, ediciones.size());
            } else {
                ediciones_str = new String[1];
                ediciones_str[0] = "--- Seleccionar Ediciones ---";
            }

            this.comboBoxEdicion.setModel(new DefaultComboBoxModel<>(ediciones_str));
            this.comboBoxTipoDeRegistro.removeAllItems();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Registro a Edición de Evento",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateTipoDeRegistros(String nomEdicion) {
        try {
            DTEdicion edicion = controlEvt.getEdicion(nomEdicion);
            List<String> tiposRegistros = edicion.getTiposRegistro();

            String[] tiposRegistros_str;
            if (tiposRegistros != null && !tiposRegistros.isEmpty()) {
                tiposRegistros_str = new String[tiposRegistros.size() + 1];
                tiposRegistros_str[0] = "--- Seleccionar Tipo de Registro ---";
                System.arraycopy(tiposRegistros.toArray(), 0, tiposRegistros_str, 1, tiposRegistros.size());
            } else {
                tiposRegistros_str = new String[1];
                tiposRegistros_str[0] = "--- Seleccionar Tipo de Registro ---";
            }

            this.comboBoxTipoDeRegistro.setModel(new DefaultComboBoxModel<>(tiposRegistros_str));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Registro a Edición de Evento",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        if (this.comboBoxEvento.getItemCount() > 0)
            this.comboBoxEvento.setSelectedIndex(0);
        this.comboBoxEvento.removeAllItems();

        if (this.comboBoxEdicion.getItemCount() > 0)
            this.comboBoxEdicion.setSelectedIndex(0);
        this.comboBoxEdicion.removeAllItems();

        if (this.comboBoxTipoDeRegistro.getItemCount() > 0)
            this.comboBoxTipoDeRegistro.setSelectedIndex(0);
        this.comboBoxTipoDeRegistro.removeAllItems();

        if (this.comboBoxAsistente.getItemCount() > 0)
            this.comboBoxAsistente.setSelectedIndex(0);
        this.comboBoxAsistente.removeAllItems();
    }

}
