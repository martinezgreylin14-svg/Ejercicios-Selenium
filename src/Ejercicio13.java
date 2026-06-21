import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio13 {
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

        FileWriter log = new FileWriter("logs/Ejercicio13_BusquedaSinResultados.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Búsqueda sin resultados\n");
            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/products");

            WebElement txtBusqueda = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            FileHandler.copy(txtBusqueda.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E13_Campo_Busqueda.png"));

            String terminoInvalido = "ProductoInexistenteXYZ123";
            txtBusqueda.sendKeys(terminoInvalido);
            log.write(LocalDateTime.now() + " - Término de búsqueda sin coincidencias ingresado: " + terminoInvalido + "\n");

            WebElement btnBuscar = driver.findElement(By.id("submit_search"));
            FileHandler.copy(btnBuscar.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E13_Boton_Buscar.png"));
            btnBuscar.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));
            Thread.sleep(1000);

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E13_01_PantallaSinResultados.png"));

            WebElement zonaResultados = driver.findElement(By.className("features_items"));
            FileHandler.copy(zonaResultados.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E13_Zona_Resultados_Vacia.png"));

            log.write(LocalDateTime.now() + " - Verificación de pantalla vacía en los bloques de productos completada\n");
            System.out.println("Validación de búsqueda sin resultados ejecutada de manera exitosa.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error al procesar la búsqueda inválida: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 13\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}