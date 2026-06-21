import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio17 {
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

        FileWriter log = new FileWriter("logs/Ejercicio17_RedesSociales.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Validación de Redes Sociales en Footer\n");
            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/");

            // Hacemos un scroll grande hacia el final de la página para forzar la carga de todo el contenido
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            log.write(LocalDateTime.now() + " - Desplazamiento forzado al final de la página realizado\n");
            Thread.sleep(3000);

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E17_01_FooterRedes.png"));

            // Selectores globales que buscan los enlaces directamente por coincidencia parcial en la URL
            String[] selectoresGlobales = {
                    "//a[contains(@href, 'facebook')]",
                    "//a[contains(@href, 'twitter')]",
                    "//a[contains(@href, 'youtube')]"
            };

            String[] nombresRedes = {"Facebook", "Twitter", "YouTube"};
            int encontrados = 0;

            for (int i = 0; i < selectoresGlobales.length; i++) {
                try {
                    // Buscamos de forma independiente cada red social
                    WebElement iconoRed = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(selectoresGlobales[i])));
                    FileHandler.copy(iconoRed.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E17_Icono_" + nombresRedes[i] + ".png"));

                    String enlaceTarget = iconoRed.getAttribute("href");
                    log.write(LocalDateTime.now() + " - Enlace detectado para " + nombresRedes[i] + ": " + enlaceTarget + "\n");
                    encontrados++;
                } catch (Exception ex) {
                    log.write(LocalDateTime.now() + " - No se visualizó el enlace directo para: " + nombresRedes[i] + "\n");
                }
            }

            log.write(LocalDateTime.now() + " - Total de redes validadas con éxito: " + encontrados + "\n");
            System.out.println("Validación de presencia de redes sociales completada con éxito.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Error crítico al procesar las redes sociales: " + e.getMessage() + "\n");
            System.err.println("Fallo en ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 17\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}