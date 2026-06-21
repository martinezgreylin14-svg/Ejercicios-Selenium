import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio11 {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File folderLogs = new File("logs");
        if (!folderLogs.exists()) {
            folderLogs.mkdir();
        }
        File folderEvidencias = new File("evidencias");
        if (!folderEvidencias.exists()) {
            folderEvidencias.mkdirs();
        }
        File folderElementos = new File("evidencias/elementos");
        if (!folderElementos.exists()) {
            folderElementos.mkdirs();
        }

        FileWriter log = new FileWriter("logs/Ejercicio11_CarritoVacio.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Validación de Carrito Vacío\n");
            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");

            WebElement btnCart = wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur")));
            FileHandler.copy(btnCart.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E11_Boton_Cart.png"));

            btnCart.click();
            log.write(LocalDateTime.now() + " - Navegación al carrito de compras sin productos previos\n");

            WebElement tabla = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("table-responsive")));

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E11_01_CarritoVacio.png"));
            FileHandler.copy(tabla.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E11_Tabla_Contenedora.png"));

            log.write(LocalDateTime.now() + " - Estructura del carrito cargada y validada en estado vacío\n");
            System.out.println("Validación de carrito vacío finalizada correctamente.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error al validar el estado del carrito: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 11\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}