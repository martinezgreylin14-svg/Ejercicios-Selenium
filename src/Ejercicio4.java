import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio4 {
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

        FileWriter log = new FileWriter("logs/Ejercicio4_ConsultaWikipedia.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " - Inicio de prueba: Consulta en Wikipedia\n");
            driver.manage().window().maximize();

            driver.get("https://www.wikipedia.org/");
            log.write(LocalDateTime.now() + " - URL cargada: " + driver.getCurrentUrl() + "\n");
            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E4_01_PaginaPrincipal.png"));

            WebElement barraBusqueda = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchInput")));
            WebElement btnBusqueda = driver.findElement(By.xpath("//button[@type='submit']"));

            FileHandler.copy(barraBusqueda.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E4_Barra_Busqueda.png"));
            FileHandler.copy(btnBusqueda.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E4_Boton_Busqueda.png"));

            String palabraClave = "Selenium";
            barraBusqueda.sendKeys(palabraClave);
            log.write(LocalDateTime.now() + " - Palabra buscada en la plataforma: " + palabraClave + "\n");

            btnBusqueda.click();

            WebElement tituloArticulo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
            log.write(LocalDateTime.now() + " - Resultado encontrado con título: " + tituloArticulo.getText() + "\n");

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E4_02_ResultadoBusqueda.png"));
            FileHandler.copy(tituloArticulo.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E4_Titulo_Principal.png"));

            System.out.println("Consulta en Wikipedia realizada con éxito.");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - Excepción durante la navegación: " + e.getMessage() + "\n");
            System.err.println("Fallo en la prueba: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba del Ejercicio 4\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}