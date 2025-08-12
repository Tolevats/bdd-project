package utils;

import io.github.bonigarcia.wdm.managers.ChromeDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Clase utilitaria para manejar WebDriver de forma centralizada
 * Implementa patrón Singleton para compartir driver entre steps
 */
public class WebDriverManager {
    private static WebDriver driver;
    private static WebDriverWait wait;

    /**
     * Inicializa el WebDriver con configuración optimizada
     */
    public static void initializeDriver() {
        if (driver == null) {
            System.out.println("🌐 Iniciando navegador Chrome...");

            // Configurar ChromeDriver automáticamente
            ChromeDriverManager.getInstance().setup();

            // Configurar opciones de Chrome
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");                    // Sin interfaz gráfica
            options.addArguments("--no-sandbox");                  // Para CI/CD
            options.addArguments("--disable-dev-shm-usage");       // Optimización memoria
            options.addArguments("--window-size=1920,1080");       // Tamaño ventana
            options.addArguments("--disable-gpu");                 // Desactivar GPU
            options.addArguments("--remote-allow-origins=*");      // Permitir orígenes remotos

            // Inicializar driver
            driver = new ChromeDriver(options);

            // Configurar timeouts
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

            // Inicializar WebDriverWait
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            System.out.println("✅ Navegador Chrome iniciado correctamente");
        }
    }

    /**
     * Obtiene la instancia actual del WebDriver
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            initializeDriver();
        }
        return driver;
    }

    /**
     * Obtiene la instancia de WebDriverWait
     */
    public static WebDriverWait getWait() {
        if (wait == null) {
            initializeDriver();
        }
        return wait;
    }

    /**
     * Cierra el navegador y limpia recursos
     */
    public static void quitDriver() {
        if (driver != null) {
            System.out.println("Cerrando navegador...");
            driver.quit();
            driver = null;
            wait = null;
            System.out.println("✅ Navegador cerrado correctamente");
        }
    }

    /**
     * Navega a una página HTML simulada para pruebas
     */
    public static void navigateToTestPage(String pageType) {
        getDriver(); // Asegurar que el driver está inicializado

        String html = switch (pageType.toLowerCase()) {
            case "login" -> createLoginPage();
            case "registro" -> createRegistroPage();
            default -> "<html><body><h1>Página no encontrada</h1></body></html>";
        };

        driver.get("data:text/html;charset=utf-8," + html);
        System.out.println("Navegando a página de " + pageType);
    }

    private static String createLoginPage() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Sistema - Login</title>
                <style>
                    body { font-family: Arial, sans-serif; max-width: 400px; margin: 50px auto; padding: 20px; }
                    .form-group { margin: 15px 0; }
                    input { width: 100%; padding: 10px; margin: 5px 0; border: 1px solid #ccc; border-radius: 4px; }
                    button { width: 100%; padding: 12px; background: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; }
                    .error { color: red; display: none; }
                    .success { color: green; display: none; }
                    .required { border-color: red !important; }
                </style>
            </head>
            <body>
                <h1>🔐 Iniciar Sesión</h1>
                <form id="loginForm">
                    <div class="form-group">
                        <input id="email" type="email" placeholder="Ingrese su email" />
                    </div>
                    <div class="form-group">
                        <input id="password" type="password" placeholder="Ingrese su contraseña" />
                    </div>
                    <button id="loginButton" type="button" onclick="processLogin()">Iniciar sesión</button>
                </form>
                <div id="message"></div>
                <div id="userInfo" style="display:none;">Bienvenido, Usuario Test</div>
                <script>
                    function processLogin() {
                        const email = document.getElementById('email').value;
                        const password = document.getElementById('password').value;
                        const messageDiv = document.getElementById('message');
                        // Limpiar estilos previos
                        document.getElementById('email').classList.remove('required');
                        document.getElementById('password').classList.remove('required');
                        if (!email && !password) {
                            messageDiv.innerHTML = '<div class="error">Por favor, complete todos los campos</div>';
                            document.getElementById('email').classList.add('required');
                            document.getElementById('password').classList.add('required');
                        } else if (email === 'usuario@test.com' && password === '123456') {
                            messageDiv.innerHTML = '<div class="success">¡Bienvenido al sistema!</div>';
                            document.getElementById('userInfo').style.display = 'block';
                            setTimeout(() => { document.body.innerHTML = '<h1>🏠 Dashboard Principal</h1><p>Bienvenido al panel de control</p>'; }, 2000);
                        } else {
                            messageDiv.innerHTML = '<div class="error">Credenciales inválidas</div>';
                        }
                    }
                </script>
            </body>
            </html>
            """;
    }

    private static String createRegistroPage() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Sistema - Registro</title>
                <style>
                    body { font-family: Arial, sans-serif; max-width: 400px; margin: 50px auto; padding: 20px; }
                    .form-group { margin: 15px 0; }
                    input, checkbox { width: 100%; padding: 10px; margin: 5px 0; border: 1px solid #ccc; border-radius: 4px; }
                    button { width: 100%; padding: 12px; background: #28a745; color: white; border: none; border-radius: 4px; cursor: pointer; }
                    .error { color: red; display: none; }
                    .success { color: green; display: none; }
                    .required { border-color: red !important; }
                </style>
            </head>
            <body>
                <h1>📝 Crear Cuenta</h1>
                <form id="registroForm">
                    <div class="form-group">
                        <input id="nombre" type="text" placeholder="Nombre completo" />
                    </div>
                    <div class="form-group">
                        <input id="email" type="email" placeholder="Email" />
                    </div>
                    <div class="form-group">
                        <input id="password" type="password" placeholder="Contraseña" />
                    </div>
                    <div class="form-group">
                        <input id="confirmPassword" type="password" placeholder="Confirmar contraseña" />
                    </div>
                    <div class="form-group">
                        <label><input id="terminos" type="checkbox" style="width:20px;"> Acepto términos y condiciones</label>
                    </div>
                    <button id="registroButton" type="button" onclick="processRegistro()">Crear cuenta</button>
                </form>
                <div id="message"></div>
                <script>
                    // Simular base de datos de usuarios existentes
                    const existingUsers = ['existente@email.com'];
                    function processRegistro() {
                        const nombre = document.getElementById('nombre').value;
                        const email = document.getElementById('email').value;
                        const password = document.getElementById('password').value;
                        const confirmPassword = document.getElementById('confirmPassword').value;
                        const terminos = document.getElementById('terminos').checked;
                        const messageDiv = document.getElementById('message');
                        if (existingUsers.includes(email)) {
                            messageDiv.innerHTML = '<div class="error">Este email ya está registrado</div>';
                        } else if (password !== confirmPassword) {
                            messageDiv.innerHTML = '<div class="error">Las contraseñas no coinciden</div>';
                            document.getElementById('confirmPassword').classList.add('required');
                        } else if (nombre && email && password && confirmPassword && terminos) {
                            messageDiv.innerHTML = '<div class="success">¡Cuenta creada exitosamente!</div>';
                        }
                    }
                </script>
            </body>
            </html>
            """;
    }
}
