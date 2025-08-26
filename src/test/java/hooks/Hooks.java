package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.DriverManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Logger;

/**
 * Clase de Hooks para automatizar inicialización y finalización de pruebas BDD
 * @author Tolevats
 * @version 1.0
 */
public class Hooks {

    private static final Logger LOGGER = Logger.getLogger(Hooks.class.getName());
    private static final String SCREENSHOTS_DIR = "target/screenshots";
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    // Contadores para estadísticas
    private static int totalScenarios = 0;
    private static int passedScenarios = 0;
    private static int failedScenarios = 0;

    /**
     * Hook ejecutado UNA VEZ antes de TODAS las pruebas
     */
    @BeforeAll
    public static void setupGlobalTestEnvironment() {
        LOGGER.info("🚀 ============== INICIANDO SUITE DE PRUEBAS BDD ==============");
        LOGGER.info("📅 Fecha y hora de inicio: " + LocalDateTime.now().format(TIMESTAMP_FORMAT));
        try {
            // Crear directorio para screenshots si no existe
            createScreenshotDirectory();
            // Inicializar contadores
            resetCounters();
            LOGGER.info("✅ Entorno global configurado correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error en configuración global: " + e.getMessage());
            throw new RuntimeException("Failed to setup global test environment", e);
        }
    }

    /**
     * Hook ejecutado ANTES de cada escenario individual
     */
    @Before
    public void setupScenario(Scenario scenario) {
        totalScenarios++;
        String scenarioName = scenario.getName();
        String tagsInfo = scenario.getSourceTagNames().toString();

        LOGGER.info("🎬 ============== INICIANDO ESCENARIO ==============");
        LOGGER.info("📝 Escenario: " + scenarioName);
        LOGGER.info("🏷️  Tags: " + tagsInfo);
        LOGGER.info("📊 Escenario #" + totalScenarios + " de la ejecución");
        try {
            // Inicializar navegador web
            initializeWebDriver();
            // Log adicional para escenarios críticos
            if (tagsInfo.contains("@SmokeTest") || tagsInfo.contains("@Critical")) {
                LOGGER.info("⚡ ESCENARIO CRÍTICO detectado - Monitoreo especial activado");
            }
            LOGGER.info("✅ Escenario inicializado correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error inicializando escenario '" + scenarioName + "': " + e.getMessage());
            throw new RuntimeException("Failed to setup scenario: " + scenarioName, e);
        }
    }

    /**
     * Hook ejecutado DESPUÉS de cada escenario individual
     */
    @After
    public void tearDownScenario(Scenario scenario) {
        String scenarioName = scenario.getName();
        String status = scenario.getStatus().toString();

        LOGGER.info("🏁 ============== FINALIZANDO ESCENARIO ==============");
        LOGGER.info("📝 Escenario: " + scenarioName);
        LOGGER.info("📊 Estado: " + status);

        try {
            // Actualizar contadores según resultado
            updateScenarioCounters(scenario);
            // Captura automática en caso de fallo
            if (scenario.isFailed()) {
                handleFailedScenario(scenario, scenarioName);
            } else {
                passedScenarios++;
                LOGGER.info("✅ Escenario EXITOSO");
            }
            // Información adicional para depuración
            logScenarioSummary(scenario);
        } catch (Exception e) {
            LOGGER.severe("❌ Error en limpieza de escenario: " + e.getMessage());
        } finally {
            // Siempre cerrar el navegador al final del escenario
            cleanupWebDriver();
            LOGGER.info("🧹 Recursos del escenario liberados");
        }
    }

    /**
     * Hook ejecutado UNA VEZ después de TODAS las pruebas
     */
    @AfterAll
    public static void tearDownGlobalTestEnvironment() {
        LOGGER.info("🏆 ============== FINALIZANDO SUITE DE PRUEBAS BDD ==============");
        try {
            // Generar reporte estadístico final
            generateFinalReport();
            // Limpieza completa de recursos
            performGlobalCleanup();
            LOGGER.info("📅 Fecha y hora de finalización: " + LocalDateTime.now().format(TIMESTAMP_FORMAT));
            LOGGER.info("✅ Suite de pruebas completada correctamente");
        } catch (Exception e) {
            LOGGER.severe("❌ Error en limpieza global: " + e.getMessage());
        }
    }

    // ========== MÉTODOS PRIVADOS UTILITARIOS ==========
    /**
     * Inicializar el WebDriver de manera segura
     */
    private void initializeWebDriver() {
        try {
            // Verificar si ya hay un driver activo y limpiarlo
            if (DriverManager.isDriverAvailable()) {
                LOGGER.info("🔄 Driver existente detectado, reiniciando...");
                DriverManager.quitDriver();
            }
            // Obtener nueva instancia del driver
            DriverManager.getDriver();
            LOGGER.info("🌐 Navegador web iniciado correctamente");

        } catch (Exception e) {
            LOGGER.severe("❌ Error inicializando WebDriver: " + e.getMessage());
            throw new RuntimeException("WebDriver initialization failed", e);
        }
    }

    /**
     * Limpiar el WebDriver de manera segura
     */
    private void cleanupWebDriver() {
        try {
            if (DriverManager.isDriverAvailable()) {
                DriverManager.quitDriver();
                LOGGER.info("🔚 Navegador cerrado correctamente");
            }
        } catch (Exception e) {
            LOGGER.warning("⚠️ Error cerrando navegador (no crítico): " + e.getMessage());
        }
    }

    /**
     * Manejar escenarios que fallan: capturar screenshot y logging detallado
     */
    private void handleFailedScenario(Scenario scenario, String scenarioName) {
        failedScenarios++;
        LOGGER.severe("❌ ESCENARIO FALLIDO: " + scenarioName);

        try {
            // Capturar screenshot automáticamente
            String screenshotPath = captureScreenshot(scenarioName);

            if (screenshotPath != null) {
                // Adjuntar screenshot al reporte de Cucumber
                attachScreenshotToReport(scenario, screenshotPath);
                LOGGER.info("📸 Screenshot capturado: " + screenshotPath);
            }

            // Log del error si está disponible
            if (scenario.getStatus().toString().contains("FAILED")) {
                LOGGER.severe("🔍 Revisar screenshot para más detalles del fallo");
            }

        } catch (Exception e) {
            LOGGER.severe("❌ Error capturando screenshot del fallo: " + e.getMessage());
        }
    }

    /**
     * Capturar screenshot y guardar en disco
     */
    private String captureScreenshot(String scenarioName) {
        try {
            if (!DriverManager.isDriverAvailable()) {
                LOGGER.warning("⚠️ No se puede capturar screenshot - Driver no disponible");
                return null;
            }

            // Generar nombre único para el archivo
            String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
            String fileName = String.format("FAILED_%s_%s.png",
                    cleanScenarioName(scenarioName), timestamp);

            Path screenshotPath = Paths.get(SCREENSHOTS_DIR, fileName);

            // Capturar y guardar screenshot
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            Files.write(screenshotPath, screenshot);

            return screenshotPath.toAbsolutePath().toString();

        } catch (Exception e) {
            LOGGER.severe("❌ Error durante captura de screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Adjuntar screenshot al reporte de Cucumber
     */
    private void attachScreenshotToReport(Scenario scenario, String screenshotPath) {
        try {
            byte[] screenshot = Files.readAllBytes(Paths.get(screenshotPath));
            scenario.attach(screenshot, "image/png", "Screenshot del fallo");
        } catch (IOException e) {
            LOGGER.warning("⚠️ No se pudo adjuntar screenshot al reporte: " + e.getMessage());
        }
    }

    /**
     * Crear directorio para screenshots si no existe
     */
    private static void createScreenshotDirectory() {
        try {
            Path screenshotDir = Paths.get(SCREENSHOTS_DIR);
            if (!Files.exists(screenshotDir)) {
                Files.createDirectories(screenshotDir);
                LOGGER.info("📁 Directorio de screenshots creado: " + SCREENSHOTS_DIR);
            }
        } catch (IOException e) {
            LOGGER.warning("⚠️ No se pudo crear directorio de screenshots: " + e.getMessage());
        }
    }

    /**
     * Actualizar contadores según el resultado del escenario
     */
    private void updateScenarioCounters(Scenario scenario) {
        // Los contadores se actualizan en handleFailedScenario() o en el else del @After
        // Este método puede expandirse para más estadísticas detalladas
        LOGGER.info("📈 Actualizando estadísticas del escenario...");
    }

    /**
     * Generar log resumido del escenario
     */
    private void logScenarioSummary(Scenario scenario) {
        String tags = scenario.getSourceTagNames().toString();
        String uri = scenario.getUri().toString();

        LOGGER.info("📋 ===== RESUMEN ESCENARIO =====");
        LOGGER.info("🏷️  Tags: " + tags);
        LOGGER.info("📂 Archivo: " + uri);
        LOGGER.info("⏱️  Duración: [Medida por Cucumber]");
        LOGGER.info("===============================");
    }

    /**
     * Generar reporte estadístico final
     */
    private static void generateFinalReport() {
        LOGGER.info("📊 ===== REPORTE FINAL DE EJECUCIÓN =====");
        LOGGER.info("📝 Total de escenarios ejecutados: " + totalScenarios);
        LOGGER.info("✅ Escenarios exitosos: " + passedScenarios);
        LOGGER.info("❌ Escenarios fallidos: " + failedScenarios);

        if (totalScenarios > 0) {
            double successRate = (double) passedScenarios / totalScenarios * 100;
            LOGGER.info("📈 Tasa de éxito: " + String.format("%.2f%%", successRate));
        }

        LOGGER.info("📸 Screenshots de fallos en: " + SCREENSHOTS_DIR);
        LOGGER.info("=======================================");
    }

    /**
     * Limpieza global de recursos
     */
    private static void performGlobalCleanup() {
        try {
            // Limpieza completa del DriverManager
            DriverManager.cleanup();
            LOGGER.info("🧹 Limpieza global completada");
        } catch (Exception e) {
            LOGGER.warning("⚠️ Error en limpieza global: " + e.getMessage());
        }
    }

    /**
     * Reiniciar contadores para nueva ejecución
     */
    private static void resetCounters() {
        totalScenarios = 0;
        passedScenarios = 0;
        failedScenarios = 0;
        LOGGER.info("🔄 Contadores reiniciados");
    }

    /**
     * Limpiar nombre del escenario para usar como nombre de archivo
     */
    private String cleanScenarioName(String scenarioName) {
        return scenarioName.replaceAll("[^a-zA-Z0-9_-]", "_").substring(0,
                Math.min(scenarioName.length(), 50)); // Limitar longitud
    }
}
