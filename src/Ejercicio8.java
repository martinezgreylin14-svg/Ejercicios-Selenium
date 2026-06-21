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

public class Ejercicio8{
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

        FileWriter log = new FileWriter("logs/Ejercicio8_FiltradoCategoria.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Filtrado por categoría\n");
            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");
            log.write(LocalDateTime.now() + " - Página inicial de Demoblaze cargada correctamente\n");
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E8_01_PaginaInicial.png"));

            WebElement catLaptops = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Laptops")));
            FileHandler.copy(catLaptops.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E8_Enlace_Categoria.png"));

            catLaptops.click();
            log.write(LocalDateTime.now() + " - Categoría seleccionada: Laptops\n");

            Thread.sleep(2000);
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E8_02_CategoriaSeleccionada.png"));

            List<WebElement> productos = driver.findElements(By.className("card-block"));
            log.write(LocalDateTime.now() + " - Cantidad de productos visibles en la categoría Laptops: " + productos.size() + "\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E8_03_ProductosMostrados.png"));

            if (!productos.isEmpty()) {
                WebElement primeraTarjeta = productos.get(0);
                FileHandler.copy(primeraTarjeta.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E8_Tarjeta_Producto.png"));
            }

            System.out.println("Filtrado por categoría verificado con éxito.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error al procesar el filtrado de categorías: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 8\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}