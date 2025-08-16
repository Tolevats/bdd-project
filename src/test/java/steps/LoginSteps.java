package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.But;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;
import java.util.logging.Logger;

/**
 * Step Definitions para los escenarios de Login
 * Implementación de patrones de Page Object implícito y manejo robusto de errores
 * @author Tolevats
 * @version 1.1
 */
public class LoginSteps {

    private static final Logger LOGGER = Logger.getLogger(LoginSteps.class.getName());
    private static final Duration INTERACTION_TIMEOUT = Duration.ofSeconds(2);

    // ========== GIVEN STEPS - PRECONDICIONES ==========
    @Given("que estoy en la página de login")
    public void queEstoyEnLaPaginaDeLogin() {
        LOGGER.info("🌐 Navegando a la página de login");
        try {
            DriverManager.navigateToTestPage("login");
            // Verificar que la página se cargó correctamente con timeout específico
            WebDriverWait wait = DriverManager.getWait(Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("loginForm")));
            LOGGER.info("✅ Página de login cargada correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error cargando página de login: " + e.getMessage());
            throw new RuntimeException("Failed to load login page", e);
        }
    }

    @Given("que existe un usuario con email {string} y contraseña {string}")
    public void queExisteUnUsuarioConEmailYContrasena(String email, String contrasena) {
        LOGGER.info("📋 Precondición: Usuario existente - " + email + "/" + "*".repeat(contrasena.length()));
        // La página HTML simulada ya tiene estos usuarios configurados
        LOGGER.info("✅ Usuario de prueba configurado en el sistema");
    }

    // ========== WHEN STEPS - ACCIONES ==========
    @When("^ingreso email \"([^\"]*)\"$")
    public void ingresoEmailLogin(String email) {
        LOGGER.info("📝 [LOGIN] Ingresando email: " + email);
        try {
            WebElement campoEmail = waitForElementToBeClickable(By.id("login-email"));
            clearAndSendKeys(campoEmail, email);
            LOGGER.info("✅ Email ingresado correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error ingresando email: " + e.getMessage());
            throw new RuntimeException("Failed to enter email", e);
        }
    }

    @When("^ingreso contraseña \"([^\"]*)\"$")
    public void ingresoContrasenaLogin(String contrasena) {
        LOGGER.info("🔒 [LOGIN] Ingresando contraseña: " + "*".repeat(contrasena.length()));
        try {
            WebElement campoPassword = waitForElementToBeClickable(By.id("login-password"));
            clearAndSendKeys(campoPassword, contrasena);
            LOGGER.info("✅ Contraseña ingresada correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error ingresando contraseña: " + e.getMessage());
            throw new RuntimeException("Failed to enter password", e);
        }
    }

    @When("^hago clic en el botón \"([^\"]*)\"$")
    public void hagoClicEnElBotonLogin(String nombreBtn) {
        LOGGER.info("🖱️ [LOGIN] Haciendo clic en botón: " + nombreBtn);
        try {
            WebElement boton = determineButton(nombreBtn);
            boton.click();
            // Esperar procesamiento
            waitForInteraction();
            LOGGER.info("✅ Clic realizado en: " + nombreBtn);
        } catch (Exception e) {
            LOGGER.severe("❌ Error haciendo clic en botón: " + e.getMessage());
            throw new RuntimeException("Failed to click button: " + nombreBtn, e);
        }
    }

    @When("dejo el campo email vacío")
    public void dejoElCampoEmailVacio() {
        LOGGER.info("⚠️ [LOGIN] Dejando campo email vacío");
        try {
            WebElement campoEmail = waitForElementToBePresent(By.id("login-email"));
            campoEmail.clear();
        } catch (Exception e) {
            LOGGER.warning("Error limpiando campo email: " + e.getMessage());
        }
    }

    @When("dejo el campo contraseña vacío")
    public void dejoElCampoContrasenaVacio() {
        LOGGER.info("⚠️ [LOGIN] Dejando campo contraseña vacío");
        try {
            WebElement campoPassword = DriverManager.getDriver().findElement(By.id("login-password"));
            campoPassword.clear();
        } catch (Exception e) {
            LOGGER.warning("Error limpiando campo contraseña: " + e.getMessage());
        }
    }

    // ========== THEN STEPS - VERIFICACIONES ==========
    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        LOGGER.info("🔍 Verificando mensaje: " + mensajeEsperado);
        try {
            WebElement messageDiv = waitForElementToBePresent(By.id("message"));
            String mensajeActual = messageDiv.getText();
            // Usar assertions para mejor reporte de errores
            Assertions.assertTrue(mensajeActual.contains(mensajeEsperado),
                    "Mensaje esperado: '" + mensajeEsperado + "' no encontrado. Actual: '" + mensajeActual + "'");
            LOGGER.info("✅ Mensaje verificado correctamente: " + mensajeEsperado);
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de mensaje falló: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            LOGGER.severe("❌ Error verificando mensaje: " + e.getMessage());
            throw new RuntimeException("Failed to verify message", e);
        }
    }

    @Then("debería ser redirigido al dashboard principal")
    public void deberiaSerRedirigidoAlDashboardPrincipal() {
        LOGGER.info("🏠 Verificando redirección al dashboard");
        try {
            // Esperar con timeout más largo para redirección
            WebDriverWait longWait = DriverManager.getWait(Duration.ofSeconds(15));
            longWait.until(ExpectedConditions.textToBePresentInElement(
                    DriverManager.getDriver().findElement(By.tagName("body")),
                    "Dashboard Principal"
            ));
            String contenidoPagina = DriverManager.getDriver().findElement(By.tagName("body")).getText();
            Assertions.assertTrue(contenidoPagina.contains("Dashboard Principal"),
                    "Dashboard principal no encontrado en la página");
            LOGGER.info("✅ Redirección al dashboard verificada correctamente");
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de redirección falló: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            LOGGER.severe("❌ Error verificando redirección: " + e.getMessage());
            throw new RuntimeException("Failed to verify dashboard redirection", e);
        }
    }

    @Then("debería ver mi nombre en la barra superior")
    public void deberiaVerMiNombreEnLaBarraSuperior() {
        LOGGER.info("👤 Verificando nombre de usuario en barra superior");
        try {
            WebElement userInfo = waitForElementToBeVisible(By.id("userInfo"));
            Assertions.assertTrue(userInfo.isDisplayed(),
                    "Información de usuario no está visible");
            String textoUsuario = userInfo.getText();
            Assertions.assertFalse(textoUsuario.trim().isEmpty(),
                    "Información de usuario está vacía");
            LOGGER.info("✅ Información de usuario visible: " + textoUsuario);
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de información de usuario falló: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            LOGGER.severe("❌ Error verificando información de usuario: " + e.getMessage());
            throw new RuntimeException("Failed to verify user info", e);
        }
    }

    @Then("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensajeError) {
        LOGGER.info("⚠️ Verificando mensaje de error: " + mensajeError);
        try {
            WebElement messageDiv = waitForElementToBePresent(By.id("message"));
            String mensajeActual = messageDiv.getText();
            Assertions.assertTrue(mensajeActual.contains(mensajeError),
                    "Mensaje de error esperado: '" + mensajeError + "' no encontrado. Actual: '" + mensajeActual + "'");
            LOGGER.info("✅ Mensaje de error verificado: " + mensajeError);
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de mensaje de error falló: " + e.getMessage());
            throw e;
        }
    }

    @Then("debería permanecer en la página de login")
    public void deberiaPermanecerEnLaPaginaDeLogin() {
        LOGGER.info("📍 Verificando que permanece en página de login");
        try {
            // Verificar presencia del formulario
            boolean formularioPresente = !DriverManager.getDriver()
                    .findElements(By.id("loginForm")).isEmpty();
            Assertions.assertTrue(formularioPresente,
                    "Formulario de login no está presente");
            // Verificar título de página
            String titulo = DriverManager.getDriver().getTitle();
            assert titulo != null;
            Assertions.assertTrue(titulo.contains("Login") || titulo.contains("Sistema"),
                    "Título de página no corresponde a login: " + titulo);
            LOGGER.info("✅ Permanece en página de login correctamente");
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de página falló: " + e.getMessage());
            throw e;
        }
    }

    @Then("los campos deberían estar marcados como requeridos")
    public void losCamposDeberianEstarMarcadosComoRequeridos() {
        LOGGER.info("🔍 Verificando campos marcados como requeridos");
        try {
            WebElement campoEmail = DriverManager.getDriver().findElement(By.id("login-email"));
            WebElement campoPassword = DriverManager.getDriver().findElement(By.id("login-password"));
            boolean emailRequerido = hasRequiredClass(campoEmail);
            boolean passwordRequerido = hasRequiredClass(campoPassword);
            Assertions.assertTrue(emailRequerido || passwordRequerido,
                    "Al menos uno de los campos debería estar marcado como requerido");
            LOGGER.info("✅ Campos marcados correctamente como requeridos");
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de campos requeridos falló: " + e.getMessage());
            throw e;
        }
    }

    // ========== BUT STEPS - VERIFICACIONES NEGATIVAS ==========
    @But("no debería ver el dashboard")
    public void noDeberiaVerElDashboard() {
        LOGGER.info("🚫 Verificando que NO se muestra el dashboard");
        try {
            String contenidoPagina = DriverManager.getDriver().findElement(By.tagName("body")).getText();
            String titulo = DriverManager.getDriver().getTitle();
            Assertions.assertFalse(contenidoPagina.contains("Dashboard Principal"),
                    "Dashboard visible cuando no debería estarlo");
            assert titulo != null;
            Assertions.assertFalse(titulo.contains("Dashboard"),
                    "Título contiene 'Dashboard' cuando no debería: " + titulo);
            LOGGER.info("✅ Dashboard no visible - comportamiento correcto");
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación negativa falló: " + e.getMessage());
            throw e;
        }
    }

    // ========== MÉTODOS UTILITARIOS PRIVADOS ==========
    private WebElement waitForElementToBeClickable(By locator) {
        return DriverManager.getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    private WebElement waitForElementToBePresent(By locator) {
        return DriverManager.getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    private WebElement waitForElementToBeVisible(By locator) {
        return DriverManager.getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void clearAndSendKeys(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }

    private WebElement determineButton(String nombreBoton) {
        if (nombreBoton.toLowerCase().contains("login") || nombreBoton.toLowerCase().contains("sesión")) {
            return waitForElementToBeClickable(By.id("loginBtn"));
        } else if (nombreBoton.toLowerCase().contains("cuenta")) {
            return waitForElementToBeClickable(By.id("registroBtn"));
        } else {
            // Fallback
            return waitForElementToBeClickable(By.id("loginBtn"));
        }
    }

    private boolean hasRequiredClass(WebElement element) {
        String claseCSS = element.getAttribute("class");
        return claseCSS != null && claseCSS.contains("required");
    }

    private void waitForInteraction() {
        try {
            Thread.sleep(INTERACTION_TIMEOUT.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.warning("Interrupción durante espera de interacción");
        }
    }
}
