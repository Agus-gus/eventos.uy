package test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

import excepciones.AsistenteNoExiste;
import excepciones.CodigoIncorrecto;
import excepciones.EdicionNoExiste;
import excepciones.PatrocinioNoExiste;
import excepciones.RegistroNoExiste;
import excepciones.RegistroYaExiste;
import excepciones.TipoRegistroNoExiste;
import excepciones.TipoRegistroSinCupo;
import excepciones.TipoRegistroYaExiste;
import excepciones.UsuarioNoExiste;
import logica.controladores.Factory;
import logica.controladores.IControladorEventos;
import logica.controladores.IControladorUsuarios;
import logica.datatypes.DTRegistro;
import logica.datatypes.DTTipoRegistro;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RegistroTest {

	private static IControladorUsuarios ICU;
	private static IControladorEventos ICE;

	@BeforeAll
	static void inicializar() {
		ICU = Factory.getIControladorUsuarios();
		ICE = Factory.getIControladorEventos();
	}

	@Test
	@Order(2)
	void RegistroBien()
			throws EdicionNoExiste, TipoRegistroNoExiste, AsistenteNoExiste, RegistroYaExiste,
			TipoRegistroSinCupo, UsuarioNoExiste, RegistroNoExiste {
		DTRegistro dt_registro = new DTRegistro();

		dt_registro.setEdicion("Web Summit 2026");
		dt_registro.setAsistente("sofirod");
		dt_registro.setCosto(100.0f);
		dt_registro.setTipoRegistro("General");
		dt_registro.setFechaAlta(LocalDate.now());

		try {
			ICU.registrarUsuarioAEvento(dt_registro);
		} catch (EdicionNoExiste e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (excepciones.TipoRegistroNoExiste e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (excepciones.AsistenteNoExiste e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (excepciones.RegistroYaExiste e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (excepciones.TipoRegistroSinCupo e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (PatrocinioNoExiste e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (CodigoIncorrecto e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		DTRegistro consulta = ICU.getRegistro("sofirod", "Web Summit 2026");

		assertEquals(consulta.getEdicion(), "Web Summit 2026");
		assertEquals(consulta.getAsistente(), "sofirod");
		assertEquals(consulta.getCosto(), 100.0f);
		assertEquals(consulta.getTipoRegistro(), "General");
	}

	@Test
	@Order(3)
	void EdicionNoExisteTest() {
		DTRegistro dt_registro = new DTRegistro();

		dt_registro.setEdicion("asdfaks");
		dt_registro.setAsistente("sofirod");
		dt_registro.setCosto(100.0f);
		dt_registro.setTipoRegistro("General");
		dt_registro.setFechaAlta(LocalDate.now());

		assertThrows(EdicionNoExiste.class, () -> {
			ICU.registrarUsuarioAEvento(dt_registro);
		});
	}
	
	@Test
	@Order(4)
	void TipoRegistroNoExiste() {
		DTRegistro dt_registro = new DTRegistro();

		dt_registro.setEdicion("Web Summit 2026");
		dt_registro.setAsistente("sofirod");
		dt_registro.setCosto(100.0f);
		dt_registro.setTipoRegistro("sadfka");
		dt_registro.setFechaAlta(LocalDate.now());

		assertThrows(TipoRegistroNoExiste.class, () -> {
			ICU.registrarUsuarioAEvento(dt_registro);
		});
	}

	@Test
	@Order(5)
	void AsistenteNoExiste() {
		DTRegistro dt_registro = new DTRegistro();

		dt_registro.setEdicion("Web Summit 2026");
		dt_registro.setAsistente("asdkfja");
		dt_registro.setCosto(100.0f);
		dt_registro.setTipoRegistro("General");
		dt_registro.setFechaAlta(LocalDate.now());

		assertThrows(AsistenteNoExiste.class, () -> {
			ICU.registrarUsuarioAEvento(dt_registro);
		});
	}

	@Test
	@Order(5)
	void RegistroYaExiste() {
		DTRegistro dt_registro = new DTRegistro();

		dt_registro.setEdicion("Web Summit 2026");
		dt_registro.setAsistente("sofirod");
		dt_registro.setCosto(100.0f);
		dt_registro.setTipoRegistro("General");
		dt_registro.setFechaAlta(LocalDate.now());

		assertThrows(RegistroYaExiste.class, () -> {
			ICU.registrarUsuarioAEvento(dt_registro);
		});
	}
	
	@Test
	@Order(6)
	void TipoRegistroSinCupo() {
		DTTipoRegistro dt_tipoRegistro = new DTTipoRegistro();
		
		dt_tipoRegistro.setCosto(100.0f);
		dt_tipoRegistro.setDescripcion("");
		dt_tipoRegistro.setEdicion("Web Summit 2026");
		dt_tipoRegistro.setNombre("tReg");
		dt_tipoRegistro.setCupo(0);
		
		try {
			ICE.altaTipoRegistro(dt_tipoRegistro);
		} catch (TipoRegistroYaExiste | EdicionNoExiste e) {}
		
		DTRegistro dt_registro = new DTRegistro();

		dt_registro.setEdicion("Web Summit 2026");
		dt_registro.setAsistente("andrearod");
		dt_registro.setCosto(100.0f);
		dt_registro.setTipoRegistro("tReg");
		dt_registro.setFechaAlta(LocalDate.now());
		
		assertThrows(TipoRegistroSinCupo.class, () -> {
			ICU.registrarUsuarioAEvento(dt_registro);
		});
	}
}
