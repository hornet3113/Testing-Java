package org.regina.javaTesting.Demoblaze;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AgregarMúltiplesProductos {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://www.demoblaze.com");
            String[] productos = {"Samsung galaxy s6", "Nokia lumia 1520"};

            for (String prod : productos) {
                wait.until(ExpectedConditions.elementToBeClickable(By.linkText(prod))).click();
                wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
                wait.until(ExpectedConditions.alertIsPresent()).accept();
                driver.findElement(By.id("nava")).click();
            }

            driver.findElement(By.id("cartur")).click();

            //Validación en el carrito
            wait.until(ExpectedConditions.presenceOfElementLocated(By.className("success")));
            int count = driver.findElements(By.className("success")).size();

            System.out.println("Productos en carrito: " + count);
            System.out.println("TC-CART-02: " + (count == 2 ? "PASSED" : "FAILED"));

        } finally {
            driver.quit();
        }
    }

}