import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio7{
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

        FileWriter log = new FileWriter("logs/Ejercicio7_MenuPrincipal.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Validación de menú principal\n");
            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");
            log.write(LocalDateTime.now() + " - Página inicial cargada con éxito\n");
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E7_01_PaginaInicial.png"));

            String[] menus = {"Home", "Contact", "About us", "Cart", "Log in"};

            for (String menu : menus) {
                WebElement item = wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText(menu)));
                FileHandler.copy(item.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E7_Opcion_" + menu.replace(" ", "") + ".png"));

                item.click();
                log.write(LocalDateTime.now() + " - Clic realizado en opción del menú: " + menu + "\n");

                Thread.sleep(1500);
                FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E7_Menu_" + menu.replace(" ", "") + ".png"));

                if (menu.equals("Contact")) {
                    WebElement btnClose = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='exampleModal']//button[contains(text(),'Close')]")));
                    btnClose.click();
                    Thread.sleep(1000);
                } else if (menu.equals("About us")) {
                    WebElement btnClose = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='videoModal']//button[contains(text(),'Close')]")));
                    btnClose.click();
                    Thread.sleep(1000);
                } else if (menu.equals("Log in")) {
                    WebElement btnClose = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='logInModal']//button[contains(text(),'Close')]")));
                    btnClose.click();
                    Thread.sleep(1000);
                }
            }

            System.out.println("Validación de menús completada exitosamente.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error en la navegación del menú: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 7\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}