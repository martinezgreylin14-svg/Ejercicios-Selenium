import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio16 {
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

        FileWriter log = new FileWriter("logs/Ejercicio16_CierreSesion.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Cierre de Sesión Exitoso\n");
            driver.manage().window().maximize();

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            WebElement user = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            WebElement pass = driver.findElement(By.name("password"));
            WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));

            user.sendKeys("Admin");
            pass.sendKeys("admin123");
            btnLogin.click();
            log.write(LocalDateTime.now() + " - Autenticación inicial realizada en el sistema\n");

            WebElement userDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("oxd-userdropdown-tab")));
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E16_01_DashboardLogueado.png"));
            FileHandler.copy(userDropdown.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E16_Perfil_Usuario.png"));

            userDropdown.click();
            log.write(LocalDateTime.now() + " - Menú desplegable de usuario abierto\n");

            WebElement lnkLogout = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Logout")));
            FileHandler.copy(lnkLogout.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E16_Opcion_Logout.png"));

            lnkLogout.click();
            log.write(LocalDateTime.now() + " - Solicitud de cierre de sesión enviada\n");

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E16_02_RetornoAlLogin.png"));

            log.write(LocalDateTime.now() + " - Confirmación visual de retorno a la pantalla de autenticación\n");
            System.out.println("Validación de cierre de sesión ejecutada exitosamente.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error durante el flujo de cierre de sesión: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 16\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}