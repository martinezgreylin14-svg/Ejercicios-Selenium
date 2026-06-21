import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio12 {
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

        FileWriter log = new FileWriter("logs/Ejercicio12_DatosIncompletos.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Formulario de Compra Incompleto\n");
            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");

            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]"))).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();

            driver.findElement(By.id("cartur")).click();

            // Esperar y capturar el botón antes de avanzar
            WebElement btnPlace = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Place Order')]")));
            FileHandler.copy(btnPlace.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E12_Boton_PlaceOrder.png"));
            btnPlace.click();

            WebElement inputName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
            inputName.sendKeys("Usuario Prueba Sin Tarjeta");
            log.write(LocalDateTime.now() + " - Nombre ingresado, omitiendo campo obligatorio de tarjeta de crédito\n");

            WebElement modalForm = driver.findElement(By.id("orderModal"));
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E12_01_FormularioIncomplete.png"));
            FileHandler.copy(modalForm.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E12_Modal_Formulario.png"));

            driver.findElement(By.xpath("//button[contains(text(),'Purchase')]")).click();
            log.write(LocalDateTime.now() + " - Intento de envío de formulario incompleto\n");

            // CORRECCIÓN AQUÍ: Primero interceptamos la alerta, no intentamos hacer captura de pantalla antes
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alertaNativa = driver.switchTo().alert();
            log.write(LocalDateTime.now() + " - Alerta de validación web interceptada: " + alertaNativa.getText() + "\n");
            alertaNativa.accept();

            System.out.println("Validación de campos obligatorios incompleta ejecutada con éxito.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error en la validación del formulario de checkout: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 12\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}