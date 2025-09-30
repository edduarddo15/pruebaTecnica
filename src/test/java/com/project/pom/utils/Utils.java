package com.project.pom.utils;

import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utils {

	private WebDriver driver;

	/**
	 * Metodo constructor
	 * @param driver
	 */
	public Utils(WebDriver driver) {
		this.driver = driver;
	}

	/**
	 * Método estático para abrir navegador Chrome
	 * @param url
	 * @return
	 */
	public static WebDriver abrirNavegadorChrome(String url) {
		System.setProperty("webdriver.chrome.driver", ".\\src\\test\\resources\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		return driver;
	}

	/**
	 * Metodo que devuelve un único elemento
	 * @param locator
	 * @return
	 */
	public WebElement findElement(By locator) {
		return driver.findElement(locator);
	}

	/**
	 * Metodo que devuelve una lista de elementos
	 * @param locator
	 * @return
	 */
	public List<WebElement> findElements(By locator) {
		return driver.findElements(locator);
	}

	/**
	 * Metodo que obtiene el texto visible de un elemento
 	 * @param element
	 * @return
	 */
	public String getText(WebElement element) {
		return element.getText();
	}

	/**
	 * Metodo que obtiene el texto visible de un elemento
	 * @param locator
	 * @return
	 */
	public String getText(By locator) {
		return findElement(locator).getText();
	}

	/**
	 * Metodo para escribir texto en un elemento de tipo input
	 * @param inputText
	 * @param locator
	 */
	public void type(String inputText, By locator) {
		findElement(locator).sendKeys(inputText);
	}

	/**
	 * Metodo que realiza click en un elemento
	 * @param locator
	 */
	public void click(By locator) {
		findElement(locator).click();
	}

	/**
	 * Metodo para verificar si un elemento está presente y visible en la página
	 * @param locator
	 * @return
	 */
	public Boolean isDisplayed(By locator) {
		try {
			return driver.findElement(locator).isDisplayed();
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return false;
		}
	}

	/**
	 * Metodo para crear una espera explícita
	 * @param wait
	 * @param polling
	 */
	public void waitForLoading(Integer wait, Integer polling) {
		new WebDriverWait(driver, wait, polling);
	}

	/**
	 * Navega a la URL especificada en el navegador abierto
	 * @param url
	 */
	public void visit(String url) {
		driver.get(url);
	}

	/**
	 * Metodo que cambia el contexto del driver al iframe
	 * @param locator
	 */
	public void switchToFrame(By locator) {
		WebElement iframe = findElement(locator);
		driver.switchTo().frame(iframe);
	}

	/**
	 * Metodo que cambia el contexto del driver y lo vuelve al contenido principal
	 */
	public void switchToDefaultContent() {
		driver.switchTo().defaultContent();
	}
}
