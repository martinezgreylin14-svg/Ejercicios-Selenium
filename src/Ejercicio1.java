import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio1 {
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

        FileWriter log = new FileWriter("logs/Ejercicio1_CompraBasica.log", true);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        try {
            log.write("\n===========================================\n");
            log.write(LocalDateTime.now() + " -  Compra Básica\n");
            driver.manage().window().maximize();


            driver.get("https://www.demoblaze.com/");
            log.write(LocalDateTime.now() + " - Navegación exitosa a Demoblaze\n");


            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E1_01_PaginaInicial.png"));

            WebElement linkProducto = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6")));
            FileHandler.copy(linkProducto.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E1_Tarjeta_Producto.png"));
            linkProducto.click();
            log.write(LocalDateTime.now() + " -  Clic en el producto 'Samsung galaxy s6'\n");


            WebElement btnAdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]")));

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E1_02_DetalleProducto.png"));

            FileHandler.copy(btnAdd.getScreenshotAs(OutputType.FILE), new File("evidencias/elementos/E1_Boton_AddToCart.png"));

            btnAdd.click();
            log.write(LocalDateTime.now() + " -  Botón 'Add to cart' presionado\n");


            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            log.write(LocalDateTime.now() + " -  Alerta de confirmación aceptada en el navegador\n");


            WebElement menuCart = driver.findElement(By.id("cartur"));
            menuCart.click();
            log.write(LocalDateTime.now() + " -  Navegación al Carrito solicitada\n");

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("success")));

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E1_03_Carrito.png"));


            driver.findElement(By.xpath("//button[contains(text(),'Place Order')]")).click();
            log.write(LocalDateTime.now() + " -  Modal 'Place Order' abierto\n");


            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("Test QA");
            driver.findElement(By.id("card")).sendKeys("1234567890");


            driver.findElement(By.xpath("//button[contains(text(),'Purchase')]")).click();
            log.write(LocalDateTime.now() + " -  Formulario enviado y compra finalizada exitosamente\n");


            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("sweet-alert")));

            FileHandler.copy(screenshot.getScreenshotAs(OutputType.FILE), new File("evidencias/E1_04_ConfirmacionCompra.png"));

            System.out.println("¡Ejercicio ejecutado correctamente!");

        } catch (Exception e) {
            log.write(LocalDateTime.now() + " - [ERROR] Ocurrió un fallo: " + e.getMessage() + "\n");
            System.err.println("Error en la ejecución: " + e.getMessage());
            throw e;
        } finally {
            log.write(LocalDateTime.now() + " - Fin de la prueba\n");
            log.write("===========================================\n");
            log.close();
            driver.quit();
        }
    }
}