package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

import excepciones.EventoNoExiste;
import excepciones.EventoYaExiste;

import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTEvento;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EventoTest {
	
	private static IControladorEventos ICE;

	@BeforeAll
	static void initialize() {
		ICE = Factory.getIControladorEventos();
	}
	
	@Test
	@Order(2)
	void EventoBien() throws EventoYaExiste, EventoNoExiste {
		DTEvento dt_evento = new DTEvento();

		dt_evento.setNombre("evento");
		dt_evento.setSigla("e");
		dt_evento.setFechaAlta(LocalDate.of(1, 1, 1));
		dt_evento.setDescripcion("descripcion");
		dt_evento.setImage("imagen.png");
		
		List<String> cats = new ArrayList<String>();
		cats.add("Deporte");
		dt_evento.setCategorias(cats);
		
		ICE.altaEvento(dt_evento);
		
		DTEvento consulta = ICE.getEvento("evento");
		
		assertEquals(consulta.getNombre(), "evento");
		assertEquals(consulta.getSigla(), "e");
		assertEquals(consulta.getFechaAlta().toString(), "0001-01-01");
		assertEquals(consulta.getDescripcion(), "descripcion");
		assertTrue(consulta.getCategorias().contains("Deporte"));
		assertEquals(consulta.getImage(), "imagen.png");
	}
	
	@Test
	@Order(3)
	void EventoYaExiste() {
		DTEvento dt_evento = new DTEvento();

		dt_evento.setNombre("evento");
		dt_evento.setSigla("e");
		dt_evento.setFechaAlta(LocalDate.of(1, 1, 1));
		dt_evento.setDescripcion("decripcion");
		
		List<String> cats = new ArrayList<String>();
		cats.add("Deporte");
		dt_evento.setCategorias(cats);
		
		assertThrows(EventoYaExiste.class, () -> {
			ICE.altaEvento(dt_evento);
		});
	}
	
	@Test
	@Order(4)
	void EventoNoExiste() {
		assertThrows(EventoNoExiste.class, () -> {
			ICE.getEvento("asldjf");
		});
	}

	/*
	 * TODO: No esta implementada la excepcion. 
	 * Si bien nunca deberia ocurrir seria bueno manejar el caso.
	 * 
	 * @Test
	 * @Order(5)
	 * void CategoriaNoExiste() {
	 * }
	 */
}
