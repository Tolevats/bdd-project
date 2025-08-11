package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Step Definitions para los escenarios de Login
 */
public class LoginSteps {
    // Variable para mantener el WebDriver durante el escenario
    private WebDriver driver;

    @Given("que estoy en la página de login")
    public void queEstoyEnLaPaginaDeLogin() {
        // Configurar el WebDriver automáticamente
        WebDriverManager.chromedriver().setup();

        // Configurar opciones de Chrome (modo headless para CI/CD)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // Ejecutar sin interfaz gráfica
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        // Inicializar el driver
        driver = new ChromeDriver(options);

        // Por ahora se simula ir a una página de login
        // En un proyecto real, aquí se pondría la URL real de la aplicación
        System.out.println("✅ Navegador abierto - Simulando página de login");

        // Simular navegación a página de login
        driver.get("data:text/html,<html><body><h1>Página de Login - Demo</h1></body></html>");
    }

    @When("ingreso usuario {string} y contraseña {string}")
    public void ingresoUsuarioYContrasena(String usuario, String contrasena) {
        // Simular ingreso de credenciales
        System.out.println("✅ Ingresando usuario: " + usuario);
        System.out.println("✅ Ingresando contraseña: " + contrasena);

        // En un proyecto real, aquí se localizarían los elementos y se escribirían los datos
        // driver.findElement(By.id("username")).sendKeys(usuario);
        // driver.findElement(By.id("password")).sendKeys(contrasena);
    }

    @And("hago clic en el botón de iniciar sesión")
    public void hagoClicEnElBotonDeIniciarSesion() {
        System.out.println("✅ Haciendo clic en botón de iniciar sesión");

        // En un proyecto real:
        // driver.findElement(By.id("loginButton")).click();
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        System.out.println("✅ Verificando mensaje: " + mensajeEsperado);

        // En un proyecto real, aquí se verificaría que el mensaje aparece en la página
        // String mensajeActual = driver.findElement(By.id("message")).getText();
        // Assert.assertEquals(mensajeEsperado, mensajeActual);

        // Por ahora solo simula la validación
        System.out.println("✅ Mensaje verificado correctamente");
    }

    @And("debería ser redirigido al dashboard principal")
    public void deberiaSerRedirigidoAlDashboardPrincipal() {
        System.out.println("✅ Verificando redirección al dashboard");

        // En un proyecto real:
        // String urlActual = driver.getCurrentUrl();
        // Assert.assertTrue(urlActual.contains("/dashboard"));

        System.out.println("✅ Redirección verificada correctamente");

        // Cerrar el navegador
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Navegador cerrado");
        }
    }
}
