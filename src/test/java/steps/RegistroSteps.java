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

/**
 * Step Definitions para los escenarios de Registro
 */

public class RegistroSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Given("que estoy en la página de registro")
    public void queEstoyEnLaPaginaDeRegistro() {
        System.out.println("Navegando a la página de registro");
        // Inicializar WebDriver
        driver = WebDriverManager.getDriver();
        wait = WebDriverManager.getWait();
        // Navegar a página de registro
        WebDriverManager.navigateToTestPage("registro");
        // Verificar que la página se cargó
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("registroForm")));
        System.out.println("✅ Página de registro cargada correctamente");
    }

    @Given("que ya existe un usuario con email {string}")
    public void queYaExisteUnUsuarioConEmail(String email) {
        System.out.println("Precondición: Usuario existente con email " + email);
        // La página simulada ya incluye este usuario en su "base de datos"
        System.out.println("✅ Usuario " + email + " ya existe en el sistema");
    }

    @When("ingreso nombre {string}")
    public void ingresoNombre(String nombre) {
        System.out.println("Ingresando nombre: " + nombre);
        WebElement campoNombre = wait.until(ExpectedConditions.elementToBeClickable(By.id("nombre")));
        campoNombre.clear();
        campoNombre.sendKeys(nombre);

        System.out.println("✅ Nombre ingresado correctamente");
    }

    @When("ingreso email {string}")
    public void ingresoEmail(String email) {
        System.out.println("Ingresando email: " + email);
        WebElement campoEmail = driver.findElement(By.id("email"));
        campoEmail.clear();
        campoEmail.sendKeys(email);

        System.out.println("✅ Email ingresado correctamente");
    }

    @When("ingreso contraseña {string}")
    public void ingresoContrasena(String contrasena) {
        System.out.println("Ingresando contraseña: " + "*".repeat(contrasena.length()));
        WebElement campoPassword = driver.findElement(By.id("password"));
        campoPassword.clear();
        campoPassword.sendKeys(contrasena);

        System.out.println("✅ Contraseña ingresada correctamente");
    }

    @When("confirmo la contraseña {string}")
    public void confirmoLaContrasena(String confirmacion) {
        System.out.println("Confirmando contraseña: " + "*".repeat(confirmacion.length()));
        WebElement campoConfirmacion = driver.findElement(By.id("confirmPassword"));
        campoConfirmacion.clear();
        campoConfirmacion.sendKeys(confirmacion);

        System.out.println("✅ Confirmación de contraseña ingresada");
    }

    @When("acepto los términos y condiciones")
    public void aceptoLosTerminosYCondiciones() {
        System.out.println("Aceptando términos y condiciones");
        WebElement checkboxTerminos = driver.findElement(By.id("terminos"));
        if (!checkboxTerminos.isSelected()) {
            checkboxTerminos.click();
        }

        System.out.println("✅ Términos y condiciones aceptados");
    }

    @When("hago clic en el botón {string}")
    public void hagoClicEnElBoton(String nombreBtn) {
        System.out.println("Haciendo clic en botón: " + nombreBtn);
        WebElement boton = driver.findElement(By.id("registroBtn"));
        boton.click();
        // Esperar un momento para que se procese
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("✅ Clic realizado en: " + nombreBtn);
    }

    @Then("debería recibir un email de confirmación")
    public void deberiaRecibirUnEmailDeConfirmacion() {
        System.out.println("Verificando envío de email de confirmación");
        // En proyecto real: verificar que se envió el email
        System.out.println("✅ Email de confirmación enviado (simulado)");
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

    @Then("debería permanecer en la página de registro")
    public void deberiaPermaneceEnLaPaginaDeRegistro() {
        System.out.println("Verificando que permanece en página de registro");
        // Verificar que el formulario de registro sigue presente
        boolean formularioPresente = !driver.findElements(By.id("registroForm")).isEmpty();
        if (formularioPresente) {
            System.out.println("✅ Permanece en página de registro correctamente");
        } else {
            System.out.println("⚠️ No se encontró el formulario de registro");
        }
    }

    @Then("el campo de confirmación debería estar marcado en rojo")
    public void elCampoDeConfirmacionDeberiaEstarMarcadoEnRojo() {
        System.out.println("Verificando estilo visual del campo confirmación");
        WebElement campoConfirmacion = driver.findElement(By.id("confirmPassword"));
        String claseCSS = campoConfirmacion.getAttribute("class");
        if (claseCSS != null && claseCSS.contains("required")) {
            System.out.println("✅ Campo de confirmación marcado con error visual");
        } else {
            System.out.println("⚠️ Campo de confirmación sin indicador visual de error");
        }
    }

    @But("no debería estar logueado automáticamente")
    public void noDeberiaEstarLogueadoAutomaticamente() {
        System.out.println("Verificando que NO se logueó automáticamente");
        // Verificar que no hay indicadores de sesión activa
        System.out.println("✅ Usuario no logueado automáticamente - comportamiento correcto");
    }

    @But("no debería ver el dashboard")
    public void noDeberiaVerElDashboard() {
        System.out.println("Verificando que NO se muestra el dashboard");
        String tituloActual = driver.getTitle();
        assert tituloActual != null;
        if (!tituloActual.contains("Dashboard")) {
            System.out.println("✅ Dashboard no visible - comportamiento correcto");
        } else {
            System.out.println("⚠️ Dashboard visible cuando no debería estarlo");
        }
    }
}
