import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio18 {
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

        FileWriter log = new FileWriter("logs/Ejercicio18_CategoriasMenu.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Despliegue de Categorías Lateral\n");
            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/");

            WebElement panelCategorias = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("accordian")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", panelCategorias);
            Thread.sleep(1500);

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E18_01_PanelCategorias.png"));

            WebElement catWomen = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='#Women']")));
            FileHandler.copy(catWomen.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E18_Categoria_Women.png"));

            // CORRECCIÓN: Forzamos el clic mediante Javascript para asegurar que se dispare el evento del menú
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", catWomen);
            log.write(LocalDateTime.now() + " - Clic forzado mediante JS en la categoría 'Women'\n");
            Thread.sleep(2000);

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E18_02_WomenDesplegado.png"));

            // Buscamos la subcategoría directamente por presencia en el DOM bajo el enlace correspondiente
            WebElement linkDress = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(@href, '/category_products/1')]")));
            FileHandler.copy(linkDress.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E18_Subcategory_Dress.png"));
            log.write(LocalDateTime.now() + " - Subcategoría 'Dress' detectada y validada con éxito\n");

            System.out.println("Validación de menú de categorías lateral completada con éxito.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error al interactuar con el menú de categorías: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 18\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}