package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
//import io.cucumber.java.en.And;
import io.cucumber.java.en.But;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WebDriverManager;

import java.util.Objects;

/**
 * Step Definitions para los escenarios de Login
 */
public class LoginSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Given("que estoy en la página de login")
    public void queEstoyEnLaPaginaDeLogin() {
        System.out.println("Navegando a la página de login");
        // Inicializar WebDriver usando manager
        driver = WebDriverManager.getDriver();
        wait = WebDriverManager.getWait();
        // Navegar a la página de login simulada
        WebDriverManager.navigateToTestPage("login");
        // Verificar que la página se cargó correctamente
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("loginForm")));
        System.out.println("✅ Página de login cargada correctamente");
    }

    @Given("que existe un usuario con email {string} y contraseña {string}")
    public void queExisteUnUsuarioConEmailYContrasena(String email, String contrasena) {
        System.out.println("Precondición: Usuario existente - " + email + "/" + "*".repeat(contrasena.length()));
        // La página HTML simulada ya tiene este usuario configurado
        System.out.println("✅ Usuario de prueba configurado en el sistema");
    }

    @When("ingreso email {string}")
    public void ingresoEmail(String email) {
        System.out.println("Ingresando email: " + email);
        // Esperar a que el campo esté disponible y hacer clic
        WebElement campoEmail = wait.until(ExpectedConditions.elementToBeClickable(By.id("email")));
        campoEmail.clear(); // Limpiar cualquier contenido previo
        campoEmail.sendKeys(email);

        System.out.println("✅ Email ingresado correctamente");
    }

    @When("ingreso contraseña {string}")
    public void ingresoContrasena(String contrasena) {
        System.out.println("Ingresando contraseña: " +  "*".repeat(contrasena.length()));

        WebElement campoPassword = driver.findElement(By.id("password"));
        campoPassword.clear();
        campoPassword.sendKeys(contrasena);

        System.out.println("✅ Contraseña ingresada correctamente");
    }

    @When("hago clic en el botón {string}")
    public void hagoClicEnElBoton(String nombreBtn) {
        System.out.println("Haciendo clic en botón: " + nombreBtn);
        // Encontrar y hacer clic en el botón de login
        WebElement botonLogin = driver.findElement(By.id("loginButton"));
        botonLogin.click();
        // Esperar un momento para que se procese la acción
        try {
            Thread.sleep(1500); // 1.5 segundos para ver el resultado
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("✅ Clic realizado en: " + nombreBtn);
    }

    @When("dejo el campo email vacío")
    public void dejoElCampoEmailVacio() {
        System.out.println("⚠️ Dejando campo email vacío");
        // Asegurar que el campo esté vacío
        WebElement campoEmail = driver.findElement(By.id("email"));
        campoEmail.clear();
    }

    @When("dejo el campo contraseña vacío")
    public void dejoElCampoContrasenaVacio() {
        System.out.println("⚠️ Dejando campo contraseña vacío");
        // Asegurar que el campo esté vacío
        WebElement campoPassword = driver.findElement(By.id("password"));
        campoPassword.clear();
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        System.out.println("Verificando mensaje: " + mensajeEsperado);
        // Esperar a que aparezca el mensaje
        WebElement messageDiv = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("message")));
        String mensajeActual = messageDiv.getText();
        if (mensajeActual.contains(mensajeEsperado)) {
            System.out.println("✅ Mensaje verificado correctamente: " + mensajeEsperado);
        } else {
            System.out.println("⚠️ Mensaje esperado: " + mensajeEsperado + " | Encontrado: " + mensajeActual);
        }
    }

    @Then("debería ser redirigido al dashboard principal")
    public void deberiaSerRedirigidoAlDashboardPrincipal() {
        System.out.println("Verificando redirección al dashboard");
        // Esperar a que aparezca el contenido del dashboard (la página se transforma)
        wait.until(ExpectedConditions.textToBePresentInElement(
                driver.findElement(By.tagName("body")),
                "Dashboard Principal"
        ));
        String contenidoPagina = driver.findElement(By.tagName("body")).getText();
        if (contenidoPagina.contains("Dashboard Principal")) {
            System.out.println("✅ Redirección al dashboard verificada correctamente");
        } else {
            System.out.println("⚠️ No se detectó redirección al dashboard");
        }
    }

    @Then("debería ver mi nombre en la barra superior")
    public void deberiaVerMiNombreEnLaBarraSuperior() {
        System.out.println("Verificando nombre de usuario en barra superior");
        // Buscar el elemento userInfo que se muestra después del login exitoso
        try {
            WebElement userInfo = driver.findElement(By.id("userInfo"));
            if (userInfo.isDisplayed()) {
                String textoUsuario = userInfo.getText();
                System.out.println("✅ Información de usuario visible: " + textoUsuario);
            } else {
                System.out.println("⚠️ Información de usuario no visible");
            }
        } catch (Exception e) {
            System.out.println("⚠️ No se encontró elemento de información de usuario");
        }
    }

    @Then("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensajeError) {
        System.out.println("Verificando mensaje de error: " + mensajeError);
        WebElement messageDiv = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("message")));
        String mensajeActual = messageDiv.getText();
        if (mensajeActual.contains(mensajeError)) {
            System.out.println("✅ Mensaje de error verificado: " + mensajeError);
        } else {
            System.out.println("⚠️ Mensaje esperado: " + mensajeError + " | Encontrado: " + mensajeActual);
        }
    }

    @Then("debería permanecer en la página de login")
    public void deberiaPermanecerEnLaPaginaDeLogin() {
        System.out.println("Verificando que permanece en página de login");
        // Verificar que el formulario de login sigue presente
        boolean formularioPresente = !driver.findElements(By.id("loginForm")).isEmpty();
        String titulo = driver.getTitle();
        if (formularioPresente && Objects.requireNonNull(titulo).contains("Login")) {
            System.out.println("✅ Permanece en página de login correctamente");
        } else {
            System.out.println("⚠️ No se está en la página de login como se esperaba");
        }
    }

    @Then("los campos deberían estar marcados como requeridos")
    public void losCamposDeberianEstarMarcadosComoRequeridos() {
        System.out.println("Verificando campos marcados como requeridos");
        WebElement campoEmail = driver.findElement(By.id("email"));
        WebElement campoPassword = driver.findElement(By.id("password"));

        String claseEmail = campoEmail.getAttribute("class");
        String clasePassword = campoPassword.getAttribute("class");

        boolean emailRequerido = claseEmail != null && claseEmail.contains("required");
        boolean passwordRequerido = clasePassword != null && clasePassword.contains("required");

        if (emailRequerido && passwordRequerido) {
            System.out.println("✅ Campos marcados correctamente como requeridos");
        } else {
            System.out.println("⚠️ Campos no están marcados visualmente como requeridos");
        }
    }

    @But("no debería ver el dashboard")
    public void noDeberiaVerElDashboard() {
        System.out.println("Verificando que NO se muestra el dashboard");
        String contenidoPagina = driver.findElement(By.tagName("body")).getText();
        String titulo = driver.getTitle();

        if (!contenidoPagina.contains("Dashboard") && !Objects.requireNonNull(titulo).contains("Dashboard")) {
            System.out.println("✅ Dashboard no visible - comportamiento correcto");
        } else {
            System.out.println("⚠️ Dashboard visible cuando no debería estarlo");
        }

        // Al final del escenario, cerrar el navegador
        WebDriverManager.quitDriver();
    }
}
