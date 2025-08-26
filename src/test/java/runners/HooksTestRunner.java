package runners;

import static io.cucumber.junit.platform.engine.Constants.*;
import org.junit.platform.suite.api.*;

/**
 * Runner específico para validar el funcionamiento de Hooks
 * @author Tolevats
 * @version 1.0
 */
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "steps, hooks"
)
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, " +
                "html:target/cucumber-reports-hooks/cucumber-html-reports, " +
                "json:target/cucumber-reports-hooks/cucumber.json, " +
                "junit:target/cucumber-reports-hooks/cucumber.xml"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "@Hooks"  // Solo ejecutar escenarios de validación de hooks
)
@ConfigurationParameter(
        key = EXECUTION_DRY_RUN_PROPERTY_NAME,
        value = "false"
)
public class HooksTestRunner {
}
