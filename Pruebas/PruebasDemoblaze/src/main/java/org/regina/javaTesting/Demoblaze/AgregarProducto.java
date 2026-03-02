package org.regina.javaTesting.Demoblaze;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AgregarProducto {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://www.demoblaze.com");

            // Agrega producto (Samsung galaxy s6)
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();

            // Valida alerta
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alerta detectada: " + alert.getText());
            alert.accept();

            // 3. Valida presencia en carrito
            driver.findElement(By.id("cartur")).click();
            boolean isPresent = wait.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.id("tbodyid"), "Samsung galaxy s6"));

            System.out.println("TC-CART-01: " + (isPresent ? "PASSED" : "FAILED"));

        } finally {
            driver.quit();
        }
    }
}