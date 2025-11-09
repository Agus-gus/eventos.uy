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
import java.util.Arrays;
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
	void listarDTEventos() {
	    List<DTEvento> eventos = ICE.listarDTEventos();
	    
	    assertNotNull(eventos);
	    
	    assertEquals(8, eventos.size(), "Deberia haber exactamente 7 eventos cargados");
	    
	    String[] nombre_ev = {
	        "Conferencia de Tecnología", "Feria del Libro", "Montevideo Rock",
	        "Maratón de Montevideo", "Montevideo Comics", "Expointer Uruguay",
	        "Montevideo Fashion Week", "Global",
	    };
	    
	    String[] sigla_ev = {
	        "CONFTEC", "FERLIB", "MONROCK", "MARATON",
	        "COMICS", "EXPOAGRO", "MFASHION", "GBL",
	    };
	    
	    String[] desc_ev = {
	        "Evento sobre innovación tecnológica", "Encuentro anual de literatura",
	        "Festival de rock con artistas nacionales e internacionales", "Aventureros en grupo",
	        "Competencia deportiva anual en la capital", "Convención de historietas, cine y cultura geek",
	        "Exposición internacional agropecuaria y ganadera", "Pasarela de moda uruguaya e internacional",
	    };
	    
	    for (DTEvento evento : eventos) {
	        assertNotNull(evento);
	        assertNotNull(evento.getNombre());
	        assertNotNull(evento.getDescripcion());
	        assertNotNull(evento.getSigla());
	        assertNotNull(evento.getFechaAlta());
	        
	        assertTrue(Arrays.asList(nombre_ev).contains(evento.getNombre()),
	                   "El evento " + evento.getNombre() + " deberia estar en los datos cargados");
	        assertTrue(Arrays.asList(sigla_ev).contains(evento.getSigla()),
	                   "La sigla " + evento.getSigla() + " deberia estar en los datos cargados");
	        assertTrue(Arrays.asList(desc_ev).contains(evento.getDescripcion()),
	                   "La descripcion deberia estar en los datos cargados");
	    }
	    
	    boolean foundMaraton = false;
	    for (DTEvento evento : eventos) {
	        if (evento.getNombre().equals("Maratón de Montevideo")) {
	            foundMaraton = true;
	            assertEquals("Maratón de Montevideo", evento.getNombre());
	            assertEquals("MARATON", evento.getSigla());
	            assertEquals("Competencia deportiva anual en la capital", evento.getDescripcion());
	            assertEquals("2022-01-01", evento.getFechaAlta().toString());
	            
	            assertNotNull(evento.getEdiciones());
	            assertTrue(evento.getEdiciones().size() >= 3, 
	                       "Maratón de Montevideo deberia tener al menos 3 ediciones");
	            
	            List<String> ediciones = evento.getEdiciones();
	            assertTrue(ediciones.contains("Maratón de Montevideo 2025"));
	            assertTrue(ediciones.contains("Maratón de Montevideo 2024"));
	            assertTrue(ediciones.contains("Maratón de Montevideo 2022"));
	            
	            assertNotNull(evento.getCategorias());
	            assertTrue(evento.getCategorias().size() > 0, 
	                       "El evento deberia tener al menos una categoria");
	            
	            break;
	        }
	    }
	    assertTrue(foundMaraton, "Deberia encontrar el evento 'Maratón de Montevideo'");
	    
	    boolean foundComics = false;
	    for (DTEvento evento : eventos) {
	        if (evento.getNombre().equals("Montevideo Comics")) {
	            foundComics = true;
	            assertEquals("COMICS", evento.getSigla());
	            assertEquals("Convención de historietas, cine y cultura geek", evento.getDescripcion());
	            
	            List<String> ediciones = evento.getEdiciones();
	            assertTrue(ediciones.contains("Montevideo Comics 2024"));
	            assertTrue(ediciones.contains("Montevideo Comics 2025"));
	            
	            break;
	        }
	    }
	    assertTrue(foundComics, "Deberia encontrar el evento 'Montevideo Comics'");
	    
	    List<String> nombresEventos = ICE.listarEventos();
	    assertEquals(nombresEventos.size(), eventos.size(), 
	                 "listarDTEventos y listarEventos deberian retornar la misma cantidad");
	    
	    for (DTEvento evento : eventos) {
	        assertNotNull(evento.getNombre(), "Todos los eventos deben tener nombre");
	        assertNotNull(evento.getDescripcion(), "Todos los eventos deben tener descripcion");
	        assertNotNull(evento.getSigla(), "Todos los eventos deben tener sigla");
	        assertNotNull(evento.getFechaAlta(), "Todos los eventos deben tener fecha de alta");
	        assertNotNull(evento.getImage(), "Todos los eventos deben tener imagen");
	        assertNotNull(evento.getCategorias(), "Todos los eventos deben tener categorias");
	        assertNotNull(evento.getEdiciones(), "Todos los eventos deben tener ediciones");
	    }
	}
	
	@Test
	@Order(3)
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
	@Order(4)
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
	@Order(5)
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
