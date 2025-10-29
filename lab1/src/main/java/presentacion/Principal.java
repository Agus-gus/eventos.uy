package presentacion;

import java.awt.EventQueue;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import logica.controladores.Factory;
import logica.controladores.IControladorUsuarios;
import publicar.WebServices;
import logica.controladores.IControladorEventos;

import javax.swing.JMenu;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Principal {

    private JFrame frmGestionDeUsuarios;
    private IControladorUsuarios ICU;
    private IControladorEventos ICE;

    private AltaDeUsuario altaUsuarioInternalFrame;
    private AltaDeInstitucion altaInstitucionInternalFrame;
    private AltaDeEdicionDeEvento altaDeEdicionDeEventoInternalFrame;
    private AltaDeEvento altaDeEventoInternalFrame;
    private ConsultaDeUsuario consultaUsuarioInternalFrame;
    private ConsultaDeEdicionDeEvento consultaDeEdicionDeEventoInternalFrame;
    private ConsultaDeTipoDeRegistro consultaDeTipoDeRegistroInternalFrame;
    private ModificarUsuario modificarUsuarioInternalFrame;
    private AltaPatrocinio altaPatrocinioInternalFrame;
    private RegistroAEdicionDeEvento registroAEdicionDeEvento;
    private AltaDeTipoDeRegistro altaDeTipoDeRegistroInternalFrame;
    private ConsultaDeEvento consultaDeEventoInternalFrame;
    private ConsultaDeRegistro consultaDeRegistroInternalFrame;
    private CargarDatos cargarDatos;
    private ConsultaDePatrocinio consultaDePatrocinioInternalFrame;
    private ModificarEstado modificarEstadoInternalFrame;

    /*
     * Launch the application.
     */
    public static void main(String[] args) {
        WebServices webService = new WebServices();
        webService.publicar();
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Principal window = new Principal();
                    window.frmGestionDeUsuarios.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public Principal() {
        initialize();

        // Inicialización
        ICU = Factory.getIControladorUsuarios();
        ICE = Factory.getIControladorEventos();

        /*
         * NOTE:
         * Se crean los InternalFrame y se incluyen al Frame principal ocultos.
         * De esta forma, no es necesario crear y destruir objetos lo que enlentece la
         * ejecución.
         * Cada InternalFrame usa un layout diferente, simplemente para mostrar
         * distintas opciones.
         */
        altaUsuarioInternalFrame = new AltaDeUsuario(ICU);
        altaUsuarioInternalFrame.setVisible(false);

        altaInstitucionInternalFrame = new AltaDeInstitucion(ICU);
        altaInstitucionInternalFrame.setVisible(false);

        altaDeEdicionDeEventoInternalFrame = new AltaDeEdicionDeEvento(ICU, ICE);
        altaDeEdicionDeEventoInternalFrame.setVisible(false);

        altaDeEventoInternalFrame = new AltaDeEvento(ICE);
        altaDeEventoInternalFrame.setVisible(false);

        consultaDeTipoDeRegistroInternalFrame = new ConsultaDeTipoDeRegistro(ICE);
        consultaDeTipoDeRegistroInternalFrame.setVisible(false);
        
        modificarUsuarioInternalFrame = new ModificarUsuario(ICU);
        modificarUsuarioInternalFrame.setVisible(false);
        
        altaPatrocinioInternalFrame = new AltaPatrocinio(ICE,ICU);
        altaPatrocinioInternalFrame.setVisible(false);

        registroAEdicionDeEvento = new RegistroAEdicionDeEvento(ICU, ICE);
        registroAEdicionDeEvento.setVisible(false);
        
        altaDeTipoDeRegistroInternalFrame = new AltaDeTipoDeRegistro(ICE);
        altaDeTipoDeRegistroInternalFrame.setVisible(false);
         
        consultaDeEventoInternalFrame = new ConsultaDeEvento(ICE, consultaDeEdicionDeEventoInternalFrame);
        consultaDeEventoInternalFrame.setVisible(false);
        
        consultaDeRegistroInternalFrame = new ConsultaDeRegistro(ICU);
        consultaDeRegistroInternalFrame.setVisible(false);

        consultaUsuarioInternalFrame = new ConsultaDeUsuario(ICU, ICE, consultaDeRegistroInternalFrame, consultaDeEdicionDeEventoInternalFrame);
        consultaUsuarioInternalFrame.setVisible(false);
        
        consultaDePatrocinioInternalFrame = new ConsultaDePatrocinio(ICE);
        consultaDePatrocinioInternalFrame.setVisible(false);
        
        modificarEstadoInternalFrame = new ModificarEstado(ICE);
        modificarEstadoInternalFrame.setVisible(false);

        consultaDeEdicionDeEventoInternalFrame = new ConsultaDeEdicionDeEvento(
        		ICE,
        		consultaDeTipoDeRegistroInternalFrame,
        		consultaDePatrocinioInternalFrame);
        consultaDeEdicionDeEventoInternalFrame.setVisible(false);

        cargarDatos = new CargarDatos(ICE, ICU);
        cargarDatos.setVisible(false);

        frmGestionDeUsuarios.getContentPane().setLayout(null);
        frmGestionDeUsuarios.getContentPane().add(altaUsuarioInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(altaInstitucionInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(altaDeEdicionDeEventoInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(altaDeEventoInternalFrame);

        frmGestionDeUsuarios.getContentPane().add(consultaUsuarioInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(consultaDeEdicionDeEventoInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(consultaDeTipoDeRegistroInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(altaDeTipoDeRegistroInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(consultaDeEventoInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(consultaDeRegistroInternalFrame);

        frmGestionDeUsuarios.getContentPane().add(modificarUsuarioInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(altaPatrocinioInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(consultaDePatrocinioInternalFrame);
        frmGestionDeUsuarios.getContentPane().add(registroAEdicionDeEvento);
        frmGestionDeUsuarios.getContentPane().add(cargarDatos);
        frmGestionDeUsuarios.getContentPane().add(modificarEstadoInternalFrame);
    }

    /*
     * TODO: Hacer main frame mas grande (particularmente mas largo)
     * Initialize the contents of the frame.
     */
    private void initialize() {

        // Se crea el Frame con las dimensiones indicadas.
        frmGestionDeUsuarios = new JFrame();
        frmGestionDeUsuarios.setTitle("Gestion de Usuarios 1.0");
        frmGestionDeUsuarios.setBounds(100, 100, 750, 1000);
        frmGestionDeUsuarios.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JDesktopPane desktopPane = new JDesktopPane();
        frmGestionDeUsuarios.setContentPane(desktopPane);

        // Se crea una barra de menú (JMenuBar) con dos menú (JMenu) desplegables.
        // Cada menú contiene diferentes opciones (JMenuItem), los cuales tienen un
        // evento asociado que permite realizar una acción una vez se seleccionan.
        JMenuBar menuBar = new JMenuBar();
        frmGestionDeUsuarios.setJMenuBar(menuBar);

        JMenu menuSistema = new JMenu("Sistema");
        menuBar.add(menuSistema);

        JMenuItem menuSalir = new JMenuItem("Salir");
        menuSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                // Salgo de la aplicación
                frmGestionDeUsuarios.setVisible(false);
                frmGestionDeUsuarios.dispose();
            }
        });
        menuSistema.add(menuSalir);

        JMenuItem menuCargarDatos = new JMenuItem("Cargar Datos");
        menuCargarDatos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                cargarDatos.ejec();
            }
        });
        menuSistema.add(menuCargarDatos);

        JMenu menuUsuarios = new JMenu("Usuarios");
        menuBar.add(menuUsuarios);

        JMenuItem menuItemAltaUsuario = new JMenuItem("Alta de Usuario");
        menuItemAltaUsuario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                altaUsuarioInternalFrame.cargarInstituciones();
                altaUsuarioInternalFrame.setVisible(true);
            }
        });
        menuUsuarios.add(menuItemAltaUsuario);

        JMenuItem menuItemConsultaUsuario = new JMenuItem("Consulta de Usuario");
        menuItemConsultaUsuario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                consultaUsuarioInternalFrame.cargarUsuarios();
                consultaUsuarioInternalFrame.setVisible(true);
            }
        });
        menuUsuarios.add(menuItemConsultaUsuario);

        JMenuItem menuItemAltaInstitucion = new JMenuItem("Alta de Institución");
        menuItemAltaInstitucion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                altaInstitucionInternalFrame.setVisible(true);
            }
        });
        menuUsuarios.add(menuItemAltaInstitucion);
        
        JMenuItem menuItemConsultaRegistro = new JMenuItem("Consulta de Registro");
        menuItemConsultaRegistro.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		consultaDeRegistroInternalFrame.populateAsistentes();
        		consultaDeRegistroInternalFrame.setVisible(true);
        	}
        });
        menuUsuarios.add(menuItemConsultaRegistro);

        JMenuItem menuItemModificarUsuario = new JMenuItem("Modificar Usuario");
        menuItemModificarUsuario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	modificarUsuarioInternalFrame.cargarUsuarios();
                modificarUsuarioInternalFrame.setVisible(true);
            }
        });
        menuUsuarios.add(menuItemModificarUsuario);

        JMenu menuEventos = new JMenu("Eventos");
        menuBar.add(menuEventos);

        JMenuItem menuItemAltaEdicion = new JMenuItem("Alta de Edicion de Evento");
        menuItemAltaEdicion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                altaDeEdicionDeEventoInternalFrame.populateComboBoxes();
                altaDeEdicionDeEventoInternalFrame.setVisible(true);

            }
        });
        menuEventos.add(menuItemAltaEdicion);

        JMenuItem menuItemAltaEvento = new JMenuItem("Alta de Evento");
        menuItemAltaEvento.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // TODO: esta mal esto, el ICE se pasa por constructor y se fija en una variable
                // de la clase (mega detalle)
                altaDeEventoInternalFrame.cargarCategorias(ICE);
                altaDeEventoInternalFrame.setVisible(true);

            }
        });
        menuEventos.add(menuItemAltaEvento);

        JMenuItem menuItemConsultaEdicion = new JMenuItem("Consulta de Edicion de Evento");
        menuItemConsultaEdicion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                consultaDeEdicionDeEventoInternalFrame.populateComboBoxes();
                consultaDeEdicionDeEventoInternalFrame.setVisible(true);
            }
        });
        menuEventos.add(menuItemConsultaEdicion);

        JMenuItem menuItemConsultaTipoRegistro = new JMenuItem("Consulta de Tipo de Registro");
        menuItemConsultaTipoRegistro.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		consultaDeTipoDeRegistroInternalFrame.populateComboBoxes();
        		consultaDeTipoDeRegistroInternalFrame.setVisible(true);
        	}
        });
        menuEventos.add(menuItemConsultaTipoRegistro);

        JMenuItem menuItemAltaPatrocinio = new JMenuItem("Alta de Patrocinio");
        menuItemAltaPatrocinio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                altaPatrocinioInternalFrame.cargarEventos();
                altaPatrocinioInternalFrame.setVisible(true);
            }
        });
        menuEventos.add(menuItemAltaPatrocinio);

        JMenuItem menuRegistroAEdicionDeEvento = new JMenuItem("Registro a Edicion de Evento");
        menuRegistroAEdicionDeEvento.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registroAEdicionDeEvento.populateComboBoxes();
                registroAEdicionDeEvento.setVisible(true);
            }
        });
        menuEventos.add(menuRegistroAEdicionDeEvento);
        
        JMenuItem menuItemAltaTipoRegistro = new JMenuItem("Alta de Tipo de Registro");
        menuItemAltaTipoRegistro.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		altaDeTipoDeRegistroInternalFrame.populateComboBoxes();
        		altaDeTipoDeRegistroInternalFrame.setVisible(true);
        	}
        });
        menuEventos.add(menuItemAltaTipoRegistro);
        
        JMenuItem menuItemConsultaDeEvento = new JMenuItem("Consulta de Evento");
        menuItemConsultaDeEvento.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		consultaDeEventoInternalFrame.populateComboBoxes();
        		consultaDeEventoInternalFrame.setVisible(true);
        	}
        });
        menuEventos.add(menuItemConsultaDeEvento);
        
        JMenuItem menuItemConsultaDePatrocinio = new JMenuItem("Consulta de Patrocinio");
        menuItemConsultaDePatrocinio.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		consultaDePatrocinioInternalFrame.populateComboBoxes();
        		consultaDePatrocinioInternalFrame.setVisible(true);
        	}
        });
        menuEventos.add(menuItemConsultaDePatrocinio);
        
        JMenuItem menuItemModificarDatos = new JMenuItem("Gestionar Estado de Ediciones");
        menuItemModificarDatos.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		modificarEstadoInternalFrame.populateComboBoxes();
        		modificarEstadoInternalFrame.setVisible(true);
        	}
        });
        menuEventos.add(menuItemModificarDatos);
    }
}
