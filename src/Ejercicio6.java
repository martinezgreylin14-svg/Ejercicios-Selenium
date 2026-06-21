import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio6 {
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

        FileWriter log = new FileWriter("logs/Ejercicio6_FormularioContacto.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Formulario de contacto\n");
            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/");
            wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Contact us"))).click();
            log.write(LocalDateTime.now() + " - Navegación a la sección Contact Us completada\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E6_01_PaginaDeContacto.png"));

            WebElement nombre = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
            WebElement email = driver.findElement(By.name("email"));
            WebElement asunto = driver.findElement(By.name("subject"));
            WebElement mensaje = driver.findElement(By.name("message"));
            WebElement btnEnviar = driver.findElement(By.name("submit"));

            FileHandler.copy(nombre.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E6_Campo_Nombre.png"));
            FileHandler.copy(email.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E6_Campo_Email.png"));
            FileHandler.copy(asunto.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E6_Campo_Asunto.png"));
            FileHandler.copy(mensaje.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E6_Campo_Mensaje.png"));
            FileHandler.copy(btnEnviar.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E6_Boton_Enviar.png"));

            nombre.sendKeys("Pruebas QA");
            log.write(LocalDateTime.now() + " - Campo nombre diligenciado\n");

            email.sendKeys("qa_automation@test.com");
            log.write(LocalDateTime.now() + " - Campo email diligenciado\n");

            asunto.sendKeys("Soporte Técnico Especializado");
            log.write(LocalDateTime.now() + " - Campo asunto diligenciado\n");

            mensaje.sendKeys("Envío automático de datos de prueba para validación de formulario.");
            log.write(LocalDateTime.now() + " - Campo mensaje diligenciado\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E6_02_FormularioLleno.png"));

            btnEnviar.click();
            log.write(LocalDateTime.now() + " - Envío de formulario solicitado\n");

            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            log.write(LocalDateTime.now() + " - Confirmación de alerta de envío aceptada\n");

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("status")));
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E6_03_MensajeFinal.png"));

            System.out.println("Formulario de contacto procesado correctamente.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error en el flujo del formulario: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 6\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}