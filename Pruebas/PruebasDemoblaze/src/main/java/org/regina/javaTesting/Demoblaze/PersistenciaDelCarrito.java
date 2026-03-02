package org.regina.javaTesting.Demoblaze;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PersistenciaDelCarrito {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://www.demoblaze.com");
            // Agregar producto
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();

            // Refresh
            driver.navigate().refresh();

            // Ir al carrito y validar que sigue ahí
            driver.findElement(By.id("cartur")).click();
            WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//td[contains(text(),'Samsung galaxy s6')]")));

            System.out.println("TC-CART-04: " + (product.isDisplayed() ? "PASSED" : "FAILED"));

        } finally {
            driver.quit();
        }
    }
}