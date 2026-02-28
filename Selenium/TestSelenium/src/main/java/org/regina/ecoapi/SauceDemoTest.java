package org.regina.ecoapi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class SauceDemoTest {
    public static void main(String[] args) {
        // Configuración inicial
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/");

            // Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Validar entrada
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("inventory_container")));
            System.out.println("Login exitoso. Título: " + driver.getTitle());

            // Seleccionar los primeros 4 productos
            List<WebElement> buttons = driver.findElements(By.className("btn_inventory"));

            for (int i = 0; i < 4; i++) {
                String productName = driver.findElements(By.className("inventory_item_name")).get(i).getText();
                String price = driver.findElements(By.className("inventory_item_price")).get(i).getText();

                buttons.get(i).click();
                System.out.println("Agregado: " + productName + " | Precio: " + price);
            }

            // Validar carrito
            String cartBadge = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.className("shopping_cart_badge"))).getText();

            if (cartBadge.equals("4")) {
                System.out.println("Éxito: Se han agregado " + cartBadge + " productos al carrito.");
            }

        } catch (Exception e) {
            System.err.println("Error durante la ejecución: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}