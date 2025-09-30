package com.project.pom.page;

import com.project.pom.utils.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PrincipalPage {

    private WebDriver driver;
    private Utils utils;

    // Selectores
    public By ifrIframe = By.cssSelector("iframe.demo-frame");
    public By inpDatePicker = By.id("datepicker");
    public By btnNextMonth = By.cssSelector(".ui-datepicker-next");

    /**
     * Metodo Constructor
     * @param driver
     */
    public PrincipalPage(WebDriver driver) {
        this.driver = driver;
        this.utils = new Utils(driver);
    }

    /**
     * Metodo que cambia el contexto del iframe del datepicker
     */
    public void cambiarSelector() {
        utils.switchToFrame(ifrIframe);
    }

    /**
     * Metodo que vuelve al contenido principal
     */
    public void devolverSelector() {
        utils.switchToDefaultContent();
    }

    /**
     * Metodo que da click en input datepicker para abrir calendario
     */
    public void abrirCalendario() {
        utils.click(inpDatePicker);
    }

    /**
     * Metodo para seleccionar un día en calendario
     * @param day
     */
    public void seleccionarDia(String day) {
        By dayLocator = By.xpath("//a[text()='" + day + "']");
        utils.click(dayLocator);
    }

    /**
     * Metodo que obtiene la fecha seleccionada
     * @return
     */
    public String getSelectedDate() {
        return utils.findElement(inpDatePicker).getAttribute("value");
    }

    /**
     * Método que obtiene el texto que muestra el mes y año actual mostrado en el calendario
     * @return
     */
    public String getCurrentMonthYear() {
        return utils.findElement(By.cssSelector(".ui-datepicker-title")).getText();
    }

    /**
     * Método que realiza clic en el botón para avanzar al siguiente mes
     */
    public void clickNextMonth() {
        utils.click(btnNextMonth);
    }

    /**
     * Metodo utilizado para obtener fecha esperada en formato MM/dd/yyyy al seleccionar día del mes siguiente
     * @param dia
     * @return
     */
    public String obtenerFechaMesSiguiente(String dia) {
        java.time.LocalDate hoy = java.time.LocalDate.now();
        java.time.LocalDate mesSiguiente = hoy.plusMonths(1).withDayOfMonth(Integer.parseInt(dia));
        java.time.format.DateTimeFormatter formato = java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return mesSiguiente.format(formato);
    }
}
