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

public class Ejercicio2{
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

        FileWriter log = new FileWriter("logs/Ejercicio2_BusquedaProducto.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba de Búsqueda de Producto\n");
            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/products");
            log.write(LocalDateTime.now() + " - Página de productos abierta correctamente\n");
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E2_01_PaginaProductos.png"));

            WebElement txtBusqueda = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            FileHandler.copy(txtBusqueda.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E2_Campo_Busqueda.png"));

            String productoABuscar = "Dress";
            txtBusqueda.sendKeys(productoABuscar);
            log.write(LocalDateTime.now() + " - Búsqueda realizada para el término: " + productoABuscar + "\n");

            WebElement btnBuscar = driver.findElement(By.id("submit_search"));
            FileHandler.copy(btnBuscar.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E2_Boton_Buscar.png"));
            btnBuscar.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(), 'Searched Products')]")));
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E2_02_ResultadoBusqueda.png"));

            List<WebElement> productos = driver.findElements(By.className("single-products"));

            if (!productos.isEmpty()) {
                log.write(LocalDateTime.now() + " - Resultados encontrados de manera exitosa en la interfaz\n");
                WebElement primerProducto = productos.get(0);
                FileHandler.copy(primerProducto.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E2_Tarjeta_Producto.png"));
                FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E2_03_ProductoEncontrado.png"));
                System.out.println("Búsqueda exitosa con resultados visibles.");
            } else {
                log.write(LocalDateTime.now() + " - La búsqueda no arrojó resultados válidos\n");
                System.out.println("No se detectaron productos en la sección.");
            }

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error crítico en el flujo: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 2\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}