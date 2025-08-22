package runners;

import static io.cucumber.junit.platform.engine.Constants.*;
import org.junit.platform.suite.api.*;

/**
 * Runner específico para ejecutar Scenario Outlines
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
                "html:target/cucumber-reports-outline/cucumber-html-reports, " +
                "json:target/cucumber-reports-outline/cucumber.json, " +
                "junit:target/cucumber-reports-outline/cucumber.xml"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "@DataDriven"  // Solo ejecutar Scenario Outlines marcados con @DataDriven
)
@ConfigurationParameter(
        key = EXECUTION_DRY_RUN_PROPERTY_NAME,
        value = "false"
)
public class ScenarioOutlineRunner {
}
