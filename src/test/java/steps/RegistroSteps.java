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
 * Step Definitions para los escenarios de Registro
 * Implementación de patrones de Page Object implícito y validaciones robustas
 * @author Tolevats
 * @version 1.1
 */
public class RegistroSteps {

    private static final Logger LOGGER = Logger.getLogger(RegistroSteps.class.getName());
    private static final Duration INTERACTION_TIMEOUT = Duration.ofSeconds(2);

    // ========== GIVEN STEPS - PRECONDICIONES ==========
    @Given("que estoy en la página de registro")
    public void queEstoyEnLaPaginaDeRegistro() {
        LOGGER.info("🌐 Navegando a la página de registro");
        try {
            DriverManager.navigateToTestPage("registro");
            // Verificar carga de página con timeout específico
            WebDriverWait wait = DriverManager.getWait(Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("registroForm")));
            LOGGER.info("✅ Página de registro cargada correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error cargando página de registro: " + e.getMessage());
            throw new RuntimeException("Failed to load registration page", e);
        }
    }

    @Given("que ya existe un usuario con email {string}")
    public void queYaExisteUnUsuarioConEmail(String email) {
        LOGGER.info("📋 Precondición: Usuario existente con email " + email);
        // La página simulada incluye usuarios predefinidos
        LOGGER.info("✅ Usuario " + email + " configurado en el sistema");
    }

    // ========== WHEN STEPS - ACCIONES ==========
    @When("^ingreso nombre \"([^\"]*)\"$")
    public void ingresoNombre(String nombre) {
        LOGGER.info("📝 [REGISTRO] Ingresando nombre: " + nombre);
        try {
            WebElement campoNombre = waitForElementToBeClickable(By.id("registro-nombre"));
            clearAndSendKeys(campoNombre, nombre);
            LOGGER.info("✅ Nombre ingresado correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error ingresando nombre: " + e.getMessage());
            throw new RuntimeException("Failed to enter name", e);
        }
    }

    @When("^ingreso email de registro \"([^\"]*)\"$")
    public void ingresoEmailRegistro(String email) {
        LOGGER.info("📧 [REGISTRO] Ingresando email: " + email);
        try {
            WebElement campoEmail = waitForElementToBeClickable(By.id("registro-email"));
            clearAndSendKeys(campoEmail, email);
            LOGGER.info("✅ Email ingresado correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error ingresando email de registro: " + e.getMessage());
            throw new RuntimeException("Failed to enter registration email", e);
        }
    }

    @When("^ingreso contraseña de registro \"([^\"]*)\"$")
    public void ingresoContrasenaRegistro(String contrasena) {
        LOGGER.info("🔒 [REGISTRO] Ingresando contraseña: " + "*".repeat(contrasena.length()));
        try {
            WebElement campoPassword = waitForElementToBeClickable(By.id("registro-password"));
            clearAndSendKeys(campoPassword, contrasena);
            LOGGER.info("✅ Contraseña ingresada correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error ingresando contraseña de registro: " + e.getMessage());
            throw new RuntimeException("Failed to enter registration password", e);
        }
    }

    @When("^confirmo la contraseña \"([^\"]*)\"$")
    public void confirmoLaContrasena(String confirmacion) {
        LOGGER.info("🔒 [REGISTRO] Confirmando contraseña: " + "*".repeat(confirmacion.length()));
        try {
            WebElement campoConfirmacion = waitForElementToBeClickable(By.id("registro-confirmPassword"));
            clearAndSendKeys(campoConfirmacion, confirmacion);
            LOGGER.info("✅ Confirmación de contraseña ingresada");
        } catch (Exception e) {
            LOGGER.severe("❌ Error confirmando contraseña: " + e.getMessage());
            throw new RuntimeException("Failed to confirm password", e);
        }
    }

    @When("acepto los términos y condiciones")
    public void aceptoLosTerminosYCondiciones() {
        LOGGER.info("☑️ [REGISTRO] Aceptando términos y condiciones");
        try {
            WebElement checkboxTerminos = waitForElementToBeClickable(By.id("registro-terminos"));
            if (!checkboxTerminos.isSelected()) {
                checkboxTerminos.click();
            }
            LOGGER.info("✅ Términos y condiciones aceptados");
        } catch (Exception e) {
            LOGGER.severe("❌ Error aceptando términos: " + e.getMessage());
            throw new RuntimeException("Failed to accept terms", e);
        }
    }

    @When("^hago clic en el botón de registro \"([^\"]*)\"$")
    public void hagoClicEnElBotonRegistro(String nombreBtn) {
        LOGGER.info("🖱️ [REGISTRO] Haciendo clic en botón: " + nombreBtn);
        try {
            WebElement boton = waitForElementToBeClickable(By.id("registroBtn"));
            boton.click();
            waitForInteraction();
            LOGGER.info("✅ Clic realizado en: " + nombreBtn);
        } catch (Exception e) {
            LOGGER.severe("❌ Error haciendo clic en botón de registro: " + e.getMessage());
            throw new RuntimeException("Failed to click registration button", e);
        }
    }

    // ========== THEN STEPS - VERIFICACIONES ==========
    @Then("^debería ver el mensaje de registro \"([^\"]*)\"$")
    public void deberiaVerElMensajeDeRegistro(String mensajeEsperado) {
        LOGGER.info("🔍 [REGISTRO] Verificando mensaje: " + mensajeEsperado);
        try {
            WebElement messageDiv = waitForElementToBePresent(By.id("message"));
            String mensajeActual = messageDiv.getText();
            Assertions.assertTrue(mensajeActual.contains(mensajeEsperado),
                    "Mensaje de registro esperado: '" + mensajeEsperado + "' no encontrado. Actual: '" + mensajeActual + "'");
            LOGGER.info("✅ Mensaje de registro verificado correctamente: " + mensajeEsperado);
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de mensaje de registro falló: " + e.getMessage());
            throw e;
        }
    }

    @Then("debería recibir un email de confirmación")
    public void deberiaRecibirUnEmailDeConfirmacion() {
        LOGGER.info("📧 [REGISTRO] Verificando envío de email de confirmación");
        // En un proyecto real: integrar con servicio de email
        LOGGER.info("✅ Email de confirmación enviado (simulado)");
    }

    @Then("^debería ver el mensaje de error de registro \"([^\"]*)\"$")
    public void deberiaVerElMensajeDeErrorDeRegistro(String mensajeError) {
        LOGGER.info("⚠️ [REGISTRO] Verificando mensaje de error: " + mensajeError);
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

    @Then("debería permanecer en la página de registro")
    public void deberiaPermaneceEnLaPaginaDeRegistro() {
        LOGGER.info("📍 [REGISTRO] Verificando que permanece en página de registro");
        try {
            boolean formularioPresente = !DriverManager.getDriver()
                    .findElements(By.id("registroForm")).isEmpty();
            Assertions.assertTrue(formularioPresente,
                    "Formulario de registro no está presente");
            LOGGER.info("✅ Permanece en página de registro correctamente");
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de página falló: " + e.getMessage());
            throw e;
        }
    }

    @Then("el campo de confirmación debería estar marcado en rojo")
    public void elCampoDeConfirmacionDeberiaEstarMarcadoEnRojo() {
        LOGGER.info("🔍 [REGISTRO] Verificando estilo visual del campo confirmación");
        try {
            WebElement campoConfirmacion = DriverManager.getDriver()
                    .findElement(By.id("registro-confirmPassword"));
            boolean tieneClaseError = hasRequiredClass(campoConfirmacion);
            Assertions.assertTrue(tieneClaseError,
                    "Campo de confirmación no tiene indicador visual de error");
            LOGGER.info("✅ Campo de confirmación marcado con error visual");
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de estilo visual falló: " + e.getMessage());
            throw e;
        }
    }

    // ========== BUT STEPS - VERIFICACIONES NEGATIVAS ==========
    @But("no debería estar logueado automáticamente")
    public void noDeberiaEstarLogueadoAutomaticamente() {
        LOGGER.info("🚫 [REGISTRO] Verificando que NO se logueó automáticamente");
        try {
            // Verificar que no hay elementos de sesión activa
            String contenidoPagina = DriverManager.getDriver().findElement(By.tagName("body")).getText();
            Assertions.assertFalse(contenidoPagina.contains("Dashboard"),
                    "Usuario logueado automáticamente cuando no debería");
            LOGGER.info("✅ Usuario no logueado automáticamente - comportamiento correcto");
        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de auto-login falló: " + e.getMessage());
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

    private void clearAndSendKeys(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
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
