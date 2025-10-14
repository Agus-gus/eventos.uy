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
import excepciones.OrganizadorNoExiste;
import excepciones.InstitucionNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTAsistente;
import logica.datatypes.DTOrganizador;
import logica.datatypes.DTUsuario;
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
			// assertEquals(crearInstitucion.getImage(), institucion.getImage());
			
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
	
	@Test
	@Order(6)
	void getOrganizador() {
		// Test getting an existing organizer
		try {
			DTOrganizador organizador = contrUsr.getOrganizador("org01");
			assertNotNull(organizador);
			assertEquals("org01", organizador.getNickname());
			assertEquals("Org", organizador.getNombre());
			assertEquals("org@gmail.com", organizador.getEmail());
			assertEquals("Organizo eventos", organizador.getDescripcion());
			assertEquals("www.org.com", organizador.getLink());
		} catch (OrganizadorNoExiste err) {
			fail("El organizador deberia existir");
		}
		
		// Test getting a non-existent organizer
		try {
			contrUsr.getOrganizador("organizadorInexistente");
			fail("Deberia tirar error al no existir el organizador");
		} catch (OrganizadorNoExiste err) {
			assertEquals(err.getMessage(), new OrganizadorNoExiste("organizadorInexistente").getMessage());
		}
		
		// Test getting an assistant (should fail as it's not an organizer)
		try {
			contrUsr.getOrganizador("asist01");
			fail("Deberia tirar error ya que asist01 es asistente, no organizador");
		} catch (OrganizadorNoExiste err) {
			assertEquals(err.getMessage(), new OrganizadorNoExiste("asist01").getMessage());
		}
	}

	@Test
	@Order(7)
	void listarDTUsuarios() {
		List<DTUsuario> usuarios = contrUsr.listarDTUsuarios();
		
		assertNotNull(usuarios);
		assertEquals(17, usuarios.size());
		
		// Check that the list contains both assistants and organizers
		boolean foundAsistente = false;
		boolean foundOrganizador = false;
		
		for (DTUsuario usuario : usuarios) {
			if (usuario.getNickname().equals("asist01")) {
				foundAsistente = true;
				assertTrue(usuario instanceof DTAsistente);
				DTAsistente asistente = (DTAsistente) usuario;
				assertEquals("Marcos", asistente.getNombre());
				assertEquals("Madera", asistente.getApellido());
			}
			
			if (usuario.getNickname().equals("org01")) {
				foundOrganizador = true;
				assertTrue(usuario instanceof DTOrganizador);
				DTOrganizador organizador = (DTOrganizador) usuario;
				assertEquals("Org", organizador.getNombre());
				assertEquals("Organizo eventos", organizador.getDescripcion());
			}
		}
		
		assertTrue(foundAsistente, "Deberia encontrar asist01 en la lista");
		assertTrue(foundOrganizador, "Deberia encontrar org01 en la lista");
	}

	@Test
	@Order(8)
	void listarRegistrosDe() {
		// Test listing registrations for an assistant with no registrations
		List<String> registros = contrUsr.listarRegistrosDe("asist01");
		assertNotNull(registros);
		assertEquals(0, registros.size());
		
		// Test with a non-existent user (should return empty list or throw exception)
		// This depends on your implementation - adjust accordingly
		List<String> registrosInexistente = contrUsr.listarRegistrosDe("usuarioInexistente");
		assertNotNull(registrosInexistente);
		assertTrue(registrosInexistente.isEmpty());
		
		// Note: To properly test this with registrations, you would need to:
		// 1. Create an event
		// 2. Create an edition
		// 3. Create a registration type
		// 4. Register the assistant to the event
		// Then verify the list contains the registration
	}

	@Test
	@Order(9)
	void modificarUsuario() {
		try {
			// Get the original assistant
			DTAsistente asistenteOriginal = (DTAsistente) contrUsr.getUsuario("asist01");
			
			// Modify the assistant
			DTAsistente asistenteModificado = new DTAsistente();
			asistenteModificado.setNickname("asist01");
			asistenteModificado.setEmail("marcos.modificado@gmail.com");
			asistenteModificado.setNombre("Marcos Modificado");
			asistenteModificado.setApellido("Madera Modificada");
			asistenteModificado.setPassword("nuevaPassword");
			asistenteModificado.setFechaNacimiento(LocalDate.of(1998, 6, 15));
			asistenteModificado.setInstitucion("Primera");
			asistenteModificado.setImage("imagen_modificada.png");
			
			contrUsr.modificarUsuario(asistenteModificado);
			
			// Verify the changes
			DTAsistente asistenteActualizado = (DTAsistente) contrUsr.getUsuario("asist01");
			assertEquals("asist01", asistenteActualizado.getNickname());
			assertNotEquals("marcos.modificado@gmail.com", asistenteActualizado.getEmail());
			assertEquals("Marcos Modificado", asistenteActualizado.getNombre());
			assertEquals("Madera Modificada", asistenteActualizado.getApellido());
			assertEquals("nuevaPassword", asistenteActualizado.getPassword());
			assertEquals(LocalDate.of(1998, 6, 15), asistenteActualizado.getFechaNacimiento());
			assertEquals("imagen_modificada.png", asistenteActualizado.getImage());
			
			// Test modifying an organizer
			DTOrganizador organizadorOriginal = (DTOrganizador) contrUsr.getUsuario("org01");
			
			DTOrganizador organizadorModificado = new DTOrganizador();
			organizadorModificado.setNickname("org01");
			organizadorModificado.setEmail("org.modificado@gmail.com");
			organizadorModificado.setNombre("Org Modificado");
			organizadorModificado.setPassword("nuevaPasswordOrg");
			organizadorModificado.setDescripcion("Organizo muchos eventos");
			organizadorModificado.setLink("www.orgmodificado.com");
			organizadorModificado.setImage("imagen_org_modificada.png");
			
			contrUsr.modificarUsuario(organizadorModificado);
			
			// Verify organizer changes
			DTOrganizador organizadorActualizado = (DTOrganizador) contrUsr.getUsuario("org01");
			assertEquals("org01", organizadorActualizado.getNickname());
			assertNotEquals("org.modificado@gmail.com", organizadorActualizado.getEmail());
			assertEquals("Org Modificado", organizadorActualizado.getNombre());
			assertEquals("nuevaPasswordOrg", organizadorActualizado.getPassword());
			assertEquals("Organizo muchos eventos", organizadorActualizado.getDescripcion());
			assertEquals("www.orgmodificado.com", organizadorActualizado.getLink());
			assertEquals("imagen_org_modificada.png", organizadorActualizado.getImage());
			
		} catch (UsuarioNoExiste err) {
			fail("El usuario deberia existir");
		}
	}

	@Test
	@Order(10)
	void getRegistro() {
		// Test getting a non-existent registration
		try {
			contrUsr.getRegistro("asist01", "registroInexistente");
			fail("Deberia tirar error al no existir el registro");
		} catch (UsuarioNoExiste err) {
			fail("El usuario existe");
		} catch (excepciones.RegistroNoExiste err) {
			// Expected - registration doesn't exist
			assertNotNull(err.getMessage());
		}
		
		// Test with non-existent user
		try {
			contrUsr.getRegistro("usuarioInexistente", "registro");
			fail("Deberia tirar error al no existir el usuario");
		} catch (UsuarioNoExiste err) {
			assertEquals(err.getMessage(), new UsuarioNoExiste("usuarioInexistente").getMessage());
		} catch (excepciones.RegistroNoExiste err) {
			fail("Deberia tirar UsuarioNoExiste primero");
		}
	}
}
