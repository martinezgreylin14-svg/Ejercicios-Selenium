import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio3 {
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

        FileWriter log = new FileWriter("logs/Ejercicio3_LoginIncorrecto.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Validación de login incorrecto\n");
            driver.manage().window().maximize();

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            log.write(LocalDateTime.now() + " - Página de login de OrangeHRM cargada\n");

            WebElement user = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            WebElement pass = driver.findElement(By.name("password"));
            WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E3_01_PantallaInicialLogin.png"));
            FileHandler.copy(user.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E3_Campo_Usuario.png"));
            FileHandler.copy(pass.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E3_Campo_Contrasena.png"));
            FileHandler.copy(btnLogin.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E3_Boton_Login.png"));

            user.sendKeys("UsuarioErroneo");
            pass.sendKeys("ClaveFalsa123");
            log.write(LocalDateTime.now() + " - Ingreso de credenciales inválidas realizado\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E3_02_FormularioDiligenciado.png"));

            btnLogin.click();
            log.write(LocalDateTime.now() + " - Intento de inicio de sesión enviado\n");

            WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("oxd-alert-content-text")));
            log.write(LocalDateTime.now() + " - Error de autenticación detectado en pantalla: " + errorMsg.getText() + "\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E3_03_MensajeDeError.png"));
            FileHandler.copy(errorMsg.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E3_Mensaje_Error.png"));

            System.out.println("Validación de error en login ejecutada exitosamente.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Excepción en el flujo del login: " + e.getMessage() + "\n");
            System.err.println("Fallo en la prueba: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 3\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}