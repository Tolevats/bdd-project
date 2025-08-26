package runners;

import static io.cucumber.junit.platform.engine.Constants.*;
import org.junit.platform.suite.api.*;

/**
 * Runner principal para ejecutar TODAS las pruebas de Cucumber
 * @author Tolevats
 * @version 1.2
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
                "html:target/cucumber-html-reports, " +
                "json:target/cucumber-json-reports/cucumber.json, " +
                "junit:target/cucumber-junit-reports/cucumber.xml" +
                "timeline:target/cucumber-timeline"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "not @ignore and not @WIP"
)
@ConfigurationParameter(
        key = EXECUTION_DRY_RUN_PROPERTY_NAME,
        value = "false"
)
public class TestRunner {
}
