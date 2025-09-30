package com.project.pom.test;

import com.project.pom.page.PrincipalPage;
import com.project.pom.utils.Utils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertEquals;

public class SeleccionarFechaMesDiferenteTest {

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
    public void elegirFechaMesSiguiente() {
        principalPage.cambiarSelector();
        principalPage.abrirCalendario();
        principalPage.clickNextMonth();
        principalPage.seleccionarDia("10");
        principalPage.devolverSelector();
        // Validar la fecha con formato esperado (ejemplo: MM/dd/yyyy)
        String fechaEsperada = principalPage.obtenerFechaMesSiguiente("10");
        String fechaSeleccionada = principalPage.getSelectedDate();

        assertEquals(fechaEsperada, fechaSeleccionada);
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
