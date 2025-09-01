package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

import excepciones.EdicionNoExiste;
import excepciones.TipoRegistroNoExiste;
import excepciones.TipoRegistroYaExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.datatypes.DTTipoRegistro;

import static org.junit.jupiter.api.Assertions.*;

public class TipoRegistroTest {

	private static IControladorEventos ICE;
	
	@BeforeAll
	static void initialize() {
		ICE = Factory.getIControladorEventos();
	}
	
	@Test
	@Order(2)
	void TipoRegistroBien() throws TipoRegistroYaExiste, EdicionNoExiste, TipoRegistroNoExiste {
		DTTipoRegistro dt_tipoRegistro = new DTTipoRegistro();
		
		dt_tipoRegistro.setEdicion("Montevideo Rock 2025");
		dt_tipoRegistro.setNombre("tipoRegistro");
		dt_tipoRegistro.setDescripcion("desc");
		dt_tipoRegistro.setCosto(100.0f);
		dt_tipoRegistro.setCupo(10);
		
		ICE.altaTipoRegistro(dt_tipoRegistro);
		
		DTTipoRegistro consulta = ICE.getTipoRegistro("Montevideo Rock 2025", "tipoRegistro");
		
		assertEquals(consulta.getEdicion(), "Montevideo Rock 2025");
		assertEquals(consulta.getNombre(), "tipoRegistro");
		assertEquals(consulta.getDescripcion(), "desc");
		assertEquals(consulta.getCosto(), 100.0f);
		assertEquals(consulta.getCupos(), 10);
	}
	
	@Test
	@Order(3)
	void TipoRegistroYaExiste() {
		DTTipoRegistro dt_tipoRegistro = new DTTipoRegistro();
		
		dt_tipoRegistro.setEdicion("Montevideo Rock 2025");
		dt_tipoRegistro.setNombre("tipoRegistro");
		dt_tipoRegistro.setDescripcion("desc");
		dt_tipoRegistro.setCosto(100.0f);
		dt_tipoRegistro.setCupo(10);
		
		assertThrows(TipoRegistroYaExiste.class, () -> {
			ICE.altaTipoRegistro(dt_tipoRegistro);
		});
	}

	@Test
	@Order(4)
	void EdicionNoExiste() {
		DTTipoRegistro dt_tipoRegistro = new DTTipoRegistro();
		
		dt_tipoRegistro.setEdicion("kjasdhfkljas");
		dt_tipoRegistro.setNombre("tipoRegistro1");
		dt_tipoRegistro.setDescripcion("desc");
		dt_tipoRegistro.setCosto(100.0f);
		dt_tipoRegistro.setCupo(10);
		
		assertThrows(EdicionNoExiste.class, () -> {
			ICE.altaTipoRegistro(dt_tipoRegistro);
		});
	}

	@Test
	@Order(5)
	void TipoRegistroNoExiste () {
		assertThrows(TipoRegistroNoExiste.class, () -> {
			DTTipoRegistro consulta = ICE.getTipoRegistro("Montevideo Rock 2025", "poiasdf");
		});
	}

	@Test
	@Order(6)
	void EdicionNoExiste2() {
		assertThrows(EdicionNoExiste.class, () -> {
			DTTipoRegistro consulta = ICE.getTipoRegistro("pipipupu", "tipoRegistro");
		});
	}
}
