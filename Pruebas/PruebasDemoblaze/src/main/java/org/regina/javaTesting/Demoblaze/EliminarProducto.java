package org.regina.javaTesting.Demoblaze;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class EliminarProducto {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://www.demoblaze.com");
            // Agregar producto
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();

            // Eliminar
            driver.findElement(By.id("cartur")).click();
            WebElement deleteLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Delete")));
            deleteLink.click();

            // Valida que se elimina
            boolean disappeared = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//td[contains(text(),'Samsung galaxy s6')]")));

            System.out.println("TC-CART-03: " + (disappeared ? "PASSED" : "FAILED"));

        } finally {
            driver.quit();
        }
    }
}