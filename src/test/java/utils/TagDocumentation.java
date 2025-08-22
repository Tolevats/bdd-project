package utils;

/*
 * Documentación central de Tags utilizados en el proyecto BDD
 * @author Tolevats
 * @version 1.0
 */

public class TagDocumentation {

    private TagDocumentation() {
        // Clase utilitaria - no permitir instanciación
    }

    /*
     * TAGS POR FUNCIONALIDAD
     */
    public static final class Functional {
        // Escenarios de autenticación y inicio de sesión
        public static final String LOGIN = "@Login";

        // Escenarios de creación de cuentas y registro de usuarios
        public static final String REGISTRO = "@Registro";

        // Operaciones Create, Read, Update, Delete
        public static final String CRUD = "@CRUD";

        // Funcionalidades principales del sistema (marcador general)
        public static final String FUNCTIONAL = "@Functional";
    }

    /*
     * TAGS POR PRIORIDAD
     */
    public static final class Priority {
        // Pruebas críticas que deben ejecutarse siempre - rápidas y esenciales
        public static final String SMOKE_TEST = "@SmokeTest";

        // Pruebas de regresión completas - más extensas
        public static final String REGRESSION = "@Regression";

        // Funcionalidades críticas del sistema
        public static final String CRITICAL = "@Critical";
    }

    /*
     * TAGS POR TIPO DE PRUEBA
     */
    public static final class Type {
        // Casos donde se espera éxito/comportamiento normal
        public static final String POSITIVE = "@Positive";

        // Casos de error, validaciones y límites
        public static final String NEGATIVE = "@Negative";

        // Escenarios que usan Scenario Outline con múltiples ejemplos
        public static final String DATA_DRIVEN = "@DataDriven";

        // Pruebas de seguridad, autenticación y autorización
        public static final String SECURITY = "@Security";

        // Validaciones de formularios y entrada de datos
        public static final String VALIDATION = "@Validation";

        // Pruebas de casos límite y condiciones extremas
        public static final String EDGE_CASES = "@EdgeCases";

        // Pruebas de valores límite
        public static final String BOUNDARY = "@Boundary";
    }

    /*
     * TAGS DE ESTADO/CONTROL
     */
    public static final class Status {
        // Work In Progress - escenarios en desarrollo
        public static final String WIP = "@WIP";

        // Escenarios temporalmente deshabilitados
        public static final String IGNORE = "@ignore";

        // Escenarios pendientes de implementación
        public static final String PENDING = "@Pending";
    }

    /*
     * COMBINACIONES COMUNES DE FILTROS
     */
    public static final class FilterExamples {
        // Solo pruebas críticas y rápidas
        public static final String SMOKE_ONLY = "@SmokeTest";

        // Todas las pruebas de login
        public static final String LOGIN_COMPLETE = "@Login";

        // Casos positivos únicamente
        public static final String POSITIVE_ONLY = "@Positive and not @Negative";

        // Excluir pruebas en desarrollo
        public static final String PRODUCTION_READY = "not @WIP and not @ignore";

        // Solo pruebas con datos múltiples
        public static final String DATA_DRIVEN_ONLY = "@DataDriven";

        // Regresión completa (críticas + regresión)
        public static final String FULL_REGRESSION = "@SmokeTest or @Regression";

        // Pruebas de seguridad
        public static final String SECURITY_SUITE = "@Security or @Validation";
    }

    /*
     * MÉTODOS UTILITARIOS
     */
    // Valida si un tag sigue las convenciones del proyecto
    public static boolean isValidTag(String tag) {
        return tag != null && tag.startsWith("@") && tag.length() > 1;
    }
    // Formatea un tag para asegurar que empiece con @
    public static String formatTag(String tag) {
        if (tag == null || tag.isEmpty()) {
            return "@UnknownTag";
        }
        return tag.startsWith("@") ? tag : "@" + tag;
    }
}
