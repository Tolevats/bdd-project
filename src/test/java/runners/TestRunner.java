package runners;

import static io.cucumber.junit.platform.engine.Constants.*;
import org.junit.platform.suite.api.*;

/**
 * Clase principal para ejecutar todas las pruebas de Cucumber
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
        value = "pretty, html:target/cucumber-html-reports, json:target/cucumber-json-reports/cucumber.json, junit:target/cucumber-junit-reports/cucumber.xml"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "not @ignore"  // Excluir tests marcados como @ignore
)
public class TestRunner {
    // Cucumber se encarga de todo el resto automáticamente
}
