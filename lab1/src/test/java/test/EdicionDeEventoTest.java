package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

import excepciones.EdicionNoExiste;
import excepciones.EdicionYaExiste;
import excepciones.EventoNoExiste;
import excepciones.OrganizadorNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTEdicion;
import logica.enums.EstadoEdicion;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EdicionDeEventoTest {

	private static IControladorEventos ICE;

	@BeforeAll
	static void inicializar() {
		ICE = Factory.getIControladorEventos();
	}

	@Test
	@Order(2)
	void AltaBien() throws EdicionYaExiste, OrganizadorNoExiste, EventoNoExiste, EdicionNoExiste {
		DTEdicion dt_edicion = new DTEdicion();

		dt_edicion.setEvento("Conferencia de Tecnología");
		dt_edicion.setOrganizador("mec");

		dt_edicion.setNombre("edicion");
		dt_edicion.setSigla("e");
		dt_edicion.setPais("p");
		dt_edicion.setCiudad("c");
		dt_edicion.setFechaAlta(LocalDate.of(1, 1, 1));
		dt_edicion.setFechaInicio(LocalDate.of(1, 1, 2));
		dt_edicion.setFechaFin(LocalDate.of(1, 1, 3));
		dt_edicion.setEstado(EstadoEdicion.INGRESADA.toString());
		dt_edicion.setImage("placeholder.png");

		ICE.altaEdicion(dt_edicion);

		DTEdicion consulta_ed = ICE.getEdicion("edicion");
		assertEquals(consulta_ed.getEvento(), "Conferencia de Tecnología");
		assertEquals(consulta_ed.getOrganizador(), "mec");
		assertEquals(consulta_ed.getNombre(), "edicion");
		assertEquals(consulta_ed.getSigla(), "e");
		assertEquals(consulta_ed.getPais(), "p");
		assertEquals(consulta_ed.getCiudad(), "c");
		assertEquals(consulta_ed.getFechaAlta().toString(), "0001-01-01");
		assertEquals(consulta_ed.getFechaInicio().toString(), "0001-01-02");
		assertEquals(consulta_ed.getFechaFin().toString(), "0001-01-03");
		assertEquals(consulta_ed.getEstado(), EstadoEdicion.INGRESADA.toString());
		assertEquals(consulta_ed.getImage(), "placeholder.png");
		
		List<String> ediciones = ICE.listarEdiciones();
		assertTrue(ediciones.contains("edicion"));
	}

	@Test
	@Order(3)
	void EventoNoExiste() throws EdicionYaExiste, OrganizadorNoExiste, EventoNoExiste {
		DTEdicion dt_edicion = new DTEdicion();

		dt_edicion.setEvento("slakjdflkajds");
		dt_edicion.setOrganizador("mec");

		dt_edicion.setNombre("edicion2");
		dt_edicion.setSigla("e");
		dt_edicion.setPais("p");
		dt_edicion.setCiudad("c");
		dt_edicion.setFechaInicio(LocalDate.now());
		dt_edicion.setFechaFin(LocalDate.now());
		dt_edicion.setFechaAlta(LocalDate.now());

		assertThrows(EventoNoExiste.class, () -> {
			ICE.altaEdicion(dt_edicion);
		});
	}

	@Test
	@Order(4)
	void OrganizadorNoExiste() throws EdicionYaExiste, OrganizadorNoExiste, EventoNoExiste {
		DTEdicion dt_edicion = new DTEdicion();

		dt_edicion.setEvento("Conferencia de Tecnología");
		dt_edicion.setOrganizador("asdlfkjasf");

		dt_edicion.setNombre("edicion2");
		dt_edicion.setSigla("e");
		dt_edicion.setPais("p");
		dt_edicion.setCiudad("c");
		dt_edicion.setFechaInicio(LocalDate.now());
		dt_edicion.setFechaFin(LocalDate.now());
		dt_edicion.setFechaAlta(LocalDate.now());

		assertThrows(OrganizadorNoExiste.class, () -> {
			ICE.altaEdicion(dt_edicion);
		});
	}

	@Test
	@Order(4)
	void EdicionYaExiste() throws EdicionYaExiste, OrganizadorNoExiste, EventoNoExiste, EdicionNoExiste {
		DTEdicion dt_edicion = new DTEdicion();

		dt_edicion.setEvento("Conferencia de Tecnología");
		dt_edicion.setOrganizador("mec");

		dt_edicion.setNombre("edicion");
		dt_edicion.setSigla("e");
		dt_edicion.setPais("p");
		dt_edicion.setCiudad("c");
		dt_edicion.setFechaAlta(LocalDate.of(1, 1, 1));
		dt_edicion.setFechaInicio(LocalDate.of(1, 1, 2));
		dt_edicion.setFechaFin(LocalDate.of(1, 1, 3));

		assertThrows(EdicionYaExiste.class, () -> {
			ICE.altaEdicion(dt_edicion);
		});
	}

	@Test
	@Order(5)
	void EdicionNoExiste() throws EdicionNoExiste {
		assertThrows(EdicionNoExiste.class, () -> {
			ICE.getEdicion("sadjfhlasjkdf");
		});
	}
}