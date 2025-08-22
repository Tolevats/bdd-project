package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.logging.Logger;

/**
 * Gestor centralizado de WebDriver para pruebas BDD
 * Implementación de patrón Singleton con thread safety y manejo robusto de recursos
 * @author Tolevats
 * @version 1.0
 */
public class DriverManager {
    // Logger para mejor trazabilidad
    private static final Logger LOGGER = Logger.getLogger(DriverManager.class.getName());
    // Configuraciones por defecto
    private static final Duration DEFAULT_IMPLICIT_WAIT = Duration.ofSeconds(5);
    private static final Duration DEFAULT_EXPLICIT_WAIT = Duration.ofSeconds(10);
    private static final String CACHE_DIR = "target/webdriver-cache";

    // Instancias singleton con volatile para thread safety
    private static volatile WebDriver driver;
    private static volatile WebDriverWait wait;
    private static volatile String testPagePath;

    // Constructor privado para implementar patrón Singleton
    private DriverManager() {}

    /**
     * Inicializa el WebDriver con configuración optimizada (Thread-safe)
     */
    public static synchronized WebDriver getDriver() {
        if (driver == null) {
            initializeDriver();
        }
        return driver;
    }
    /**
     * Método privado para inicializar el driver
     */
    private static void initializeDriver() {
        try {
            LOGGER.info("🌐 Iniciando navegador Chrome...");
            setupWebDriverManager();
            ChromeOptions options = createChromeOptions();

            driver = new ChromeDriver(options);
            configureDriver();

            LOGGER.info("✅ Navegador Chrome iniciado correctamente");

        } catch (Exception e) {
            LOGGER.severe("❌ Error inicializando WebDriver: " + e.getMessage());
            throw new RuntimeException("Failed to initialize WebDriver", e);
        }
    }
    /**
     * Configura WebDriverManager para Chrome
     */
    private static void setupWebDriverManager() {
        try {
            Path cachePath = Paths.get(CACHE_DIR);
            Files.createDirectories(cachePath);

            WebDriverManager.chromedriver()
                    .cachePath(cachePath.toAbsolutePath().toString())
                    .avoidBrowserDetection()
                    .setup();

        } catch (IOException e) {
            LOGGER.warning("⚠️ No se pudo crear carpeta de cache, usando default: " + e.getMessage());
            WebDriverManager.chromedriver().setup(); // Fallback
        }
    }
    /**
     * Crea y configura ChromeOptions
     */
    private static ChromeOptions createChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        // Opciones de rendimiento y estabilidad
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1280,720");
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");
        // Opciones para reducir logs y ruido
        options.addArguments("--disable-logging");
        options.addArguments("--log-level=3");
        options.addArguments("--silent");
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-backgrounding-occluded-windows");
        options.addArguments("--disable-renderer-backgrounding");
        // Para testing headless
        options.addArguments("--headless");

        return options;
    }
    /**
     * Configura el driver después de la inicialización
     */
    private static void configureDriver() {
        driver.manage().timeouts().implicitlyWait(DEFAULT_IMPLICIT_WAIT);
        driver.manage().window().maximize();
    }
    /**
     * Obtiene la instancia de WebDriverWait (Thread-safe)
     */
    public static synchronized WebDriverWait getWait() {
        if (wait == null && driver != null) {
            wait = new WebDriverWait(driver, DEFAULT_EXPLICIT_WAIT);
        }
        return wait;
    }
    /**
     * Sobrecarga para obtener wait con timeout personalizado
     */
    public static WebDriverWait getWait(Duration timeout) {
        return new WebDriverWait(getDriver(), timeout);
    }
    /**
     * Navega a la página de prueba específica con manejo de errores
     */
    public static void navigateToTestPage(String page) {
        try {
            // Crear la página HTML de prueba si no existe
            createTestPageIfNeeded();

            String url = buildTestPageUrl(page);
            LOGGER.info("🌐 Navegando a página de " + page + ": " + url);

            getDriver().get(url);
            waitForPageLoad();

        } catch (Exception e) {
            LOGGER.severe("❌ Error navegando a página " + page + ": " + e.getMessage());
            throw new RuntimeException("Failed to navigate to test page: " + page, e);
        }
    }
    /**
     * Construye la URL de la página de prueba
     */
    private static String buildTestPageUrl(String page) {
        String baseUrl = "file://" + testPagePath;

        return switch (page.toLowerCase()) {
            case "registro" -> baseUrl + "?page=registro";
            case "login" -> baseUrl + "?page=login";
            default -> {
                LOGGER.warning("⚠️ Tipo de página desconocido: " + page + ", usando login por defecto");
                yield baseUrl + "?page=login";
            }
        };
    }
    /**
     * Espera a que la página se cargue completamente
     */
    private static void waitForPageLoad() {
        try {
            Thread.sleep(1500); // Espera para asegurar carga completa
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.warning("⚠️ Interrupción durante espera de carga de página");
        }
    }
    /**
     * Crea la página HTML de prueba si no existe
     */
    private static synchronized void createTestPageIfNeeded() {
        if (testPagePath != null) {
            return;
        }

        try {
            Path tempFile = Files.createTempFile("bdd-test-page", ".html");
            String htmlContent = getHtmlContent(); // Método separado para el HTML

            Files.write(tempFile, htmlContent.getBytes());
            testPagePath = tempFile.toAbsolutePath().toString();
            tempFile.toFile().deleteOnExit();

            LOGGER.info("✅ Página HTML de prueba creada: " + testPagePath);

        } catch (IOException e) {
            LOGGER.severe("❌ Error creando página de prueba: " + e.getMessage());
            throw new RuntimeException("No se pudo crear la página de prueba", e);
        }
    }
    /**
     * Retorna el contenido HTML de prueba con IDs únicos para cada formulario
     */
    private static String getHtmlContent() {
        return """
                <!DOCTYPE html>
                <html lang="es">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Sistema de Pruebas - BDD Project</title>
                    <style>
                        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
                        .container { max-width: 500px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
                        .form-group { margin-bottom: 15px; }
                        label { display: block; margin-bottom: 5px; font-weight: bold; }
                        input[type="text"], input[type="email"], input[type="password"] {
                            width: 100%; padding: 10px; border: 2px solid #ddd; border-radius: 4px; box-sizing: border-box;
                            transition: border-color 0.3s ease;
                        }
                        input[type="checkbox"] { margin-right: 8px; }
                        button {
                            background-color: #007bff; color: white; padding: 12px 24px; border: none;
                            border-radius: 4px; cursor: pointer; font-size: 16px; width: 100%;
                            transition: background-color 0.3s ease;
                        }
                        button:hover { background-color: #0056b3; }
                        .message { padding: 10px; margin: 15px 0; border-radius: 4px; font-weight: bold; }
                        .message.success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
                        .message.error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
                        .required { border-color: #dc3545 !important; background-color: #fff5f5; }
                        .hidden { display: none !important; }
                        .dashboard { text-align: center; padding: 20px; }
                        .user-info { background-color: #e9ecef; padding: 10px; border-radius: 4px; margin-bottom: 20px; }
                        .nav-links { margin-bottom: 20px; text-align: center; }
                        .nav-links a { margin: 0 15px; color: #007bff; text-decoration: none; font-weight: bold; }
                        .nav-links a:hover { text-decoration: underline; }
                        .form-section { animation: fadeIn 0.3s ease-in; }
                        @keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }
                    </style>
                </head>
                <body>
                    <div class="nav-links">
                        <a href="#" onclick="showLogin()">🔑 Login</a>
                        <a href="#" onclick="showRegistro()">📝 Registro</a>
                    </div>

                    <div class="container">
                        <!-- FORMULARIO DE LOGIN - IDs únicos con prefijo 'login-' -->
                        <div id="loginForm" class="form-section">
                            <h2>🔑 Iniciar Sesión</h2>
                            <form onsubmit="return handleLogin(event)">
                                <div class="form-group">
                                    <label for="login-email">Email:</label>
                                    <input type="email" id="login-email" name="email" placeholder="usuario@ejemplo.com" />
                                </div>
                                <div class="form-group">
                                    <label for="login-password">Contraseña:</label>
                                    <input type="password" id="login-password" name="password" placeholder="Ingrese su contraseña" />
                                </div>
                                <button type="submit" id="loginBtn">Iniciar sesión</button>
                            </form>
                        </div>

                        <!-- FORMULARIO DE REGISTRO - IDs únicos con prefijo 'registro-' -->
                        <div id="registroForm" class="form-section hidden">
                            <h2>📝 Crear Cuenta</h2>
                            <form onsubmit="return handleRegistro(event)">
                                <div class="form-group">
                                    <label for="registro-nombre">Nombre completo:</label>
                                    <input type="text" id="registro-nombre" name="nombre" placeholder="Juan Pérez" />
                                </div>
                                <div class="form-group">
                                    <label for="registro-email">Email:</label>
                                    <input type="email" id="registro-email" name="email" placeholder="nuevo@email.com" />
                                </div>
                                <div class="form-group">
                                    <label for="registro-password">Contraseña:</label>
                                    <input type="password" id="registro-password" name="password" placeholder="Mínimo 6 caracteres" />
                                </div>
                                <div class="form-group">
                                    <label for="registro-confirmPassword">Confirmar contraseña:</label>
                                    <input type="password" id="registro-confirmPassword" name="confirmPassword" placeholder="Repita la contraseña" />
                                </div>
                                <div class="form-group">
                                    <input type="checkbox" id="registro-terminos" name="terminos" />
                                    <label for="registro-terminos" style="display: inline;">Acepto los términos y condiciones</label>
                                </div>
                                <button type="submit" id="registroBtn">Crear cuenta</button>
                            </form>
                        </div>

                        <!-- DASHBOARD -->
                        <div id="dashboard" class="dashboard hidden">
                            <h2>🎉 Dashboard Principal</h2>
                            <div id="userInfo" class="user-info">
                                Bienvenido al sistema, <span id="userName">Usuario</span>
                            </div>
                            <p>¡Has iniciado sesión exitosamente!</p>
                            <button onclick="logout()" style="background-color: #dc3545;">Cerrar Sesión</button>
                        </div>

                        <!-- MENSAJES -->
                        <div id="message" class="message hidden"></div>
                    </div>

                    <script>
                        // Base de datos simulada de usuarios
                        const usuariosExistentes = [
                            { email: 'usuario@test.com', password: '123456', nombre: 'Usuario Test' },
                            { email: 'existente@email.com', password: 'password456', nombre: 'Usuario Existente' },
                            { email: 'admin@sistema.com', password: 'admin2024', nombre: 'Administrador Sistema' }
                        ];

                        function showLogin() {
                            console.log('Cambiando a vista de Login');
                            document.getElementById('loginForm').classList.remove('hidden');
                            document.getElementById('registroForm').classList.add('hidden');
                            document.getElementById('dashboard').classList.add('hidden');
                            clearMessage();
                            clearForms();
                            document.title = "Login - Sistema de Pruebas";
                        }

                        function showRegistro() {
                            console.log('Cambiando a vista de Registro');
                            document.getElementById('loginForm').classList.add('hidden');
                            document.getElementById('registroForm').classList.remove('hidden');
                            document.getElementById('dashboard').classList.add('hidden');
                            clearMessage();
                            clearForms();
                            document.title = "Registro - Sistema de Pruebas";
                        }

                        function showDashboard(userName) {
                            console.log('Mostrando Dashboard para:', userName);
                            document.getElementById('loginForm').classList.add('hidden');
                            document.getElementById('registroForm').classList.add('hidden');
                            document.getElementById('dashboard').classList.remove('hidden');
                            document.getElementById('userName').textContent = userName;
                            document.title = "Dashboard - Sistema de Pruebas";
                        }

                        function handleLogin(event) {
                            event.preventDefault();
                            console.log('Procesando login...');

                            // Usar IDs únicos del formulario de login
                            const email = document.getElementById('login-email').value.trim();
                            const password = document.getElementById('login-password').value.trim();

                            clearFieldErrors();
                            clearMessage();

                            // Validación de campos vacíos
                            if (!email || !password) {
                                if (!email) {
                                    document.getElementById('login-email').classList.add('required');
                                }
                                if (!password) {
                                    document.getElementById('login-password').classList.add('required');
                                }
                                showMessage('Por favor, complete todos los campos', 'error');
                                return false;
                            }

                            // Buscar usuario en la "base de datos"
                            const usuario = usuariosExistentes.find(u =>
                                u.email === email && u.password === password
                            );

                            if (usuario) {
                                showMessage('Bienvenido al sistema', 'success');
                                // Esperar un momento antes de mostrar dashboard
                                setTimeout(() => {
                                    showDashboard(usuario.nombre);
                                }, 1500);
                            } else {
                                showMessage('Credenciales inválidas', 'error');
                            }

                            return false;
                        }

                        function handleRegistro(event) {
                            event.preventDefault();
                            console.log('Procesando registro...');

                            // Usar IDs únicos del formulario de registro
                            const nombre = document.getElementById('registro-nombre').value.trim();
                            const email = document.getElementById('registro-email').value.trim();
                            const password = document.getElementById('registro-password').value.trim();
                            const confirmPassword = document.getElementById('registro-confirmPassword').value.trim();

                            clearFieldErrors();
                            clearMessage();

                            // Validaciones
                            if (!nombre || !email || !password || !confirmPassword) {
                                showMessage('Por favor, complete todos los campos', 'error');
                                return false;
                            }

                            if (!terminos) {
                                showMessage('Debe aceptar los términos y condiciones', 'error');
                                document.getElementById('registro-terminos').focus();
                                return false;
                            }

                            if (password !== confirmPassword) {
                                document.getElementById('registro-confirmPassword').classList.add('required');
                                showMessage('Las contraseñas no coinciden', 'error');
                                return false;
                            }

                            // Verificar si el email ya existe
                            const emailExiste = usuariosExistentes.find(u => u.email === email);
                            if (emailExiste) {
                                showMessage('Este email ya está registrado', 'error');
                                document.getElementById('registro-email').classList.add('required');
                                return false;
                            }

                            // Registro exitoso
                            usuariosExistentes.push({ email, password, nombre });
                            showMessage('¡Cuenta creada exitosamente!', 'success');

                            // Limpiar formulario después del registro exitoso
                            setTimeout(() => {
                                clearForms();
                            }, 2000);

                            return false;
                        }

                        function logout() {
                            console.log('Cerrando sesión...');
                            showLogin();
                        }

                        function showMessage(texto, tipo) {
                            const messageDiv = document.getElementById('message');
                            messageDiv.textContent = texto;
                            messageDiv.className = `message ${tipo}`;
                            messageDiv.classList.remove('hidden');

                            // Auto-ocultar mensajes después de 5 segundos
                            if (tipo === 'success') {
                                setTimeout(() => {
                                    clearMessage();
                                }, 5000);
                            }
                        }

                        function clearMessage() {
                            const messageDiv = document.getElementById('message');
                            messageDiv.classList.add('hidden');
                            messageDiv.textContent = '';
                            messageDiv.className = 'message hidden';
                        }

                        function clearFieldErrors() {
                            const inputs = document.querySelectorAll('input');
                            inputs.forEach(input => input.classList.remove('required'));
                        }

                        function clearForms() {
                            document.querySelectorAll('form').forEach(form => form.reset());
                            clearFieldErrors();
                        }

                        // Inicialización al cargar la página
                        document.addEventListener('DOMContentLoaded', function() {
                            console.log('Página cargada, inicializando...');

                            const urlParams = new URLSearchParams(window.location.search);
                            const page = urlParams.get('page');

                            if (page === 'registro') {
                                showRegistro();
                            } else {
                                showLogin();
                            }

                            console.log('Inicialización completada para:', page || 'login');
                        });

                        // Función de utilidad para debugging
                        function debugInfo() {
                            console.log('--- DEBUG INFO ---');
                            console.log('Usuarios existentes:', usuariosExistentes);
                            console.log('Página actual:', new URLSearchParams(window.location.search).get('page') || 'login');
                        }
                    </script>
                </body>
                </html>
                """;
    }
    /**
     * Verifica si el driver está disponible y activo
     */
    public static boolean isDriverAvailable() {
        try {
            return driver != null && driver.getTitle() != null;
        } catch (Exception e) {
            return false;
        }
    }
    /**
     * Refresca la página actual
     */
    public static void refreshPage() {
        if (driver != null) {
            LOGGER.info("🔄 Refrescando página...");
            driver.navigate().refresh();
            waitForPageLoad();
        }
    }
    /**
     * Cierra el driver y limpia recursos (Thread-safe)
     */
    public static synchronized void quitDriver() {
        if (driver != null) {
            LOGGER.info("🔚 Cerrando navegador...");
            try {
                driver.quit();
                LOGGER.info("✅ Navegador cerrado correctamente");
            } catch (Exception e) {
                LOGGER.severe("⚠️ Error cerrando navegador: " + e.getMessage());
            } finally {
                driver = null;
                wait = null;
                // No limpiar testPagePath para reutilización
            }
        }
    }
    /**
     * Limpia completamente todos los recursos (incluye página de prueba)
     */
    public static synchronized void cleanup() {
        quitDriver();
        testPagePath = null;
        LOGGER.info("🧹 Limpieza completa realizada");
    }
}