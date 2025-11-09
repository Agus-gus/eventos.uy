package logica;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

import logica.datatypes.DTAsistente;
import logica.datatypes.DTRegistro;

public class Asistente extends Usuario {

    private String apellido;
    private LocalDate fechaNacimiento;

    // KEY: nombre edicion de evento
    private Map<String, Registro> registros;
    private Institucion institucion;

    // Creadores

    public Asistente(DTAsistente dtAsistente) {
        super(dtAsistente);
        this.apellido = dtAsistente.getApellido();
        this.fechaNacimiento = dtAsistente.getFechaNacimiento();
        this.registros = new HashMap<String, Registro>();

        if (dtAsistente.getInstitucion() != null) {
            ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstancia();
            this.institucion = manejadorUsuarios.getInstitucion(dtAsistente.getInstitucion());
        }
    }

    // Getters
    public String getApellido() {
        return apellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public Map<String, Registro> getRegistros() {
        return registros;
    }

    public Registro getRegistro(String nombreEdicion) {
        return this.registros.get(nombreEdicion);
    }

    public DTRegistro getDTRegistro(String nombreEdicion) {
        if (this.registros.get(nombreEdicion) != null)
            return this.registros.get(nombreEdicion).getDT();

        return null;
    }

    public Institucion getInstitucion() {
        return institucion;
    }

    public DTAsistente getDT() {
        String nickname = this.getNickname();
        String email = this.getEmail();
        String nombre = this.getNombre();
        String apellido = this.getApellido();
        String institucion = null;
        String password = this.getPassword();
        String image = this.getImage();
        if (this.institucion != null)
            institucion = this.getInstitucion().getNombre();

        LocalDate fechaNacimiento = this.getFechaNacimiento();
        List<String> registros = new ArrayList<>();
        for (Registro registro : this.getRegistros().values())
            registros.add(registro.getNombreEdicion());
        
        List<String> seguidores_list = new ArrayList<String>();
        for (String seguidor : this.getSeguidores().keySet())
        	seguidores_list.add(seguidor);

        List<String> seguidos_list = new ArrayList<String>();
        for (String seguido : this.getSiguiendo().keySet())
        	seguidos_list.add(seguido);

        DTAsistente ret = new DTAsistente();
        ret.setSeguidores(seguidores_list);
        ret.setSeguidos(seguidos_list);
        ret.setNickname(nickname);
        ret.setEmail(email);
        ret.setNombre(nombre);
        ret.setPassword(password);
        ret.setApellido(apellido);
        ret.setFechaNacimiento(fechaNacimiento);
        ret.setInstitucion(institucion);
        ret.setRegistros(registros);
        ret.setImage(image);
        return ret;
    }

    public void addRegistro(Registro registro) {
        String nombre = registro.getEdicion().getNombre();
        this.registros.put(nombre, registro);
    }

    public void modificar(DTAsistente dtAsistente) {
        this.apellido = dtAsistente.getApellido();
        this.fechaNacimiento = dtAsistente.getFechaNacimiento();
        this.setNombre(dtAsistente.getNombre());
        this.setPassword(dtAsistente.getPassword());
        this.setImage(dtAsistente.getImage());
    }

}
