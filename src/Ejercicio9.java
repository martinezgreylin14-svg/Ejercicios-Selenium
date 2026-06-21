import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class Ejercicio9{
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

        FileWriter log = new FileWriter("logs/Ejercicio9_ProductosVisibles.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Validación de productos visibles\n");
            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/products");
            log.write(LocalDateTime.now() + " - Navegación a la sección de productos exitosa\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E9_01_PantallaCompletaProductos.png"));

            List<WebElement> tarjetas = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("product-image-wrapper")));
            log.write(LocalDateTime.now() + " - Productos detectados en la interfaz: " + tarjetas.size() + "\n");

            int limiteCapturas = Math.min(tarjetas.size(), 3);
            for (int i = 0; i < limiteCapturas; i++) {
                WebElement producto = tarjetas.get(i);
                FileHandler.copy(producto.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E9_Tarjeta_Individual_" + (i + 1) + ".png"));
            }

            log.write(LocalDateTime.now() + " - Capturas individuales de los primeros " + limiteCapturas + " productos guardadas\n");
            System.out.println("Validación de productos visibles completada.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error al validar la visibilidad de productos: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 9\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}