package runners;

import static io.cucumber.junit.platform.engine.Constants.*;
import org.junit.platform.suite.api.*;

/**
 * Runner específico para la funcionalidad de Login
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
                "html:target/cucumber-reports-login/cucumber-html-reports, " +
                "json:target/cucumber-reports-login/cucumber.json, " +
                "junit:target/cucumber-reports-login/cucumber.xml"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "@Login"  // Solo ejecutar escenarios de login
)
@ConfigurationParameter(
        key = EXECUTION_DRY_RUN_PROPERTY_NAME,
        value = "false"
)

public class LoginTestRunner {
}
