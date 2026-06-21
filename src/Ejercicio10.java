import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio10{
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

        FileWriter log = new FileWriter("logs/Ejercicio10_RegistroUsuario.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Registro de Usuario\n");
            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/");

            WebElement lnkLogin = wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Signup / Login")));
            FileHandler.copy(lnkLogin.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E10_Boton_NavegacionLogin.png"));
            lnkLogin.click();
            log.write(LocalDateTime.now() + " - Navegación a la sección de Login/Registro exitosa\n");

            WebElement inputName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-qa='signup-name']")));
            WebElement inputEmail = driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
            WebElement btnSignup = driver.findElement(By.xpath("//button[@data-qa='signup-button']"));

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E10_01_FormularioRegistro.png"));
            FileHandler.copy(inputName.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E10_Campo_Nombre.png"));
            FileHandler.copy(inputEmail.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E10_Campo_Correo.png"));
            FileHandler.copy(btnSignup.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E10_Boton_Signup.png"));

            inputName.sendKeys("QA Tester");
            inputEmail.sendKeys("qatest2026@automationmail.com");
            log.write(LocalDateTime.now() + " - Datos iniciales de registro ingresados en el formulario\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E10_02_DatosIngresados.png"));

            btnSignup.click();
            log.write(LocalDateTime.now() + " - Formulario inicial enviado para proceder con el registro completo\n");

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_gender1")));
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E10_03_FormularioDetalladoAbierto.png"));

            System.out.println("Inicio de registro de usuario verificado correctamente.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error en el flujo de registro de usuario: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 10\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}