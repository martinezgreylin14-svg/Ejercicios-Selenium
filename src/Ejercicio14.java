import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio14 {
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

        FileWriter log = new FileWriter("logs/Ejercicio14_EliminarProducto.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Eliminar producto del carrito\n");
            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");

            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]"))).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            log.write(LocalDateTime.now() + " - Producto agregado temporalmente para la prueba\n");

            driver.findElement(By.id("cartur")).click();

            WebElement btnDelete = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Delete')]")));
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E14_01_CarritoConProducto.png"));
            FileHandler.copy(btnDelete.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E14_Enlace_Delete.png"));

            btnDelete.click();
            log.write(LocalDateTime.now() + " - Clic en la opción Delete para remover el producto\n");

            wait.until(ExpectedConditions.stalenessOf(btnDelete));
            Thread.sleep(1500);

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E14_02_CarritoVaciado.png"));
            log.write(LocalDateTime.now() + " - Confirmación visual de producto eliminado del listado\n");

            System.out.println("Eliminación de producto del carrito verificada con éxito.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error al remover el producto del carrito: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 14\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}