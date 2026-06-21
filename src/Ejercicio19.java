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

public class Ejercicio19 {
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

        FileWriter log = new FileWriter("logs/Ejercicio19_MarcasMenu.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Validación de Marcas en Menú Lateral\n");
            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/products");

            WebElement panelMarcas = wait.until(ExpectedConditions.presenceOfElementLocated(By.className("brands_products")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", panelMarcas);
            Thread.sleep(1500);

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E19_01_PanelMarcas.png"));

            List<WebElement> marcas = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[@class='brands-name']//ul[@class='nav nav-pills nav-stacked']//li//a")
            ));

            log.write(LocalDateTime.now() + " - Cantidad de marcas detectadas en el menú lateral: " + marcas.size() + "\n");

            int limiteMarcas = Math.min(marcas.size(), 3);
            for (int i = 0; i < limiteMarcas; i++) {
                WebElement marca = marcas.get(i);
                FileHandler.copy(marca.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E19_Marca_Individual_" + (i + 1) + ".png"));

                String textoMarca = marca.getText().replaceAll("\\n", " ").trim();
                log.write(LocalDateTime.now() + " - Marca " + (i + 1) + " visible y estructurada: " + textoMarca + "\n");
            }

            System.out.println("Validación de sección de marcas en menú lateral completada con éxito.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error al validar el menú lateral de marcas: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 19\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}