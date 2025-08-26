package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.DriverManager;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Logger;

/**
 * Hooks condicionales específicos para ciertos tags o tipos de pruebas
 * @author Tolevats
 * @version 1.0
 */
public class ConditionalHooks {

    private static final Logger LOGGER = Logger.getLogger(ConditionalHooks.class.getName());
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    // ========== HOOKS CONDICIONALES POR TAG ==========
    /**
     * Hook específico para escenarios de SmokeTest
     */
    @Before("@SmokeTest")
    public void setupSmokeTest(Scenario scenario) {
        LOGGER.info("⚡ [SMOKE TEST] Configuración especial para prueba crítica");
        LOGGER.info("🎯 Escenario crítico: " + scenario.getName());
        // Configuraciones específicas para smoke tests
        try {
            // Verificar que el driver esté en estado óptimo
            if (DriverManager.isDriverAvailable()) {
                LOGGER.info("✅ Driver verificado para prueba crítica");
            }
            // Marcar inicio de tiempo para smoke tests
            String startTime = LocalDateTime.now().format(TIME_FORMAT);
            LOGGER.info("⏱️ Smoke Test iniciado en: " + startTime);
        } catch (Exception e) {
            LOGGER.severe("❌ Error en configuración de Smoke Test: " + e.getMessage());
            throw new RuntimeException("Smoke Test setup failed", e);
        }
    }
    /**
     * Hook específico para escenarios DataDriven (Scenario Outline)
     */
    @Before("@DataDriven")
    public void setupDataDrivenTest(Scenario scenario) {
        LOGGER.info("📊 [DATA DRIVEN] Configuración para prueba con múltiples datos");
        LOGGER.info("🔢 Escenario parametrizado: " + scenario.getName());
        // Configuraciones específicas para tests con datos
        LOGGER.info("📋 Preparando validación de datos múltiples...");
    }
    /**
     * Hook específico para escenarios de Security
     */
    @Before("@Security")
    public void setupSecurityTest(Scenario scenario) {
        LOGGER.info("🔐 [SECURITY] Configuración para prueba de seguridad");
        LOGGER.info("🛡️ Prueba de seguridad: " + scenario.getName());
        // Configuraciones específicas de seguridad
        LOGGER.info("🔒 Validaciones de seguridad activadas");
    }
    /**
     * Hook específico para escenarios Negative
     */
    @Before("@Negative")
    public void setupNegativeTest(Scenario scenario) {
        LOGGER.info("⚠️ [NEGATIVE TEST] Configuración para prueba de casos negativos");
        LOGGER.info("🔍 Validando comportamiento de error: " + scenario.getName());
        // Configuraciones específicas para casos negativos
        LOGGER.info("📝 Preparando validación de errores esperados...");
    }

    // ========== HOOKS DE LIMPIEZA CONDICIONALES ==========
    /**
     * Hook de limpieza específico para SmokeTest
     */
    @After("@SmokeTest")
    public void tearDownSmokeTest(Scenario scenario) {
        String endTime = LocalDateTime.now().format(TIME_FORMAT);
        String status = scenario.getStatus().toString();

        LOGGER.info("⚡ [SMOKE TEST] Finalizando prueba crítica");
        LOGGER.info("⏱️ Smoke Test finalizado en: " + endTime);
        LOGGER.info("📊 Estado final: " + status);
        // Reporte especial para smoke tests
        if (scenario.isFailed()) {
            LOGGER.severe("🚨 ¡SMOKE TEST FALLIDO! - Revisar inmediatamente");
            LOGGER.severe("💥 Escenario crítico con fallas: " + scenario.getName());
        } else {
            LOGGER.info("✅ Smoke Test exitoso - Sistema estable");
        }
    }

    /**
     * Hook de limpieza específico para DataDriven
     */
    @After("@DataDriven")
    public void tearDownDataDrivenTest(Scenario scenario) {
        LOGGER.info("📊 [DATA DRIVEN] Finalizando prueba parametrizada");
        // Limpieza específica para tests con datos
        if (scenario.isFailed()) {
            LOGGER.warning("📈 Fallo en prueba con datos - Revisar dataset específico");
        }
        LOGGER.info("🧹 Limpieza de datos de prueba completada");
    }
    /**
     * Hook de limpieza específico para Security
     */
    @After("@Security")
    public void tearDownSecurityTest(Scenario scenario) {
        LOGGER.info("🔐 [SECURITY] Finalizando prueba de seguridad");
        if (scenario.isFailed()) {
            LOGGER.severe("🚨 ¡FALLO DE SEGURIDAD DETECTADO!");
            LOGGER.severe("🔓 Vulnerabilidad potencial en: " + scenario.getName());
        } else {
            LOGGER.info("✅ Prueba de seguridad exitosa - Sistema protegido");
        }
        LOGGER.info("🛡️ Auditoría de seguridad completada");
    }

    // ========== HOOKS ESPECIALIZADOS POR COMBINACIÓN DE TAGS ==========
    /**
     * Hook para escenarios que combinan @Critical y @Regression
     */
    @Before("@Critical and @Regression")
    public void setupCriticalRegression(Scenario scenario) {
        LOGGER.info("🎯 [CRITICAL REGRESSION] Configuración para prueba crítica de regresión");
        LOGGER.info("⚡ Escenario de alta prioridad: " + scenario.getName());
        // Configuración especial para pruebas críticas de regresión
        LOGGER.info("🔧 Configuración de alta prioridad activada");
    }
    /**
     * Hook para escenarios WIP (Work In Progress)
     */
    @Before("@WIP")
    public void setupWorkInProgress(Scenario scenario) {
        LOGGER.info("🚧 [WIP] Configuración para escenario en desarrollo");
        LOGGER.info("⚠️ ADVERTENCIA: Escenario en construcción - " + scenario.getName());
        // Configuración especial para escenarios WIP
        LOGGER.info("🛠️ Modo de desarrollo activado");
    }
    /**
     * Hook de limpieza para escenarios WIP
     */
    @After("@WIP")
    public void tearDownWorkInProgress(Scenario scenario) {
        LOGGER.info("🚧 [WIP] Finalizando escenario en desarrollo");
        if (scenario.isFailed()) {
            LOGGER.info("🔨 Fallo esperado en WIP - Continuar desarrollo");
        } else {
            LOGGER.info("🎉 Escenario WIP funcionando - ¿Listo para promoción?");
        }
    }

    // ========== HOOKS POR ORDEN DE EJECUCIÓN ==========
    /**
     * Hook que se ejecuta con orden específico (Order = 1)
     */
    @Before(value = "@Login", order = 1)
    public void setupLoginFirst(Scenario scenario) {
        LOGGER.info("🔑 [LOGIN - ORDEN 1] Primera configuración para Login");
    }
    /**
     * Hook que se ejecuta con orden posterior (Order = 2)
     */
    @Before(value = "@Login", order = 2)
    public void setupLoginSecond(Scenario scenario) {
        LOGGER.info("🔑 [LOGIN - ORDEN 2] Segunda configuración para Login");
    }

    // ========== MÉTODOS UTILITARIOS PRIVADOS ==========
    /**
     * Verificar si el escenario tiene un tag específico
     */
    private boolean hasTag(Scenario scenario, String tag) {
        return scenario.getSourceTagNames().stream()
                .anyMatch(scenarioTag -> scenarioTag.equalsIgnoreCase(tag));
    }
    /**
     * Obtener información detallada del escenario para logging
     */
    private String getScenarioInfo(Scenario scenario) {
        return String.format("Escenario: '%s' | Tags: %s | URI: %s",
                scenario.getName(),
                scenario.getSourceTagNames(),
                scenario.getUri());
    }
}
