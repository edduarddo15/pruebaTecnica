package com.project.pom.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestIframe {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","ruta/chromedriver");
        WebDriver driver = new ChromeDriver();

        driver.get("https://jqueryui.com/datepicker/");
        WebElement iframe = driver.findElement(By.cssSelector("iframe.demo-frame"));
        driver.switchTo().frame(iframe);

        WebElement inputDate = driver.findElement(By.id("datepicker"));
        inputDate.click();

        driver.switchTo().defaultContent();
        driver.quit();
    }
}

