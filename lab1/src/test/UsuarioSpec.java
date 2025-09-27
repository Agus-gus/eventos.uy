package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import excepciones.UsuarioNoExiste;
import excepciones.UsuarioEmailRepetido;
import excepciones.UsuarioNicknameRepetido;
import excepciones.InstitucionYaExiste;
import excepciones.InstitucionNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTInstitucion;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UsuarioSpec {

	private static IControladorUsuarios contrUsr;
	private static DTInstitucion institucion1;

	@BeforeAll
	static void inicializar() {
		contrUsr = Factory.getIControladorUsuarios();
		institucion1 = new DTInstitucion();
		institucion1.setNombre("Primera");
		institucion1.setDescripcion("Primera Institucion");
		institucion1.setLink("www.primera.com.uy");
		institucion1.setImage("imagen.png");
		try {
			contrUsr.altaInstitucion(institucion1);
		} catch (InstitucionYaExiste err) {
			
		}
	}

	@Test
	@Order(2)
	void altaUsuario() {
			DTAsistente crearAsistente = new DTAsistente();
			crearAsistente.setNickname("asist01");
			crearAsistente.setEmail("marcos@gmail.com");
			crearAsistente.setNombre("Marcos");
			crearAsistente.setApellido("Madera");
			crearAsistente.setPassword("123456");
			crearAsistente.setFechaNacimiento(LocalDate.of(1999, 1, 1));
			crearAsistente.setInstitucion("Primera");
			crearAsistente.setImage("imagen1.png");
			
		try {
			contrUsr.altaUsuario(crearAsistente);
			DTAsistente asistente = (DTAsistente) contrUsr.getUsuario(crearAsistente.getNickname());
			
			assertEquals(crearAsistente.getNickname(), asistente.getNickname());
			assertEquals(crearAsistente.getEmail(), asistente.getEmail());
			assertEquals(crearAsistente.getNombre(), asistente.getNombre());
			assertEquals(crearAsistente.getPassword(), asistente.getPassword());
			assertEquals(crearAsistente.getApellido(), asistente.getApellido());
			assertEquals(crearAsistente.getFechaNacimiento().toString(), asistente.getFechaNacimiento().toString());
			assertEquals(crearAsistente.getInstitucion(), asistente.getInstitucion());
			assertEquals(crearAsistente.getImage(), asistente.getImage());
			assertEquals(0, asistente.getRegistros().size());
			
			DTOrganizador crearOrganizador = new DTOrganizador();
			crearOrganizador.setNickname("org01");
			crearOrganizador.setEmail("org@gmail.com");
			crearOrganizador.setNombre("Org");
			crearOrganizador.setPassword("password");
			crearOrganizador.setDescripcion("Organizo eventos");
			crearOrganizador.setLink("www.org.com");
			crearOrganizador.setImage("imagen2.png");
			
			contrUsr.altaUsuario(crearOrganizador);
			DTOrganizador organizador = (DTOrganizador) contrUsr.getUsuario(crearOrganizador.getNickname());
			
			assertEquals(crearOrganizador.getNickname(), organizador.getNickname());
			assertEquals(crearOrganizador.getEmail(), organizador.getEmail());
			assertEquals(crearOrganizador.getNombre(), organizador.getNombre());
			assertEquals(crearOrganizador.getPassword(), organizador.getPassword());
			assertEquals(crearOrganizador.getDescripcion(), organizador.getDescripcion());
			assertEquals(crearOrganizador.getLink(), organizador.getLink());
			assertEquals(0, organizador.getEdiciones().size());
			assertEquals(crearOrganizador.getImage(), organizador.getImage());
		} catch(Exception err) {
			fail("No deberia haber tirado error");
		}
	}

	@Test
	@Order(3)
	void usuariosRepetidos() {
		DTAsistente crearAsistente = new DTAsistente();
		crearAsistente.setNickname("asist01");
		crearAsistente.setEmail("marco@gmail.com");
		crearAsistente.setNombre("Marcos");
		crearAsistente.setApellido("Madera");
		crearAsistente.setFechaNacimiento(LocalDate.of(1999, 1, 1));
		crearAsistente.setInstitucion("Primera");
		crearAsistente.setImage("imagen1.png");

		try {
			contrUsr.altaUsuario(crearAsistente);
			fail("Deberia haber fallado al crear un usuario con nickname repetido");
		} catch(UsuarioNicknameRepetido err) {
			assertEquals(err.getMessage(), new UsuarioNicknameRepetido(crearAsistente.getNickname()).getMessage());
		} catch(UsuarioEmailRepetido err) {
			fail("El Email no esta repetido");
		} catch (InstitucionNoExiste e) {
			e.printStackTrace();
		} 
		
		crearAsistente.setNickname("asist02");
		crearAsistente.setEmail("marcos@gmail.com");
		
		try {
			contrUsr.altaUsuario(crearAsistente);
			fail("Deberia haber fallado al crear un usuario con email repetido");
		} catch(UsuarioEmailRepetido err) {
			assertEquals(err.getMessage(), new UsuarioEmailRepetido(crearAsistente.getEmail()).getMessage());
		} catch(UsuarioNicknameRepetido err) {
			fail("El Nickname no esta repetido");
		} catch (InstitucionNoExiste e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	@Order(4)
	void listarUsuarios() {
		try {
			contrUsr.getUsuario("usuarioInexistente");
			fail("Deberia tirar error al no existir el usuario");
		} catch (UsuarioNoExiste err) {
			assertEquals(err.getMessage(), new UsuarioNoExiste("usuarioInexistente").getMessage());
		}
		
		List<String> usuarios = contrUsr.listarUsuarios();
		assertNotNull(usuarios);
		assertEquals(17, usuarios.size());
		assertTrue(usuarios.contains("asist01"));
		assertTrue(usuarios.contains("org01"));

		List<String> asistentes = contrUsr.listarAsistentes();
		assertNotNull(asistentes);
		assertEquals(11, asistentes.size());
		assertTrue(asistentes.contains("asist01"));

		List<String> organizadores= contrUsr.listarOrganizadores();
		assertNotNull(organizadores);
		assertEquals(6, organizadores.size());
		assertTrue(organizadores.contains("org01"));
	} 
	
	@Test
	@Order(5)
	void altaInstitucion() {
		// debe tirar exception si el nombre esta repetido
		DTInstitucion crearInstitucion = new DTInstitucion();
		crearInstitucion.setNombre(institucion1.getNombre());
		crearInstitucion.setDescripcion("La Segunda");
		crearInstitucion.setLink("www.segunda.com.ar");
		crearInstitucion.setImage("imagen2.png");
		
		try {
			contrUsr.altaInstitucion(crearInstitucion);
			fail("Deberia haber fallado al crear una institucion repetida");
		}catch(InstitucionYaExiste err) {
			assertEquals(err.getMessage(), new InstitucionYaExiste(crearInstitucion.getNombre()).getMessage());
		}
		
		crearInstitucion.setNombre("Segunda");
		try {
			contrUsr.altaInstitucion(crearInstitucion);
			DTInstitucion institucion = contrUsr.getInstitucion(crearInstitucion.getNombre());
			assertEquals(crearInstitucion.getNombre(), institucion.getNombre());
			assertEquals(crearInstitucion.getDescripcion(), institucion.getDescripcion());
			assertEquals(crearInstitucion.getLink(), institucion.getLink());
			assertEquals(crearInstitucion.getImage(), institucion.getImage());
			
			List<String> instituciones = contrUsr.listarInstituciones();
			assertNotNull(instituciones);
			assertEquals(7, instituciones.size());
			assertTrue(instituciones.contains("Primera"));
			assertTrue(instituciones.contains("Segunda"));
		} catch(InstitucionYaExiste err) {
			fail("No deberia haber tirado error");
		} catch (InstitucionNoExiste err) {
			fail("La institucion deberia existir");
		}
		
		// debe tirar exception si la institucion no existe
		try {
			contrUsr.getInstitucion("Tercera");
			fail("Deberia haber fallado al no existir una tercer institucion");
		} catch (InstitucionNoExiste err) {
			assertEquals(err.getMessage(), new InstitucionNoExiste("Tercera").getMessage());
		}
	}
}
