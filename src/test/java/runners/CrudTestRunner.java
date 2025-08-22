package runners;

import static io.cucumber.junit.platform.engine.Constants.*;
import org.junit.platform.suite.api.*;

/**
 * Runner específico para operaciones CRUD (Create, Read, Update, Delete)
 * @author Tolevats
 * @version 1.0
 */
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "steps"
)
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, " +
                "html:target/cucumber-reports-crud/cucumber-html-reports, " +
                "json:target/cucumber-reports-crud/cucumber.json, " +
                "junit:target/cucumber-reports-crud/cucumber.xml"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "@CRUD or @Registro"  // Ejecutar escenarios CRUD y Registro
)
@ConfigurationParameter(
        key = EXECUTION_DRY_RUN_PROPERTY_NAME,
        value = "false"
)

public class CrudTestRunner {
}
