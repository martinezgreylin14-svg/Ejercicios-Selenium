import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio5{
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

        FileWriter log = new FileWriter("logs/Ejercicio5_DosProductos.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Agregar dos productos al carrito\n");
            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");

            WebElement prod1 = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6")));
            FileHandler.copy(prod1.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E5_Nombre_Producto1.png"));
            prod1.click();

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]"))).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            log.write(LocalDateTime.now() + " - Producto agregado: Samsung galaxy s6\n");
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E5_01_Producto1.png"));

            driver.findElement(By.id("nava")).click();

            WebElement prod2 = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Nokia lumia 1520")));
            FileHandler.copy(prod2.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E5_Nombre_Producto2.png"));
            prod2.click();

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]"))).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            log.write(LocalDateTime.now() + " - Producto agregado: Nokia lumia 1520\n");
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E5_02_Producto2.png"));

            driver.findElement(By.id("cartur")).click();

            WebElement total = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("totalp")));
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E5_03_CarritoConAmbos.png"));
            FileHandler.copy(total.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E5_Total_Carrito.png"));

            log.write(LocalDateTime.now() + " - Carrito cargado exitosamente con ambos elementos, Total: " + total.getText() + "\n");
            System.out.println("Validación de dos productos en el carrito completada.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Fallo en el flujo de adición: " + e.getMessage() + "\n");
            System.err.println("Error en la prueba: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 5\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}