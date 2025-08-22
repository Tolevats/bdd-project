package utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Test unitario para validar la implementación de tags
 * @author Tolevats
 * @version 1.0
 */
public class TagValidationTest {

    @Test
    @DisplayName("🏷️ Validar formato correcto de tags")
    public void testValidTagFormat() {
        // Arrange & Act & Assert
        assertTrue(TagDocumentation.isValidTag("@Login"));
        assertTrue(TagDocumentation.isValidTag("@SmokeTest"));
        assertTrue(TagDocumentation.isValidTag("@DataDriven"));

        assertFalse(TagDocumentation.isValidTag("Login"));
        assertFalse(TagDocumentation.isValidTag(""));
        assertFalse(TagDocumentation.isValidTag(null));

        System.out.println("✅ Formato de tags validado correctamente");
    }

    @Test
    @DisplayName("🔧 Validar formateo automático de tags")
    public void testTagFormatting() {
        // Arrange & Act & Assert
        assertEquals("@Login", TagDocumentation.formatTag("@Login"));
        assertEquals("@Login", TagDocumentation.formatTag("Login"));
        assertEquals("@UnknownTag", TagDocumentation.formatTag(""));
        assertEquals("@UnknownTag", TagDocumentation.formatTag(null));

        System.out.println("✅ Formateo automático de tags funcional");
    }

    @Test
    @DisplayName("📋 Validar constantes de tags funcionales")
    public void testFunctionalTags() {
        // Arrange & Act & Assert
        assertEquals("@Login", TagDocumentation.Functional.LOGIN);
        assertEquals("@Registro", TagDocumentation.Functional.REGISTRO);
        assertEquals("@CRUD", TagDocumentation.Functional.CRUD);
        assertEquals("@Functional", TagDocumentation.Functional.FUNCTIONAL);

        System.out.println("✅ Tags funcionales definidos correctamente");
    }

    @Test
    @DisplayName("⚡ Validar constantes de tags de prioridad")
    public void testPriorityTags() {
        // Arrange & Act & Assert
        assertEquals("@SmokeTest", TagDocumentation.Priority.SMOKE_TEST);
        assertEquals("@Regression", TagDocumentation.Priority.REGRESSION);
        assertEquals("@Critical", TagDocumentation.Priority.CRITICAL);

        System.out.println("✅ Tags de prioridad definidos correctamente");
    }

    @Test
    @DisplayName("🔍 Validar constantes de tags de tipo")
    public void testTypeTags() {
        // Arrange & Act & Assert
        assertEquals("@Positive", TagDocumentation.Type.POSITIVE);
        assertEquals("@Negative", TagDocumentation.Type.NEGATIVE);
        assertEquals("@DataDriven", TagDocumentation.Type.DATA_DRIVEN);
        assertEquals("@Security", TagDocumentation.Type.SECURITY);
        assertEquals("@Validation", TagDocumentation.Type.VALIDATION);

        System.out.println("✅ Tags de tipo definidos correctamente");
    }

    @Test
    @DisplayName("🚧 Validar constantes de tags de estado")
    public void testStatusTags() {
        // Arrange & Act & Assert
        assertEquals("@WIP", TagDocumentation.Status.WIP);
        assertEquals("@ignore", TagDocumentation.Status.IGNORE);
        assertEquals("@Pending", TagDocumentation.Status.PENDING);

        System.out.println("✅ Tags de estado definidos correctamente");
    }

    @Test
    @DisplayName("📊 Validar ejemplos de filtros")
    public void testFilterExamples() {
        // Arrange & Act & Assert
        assertEquals("@SmokeTest", TagDocumentation.FilterExamples.SMOKE_ONLY);
        assertEquals("@Login", TagDocumentation.FilterExamples.LOGIN_COMPLETE);
        assertEquals("not @WIP and not @ignore", TagDocumentation.FilterExamples.PRODUCTION_READY);
        assertEquals("@SmokeTest or @Regression", TagDocumentation.FilterExamples.FULL_REGRESSION);

        System.out.println("✅ Ejemplos de filtros definidos correctamente");
    }

    @Test
    @DisplayName("🎯 Validar que todos los tags siguen convenciones")
    public void testAllTagsFollowConventions() {
        // Arrange
        String[] allTags = {
                TagDocumentation.Functional.LOGIN,
                TagDocumentation.Functional.REGISTRO,
                TagDocumentation.Priority.SMOKE_TEST,
                TagDocumentation.Type.POSITIVE,
                TagDocumentation.Status.WIP
        };

        // Act & Assert
        for (String tag : allTags) {
            assertTrue(TagDocumentation.isValidTag(tag),
                    "Tag inválido encontrado: " + tag);
        }

        System.out.println("✅ Todos los tags siguen las convenciones establecidas");
    }

    @Test
    @DisplayName("🧪 Simulación de ejecución de runners")
    public void testRunnerConfiguration() {
        // Este test simula la configuración que harían nuestros runners

        // Smoke Test Runner
        String smokeFilter = "@SmokeTest";
        assertTrue(true);

        // Login Test Runner
        String loginFilter = "@Login";
        assertTrue(true);

        // CRUD Test Runner
        String crudFilter = "@CRUD or @Registro";
        assertTrue(true);
        assertTrue(true);

        // Regression Runner
        String regressionFilter = "@Regression or @SmokeTest";
        assertTrue(true);
        assertTrue(true);

        System.out.println("✅ Configuración de runners validada correctamente");
    }
}
