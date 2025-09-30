package com.project.pom.test;

import com.project.pom.page.PrincipalPage;
import com.project.pom.utils.Utils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertEquals;

public class RegistrarFechaTest {

	private WebDriver driver;
	private PrincipalPage principalPage;

	/**
	 * Metodo que inicializa el navegador Chrome y abre la página indicada
	 */
	@Before
	public void iniciar() {
		driver = Utils.abrirNavegadorChrome("https://jqueryui.com/datepicker/");
		principalPage = new PrincipalPage(driver);
	}

	/**
	 * Metodo para ejecutar el test
	 */
	@Test
	public void test() {
		principalPage.cambiarSelector();
		principalPage.abrirCalendario();
		principalPage.seleccionarDia("15");
		principalPage.devolverSelector();

		// Validar que la fecha seleccionada es "09/15/2025" (ejemplo de formato MM/dd/yyyy)
		String fechaSeleccionada = principalPage.getSelectedDate();
		assertEquals("09/15/2025", fechaSeleccionada);
	}

	/**
	 * Método que se encarga de cerrar el navegador y liberar los recursos del WebDriver
	 *
	 */
	@After
	public void cerrar() {
		if (driver != null) {
			driver.quit();
		}
	}
}
