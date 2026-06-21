import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio15 {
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

        FileWriter log = new FileWriter("logs/Ejercicio15_SuscripcionFooter.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Suscripción en Footer\n");
            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/");

            WebElement footer = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("footer")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", footer);
            log.write(LocalDateTime.now() + " - Desplazamiento hacia el pie de página realizado\n");

            WebElement inputSub = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("susbscribe_email")));
            WebElement btnSub = driver.findElement(By.id("subscribe"));

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E15_01_SeccionFooter.png"));
            FileHandler.copy(inputSub.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E15_Campo_Suscripcion.png"));
            FileHandler.copy(btnSub.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E15_Boton_Suscripcion.png"));

            inputSub.sendKeys("correo_prueba@suscripcion.com");
            log.write(LocalDateTime.now() + " - Dirección de correo electrónico ingresada\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E15_02_CorreoIngresado.png"));

            btnSub.click();
            log.write(LocalDateTime.now() + " - Formulario de suscripción enviado\n");

            WebElement mensajeExito = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("success-subscribe")));
            log.write(LocalDateTime.now() + " - Notificación de éxito detectada: " + mensajeExito.getText() + "\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E15_03_MensajeExito.png"));
            FileHandler.copy(mensajeExito.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E15_Alerta_Exito.png"));

            System.out.println("Validación de suscripción en footer completada con éxito.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error durante el proceso de suscripción: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 15\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}