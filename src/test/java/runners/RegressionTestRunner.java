package runners;

import static io.cucumber.junit.platform.engine.Constants.*;
import org.junit.platform.suite.api.*;

/**
 * Runner para Pruebas de Regresión completas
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
                "html:target/cucumber-reports-regression/cucumber-html-reports, " +
                "json:target/cucumber-reports-regression/cucumber.json, " +
                "junit:target/cucumber-reports-regression/cucumber.xml"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "@Regression or @SmokeTest"  // Combinar regresión y smoke tests
)
@ConfigurationParameter(
        key = EXECUTION_DRY_RUN_PROPERTY_NAME,
        value = "false"
)
public class RegressionTestRunner {
}
