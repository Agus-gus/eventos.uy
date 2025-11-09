package logica;

import java.util.HashMap;
import java.util.Map;

import excepciones.UsuarioNoExiste;
import logica.datatypes.DTUsuario;

public abstract class Usuario {

    private String nickname;
    private String nombre;
    private String email;
    private String password;
    private String image;
    
    private Map<String, Usuario> seguidores;
	private Map<String, Usuario> siguiendo;

    protected Usuario(DTUsuario usuario) {
        this.nickname = usuario.getNickname();
        this.email = usuario.getEmail();
        this.nombre = usuario.getNombre();
        this.password = usuario.getPassword();
        this.image = usuario.getImage();
        
        this.seguidores = new HashMap<String, Usuario>();
        this.siguiendo = new HashMap<String, Usuario>();
    }

    public String getNickname() {
        return nickname;
    }

    public String getEmail() {
        return email;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPassword() {
        return password;
    }

    public String getImage() {
        return image;
    }

    public Map<String, Usuario> getSeguidores() {
		return seguidores;
	}

	public Map<String, Usuario> getSiguiendo() {
		return siguiendo;
	}

    protected void setNombre(String nombre) {
        this.nombre = nombre;
    }

    protected void setPassword(String password) {
        this.password = password;
    }

    protected void setImage(String image) {
        this.image = image;
    }

    public abstract DTUsuario getDT();

    public void addSeguidor(String nickname) throws UsuarioNoExiste  {
    	ManejadorUsuarios mUsr = ManejadorUsuarios.getInstancia();
    	
    	Usuario usr = mUsr.getAsistente(nickname);
    	
    	if (usr == null)
    		usr = mUsr.getOrganizador(nickname);
    	
    	if (usr == null)
    		throw new UsuarioNoExiste(nickname);

    	this.seguidores.put(nickname, usr);
    }
    
    public void addSeguiendo(String nickname) throws UsuarioNoExiste {
    	ManejadorUsuarios mUsr = ManejadorUsuarios.getInstancia();
    	
    	Usuario usr = mUsr.getAsistente(nickname);
    	
    	if (usr == null)
    		usr = mUsr.getOrganizador(nickname);
    	
    	if (usr == null)
    		throw new UsuarioNoExiste(nickname);

    	this.siguiendo.put(nickname, usr);
    }

    public void removeSeguidor(String nickname) throws UsuarioNoExiste  {
    	ManejadorUsuarios mUsr = ManejadorUsuarios.getInstancia();
    	
    	Usuario usr = mUsr.getAsistente(nickname);
    	
    	if (usr == null)
    		usr = mUsr.getOrganizador(nickname);
    	
    	if (usr == null)
    		throw new UsuarioNoExiste(nickname);

    	this.seguidores.remove(nickname);
    }
    
    public void removeSeguiendo(String nickname) throws UsuarioNoExiste {
    	ManejadorUsuarios mUsr = ManejadorUsuarios.getInstancia();
    	
    	Usuario usr = mUsr.getAsistente(nickname);
    	
    	if (usr == null)
    		usr = mUsr.getOrganizador(nickname);
    	
    	if (usr == null)
    		throw new UsuarioNoExiste(nickname);

    	this.siguiendo.remove(nickname);
    }
}
