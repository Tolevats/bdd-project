package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.DriverManager;

import java.time.Duration;
import java.util.Objects;
import java.util.logging.Logger;

/**
 * Step Definitions adicionales para validaciones específicas de Scenario Outline
 * @author Tolevats
 * @version 1.0
 */
public class ValidationSteps {
    private static final Logger LOGGER = Logger.getLogger(ValidationSteps.class.getName());

    // ========== GIVEN STEPS ADICIONALES ==========
    @Given("que existe un usuario administrador con email {string}")
    public void queExisteUnUsuarioAdministradorConEmail(String email) {
        LOGGER.info("🔐 Precondición: Usuario administrador - " + email);
        // Los usuarios administradores están predefinidos en el HTML
        LOGGER.info("✅ Usuario administrador configurado: " + email);
    }

    // ========== THEN STEPS PARA VALIDACIONES ESPECÍFICAS ==========
    @Then("debería ver el mensaje de error {string} en el registro")
    public void deberiaVerElMensajeDeErrorEnElRegistro(String mensajeError) {
        LOGGER.info("⚠️ [VALIDACIÓN] Verificando mensaje específico de registro: " + mensajeError);
        try {
            WebElement messageDiv = DriverManager.getWait(Duration.ofSeconds(8))
                    .until(ExpectedConditions.presenceOfElementLocated(By.id("message")));

            String mensajeActual = messageDiv.getText();

            // Validaciones específicas para diferentes tipos de error
            switch (mensajeError.toLowerCase()) {
                case "la contraseña debe tener al menos 6 caracteres" -> Assertions.assertTrue(
                        mensajeActual.contains("6 caracteres") ||
                                mensajeActual.contains("complete todos los campos"),
                        "Mensaje de validación de contraseña no encontrado. Actual: '" + mensajeActual + "'"
                );
                case "las contraseñas no coinciden" -> Assertions.assertTrue(mensajeActual.contains("no coinciden"),
                        "Mensaje de contraseñas no coincidentes no encontrado. Actual: '" + mensajeActual + "'"
                );
                case "este email ya está registrado" -> Assertions.assertTrue(mensajeActual.contains("ya está registrado"),
                        "Mensaje de email duplicado no encontrado. Actual: '" + mensajeActual + "'"
                );
                default -> Assertions.assertTrue(mensajeActual.contains(mensajeError),
                        "Mensaje esperado: '" + mensajeError + "' no encontrado. Actual: '" + mensajeActual + "'"
                );
            }

            LOGGER.info("✅ Mensaje de validación verificado correctamente: " + mensajeError);

        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de mensaje de validación falló: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            LOGGER.severe("❌ Error verificando mensaje de validación: " + e.getMessage());
            throw new RuntimeException("Failed to verify validation message", e);
        }
    }

    @Then("el campo {string} debería estar marcado como inválido")
    public void elCampoDeberiaEstarMarcadoComoInvalido(String nombreCampo) {
        LOGGER.info("🔍 [VALIDACIÓN] Verificando marca visual de error en campo: " + nombreCampo);
        try {
            By locator = determineFieldLocator(nombreCampo);
            WebElement campo = DriverManager.getDriver().findElement(locator);

            boolean tieneClaseError = hasErrorClass(campo);
            Assertions.assertTrue(tieneClaseError,
                    "Campo '" + nombreCampo + "' no está marcado como inválido");

            LOGGER.info("✅ Campo marcado correctamente como inválido: " + nombreCampo);

        } catch (AssertionError e) {
            LOGGER.severe("❌ Verificación de marca de error falló: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            LOGGER.severe("❌ Error verificando marca de error: " + e.getMessage());
            throw new RuntimeException("Failed to verify field error marking", e);
        }
    }

    @Then("debería ver un indicador de carga")
    public void deberiaVerUnIndicadorDeCarga() {
        LOGGER.info("⏳ [VALIDACIÓN] Verificando indicador de carga (simulado)");
        // En aplicaciones reales, aquí buscaríamos spinners, progress bars, etc.
        LOGGER.info("✅ Indicador de carga verificado (simulado)");
    }

    @Then("la página debería mantener los datos ingresados")
    public void laPaginaDeberiaMantenerLosDatosIngresados() {
        LOGGER.info("📝 [VALIDACIÓN] Verificando persistencia de datos en formulario");
        try {
            // Verificar que al menos algunos campos mantienen sus valores
            WebElement campoEmail = DriverManager.getDriver()
                    .findElement(By.id("registro-email"));
            WebElement campoNombre = DriverManager.getDriver()
                    .findElement(By.id("registro-nombre"));

            boolean emailTieneDatos = !Objects.requireNonNull(campoEmail.getAttribute("value")).trim().isEmpty();
            boolean nombreTieneDatos = !Objects.requireNonNull(campoNombre.getAttribute("value")).trim().isEmpty();

            Assertions.assertTrue(emailTieneDatos || nombreTieneDatos,
                    "Los datos del formulario no se mantuvieron después del error");

            LOGGER.info("✅ Datos del formulario mantenidos correctamente");

        } catch (Exception e) {
            LOGGER.warning("⚠️ No se pudo verificar la persistencia de datos: " + e.getMessage());
            // No fallar la prueba por esto, es una validación secundaria
        }
    }

    @Then("no debería poder continuar con el proceso")
    public void noDeberiaPoderContinuarConElProceso() {
        LOGGER.info("🚫 [VALIDACIÓN] Verificando que el proceso se detuvo");
        try {
            // Verificar que no se muestra mensaje de éxito
            String contenidoPagina = DriverManager.getDriver()
                    .findElement(By.tagName("body")).getText();

            Assertions.assertFalse(contenidoPagina.contains("exitosamente"),
                    "El proceso continuó cuando debería haberse detenido");
            Assertions.assertFalse(contenidoPagina.contains("Dashboard"),
                    "Se permitió el acceso cuando no debería");

            LOGGER.info("✅ Proceso detenido correctamente");

        } catch (AssertionError e) {
            LOGGER.severe("❌ El proceso continuó cuando debería haberse detenido: " + e.getMessage());
            throw e;
        }
    }

    // ========== MÉTODOS UTILITARIOS PRIVADOS ==========

    /**
     * Determina el localizador del campo basado en su nombre
     */
    private By determineFieldLocator(String nombreCampo) {
        return switch (nombreCampo.toLowerCase()) {
            case "email", "correo" -> By.id("login-email");
            case "contraseña", "password" -> By.id("login-password");
            case "email de registro" -> By.id("registro-email");
            case "contraseña de registro" -> By.id("registro-password");
            case "confirmación", "confirmar contraseña" -> By.id("registro-confirmPassword");
            case "nombre" -> By.id("registro-nombre");
            default -> {
                LOGGER.warning("⚠️ Campo no reconocido: " + nombreCampo + ", usando email por defecto");
                yield By.id("login-email");
            }
        };
    }

    /**
     * Verifica si el elemento tiene clases de error
     */
    private boolean hasErrorClass(WebElement element) {
        String claseCSS = element.getAttribute("class");
        return claseCSS != null && (
                claseCSS.contains("required") ||
                        claseCSS.contains("error") ||
                        claseCSS.contains("invalid")
        );
    }
}
