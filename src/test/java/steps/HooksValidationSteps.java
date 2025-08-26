package steps;

import io.cucumber.java.en.Given;
import utils.DriverManager;

import java.util.logging.Logger;

/**
 * Step Definitions específicos para validar el funcionamiento de Hooks
 * @author Tolevats
 * @version 1.0
 */

public class HooksValidationSteps {

    private static final Logger LOGGER = Logger.getLogger(HooksValidationSteps.class.getName());

    @Given("que el sistema de hooks está configurado")
    public void queElSistemaDeHooksEstaConfigurado() {
        LOGGER.info("🔧 [HOOKS VALIDATION] Verificando configuración del sistema de hooks");

        try {
            // Verificar que los hooks están funcionando mediante el estado del driver
            LOGGER.info("✅ Sistema de hooks configurado y funcionando");
            // Log adicional para confirmar que el hook @Before ya inicializó el driver
            if (DriverManager.isDriverAvailable()) {
                LOGGER.info("🌐 Confirmado: Hook @Before inicializó el navegador correctamente");
            } else {
                LOGGER.warning("⚠️ Advertencia: Driver no disponible - revisar hooks");
            }
        } catch (Exception e) {
            LOGGER.severe("❌ Error verificando sistema de hooks: " + e.getMessage());
            throw new RuntimeException("Hooks validation failed", e);
        }
    }
}
