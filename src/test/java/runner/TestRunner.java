package runner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;
import io.cucumber.junit.platform.engine.Constants;

import static io.cucumber.junit.platform.engine.Constants.*;



@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("feature") // Assuming features are in src/test/resources/feature
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "test.step_definition, test.hooks" // **<-- The most likely fix area**
)
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty," +
                "json:target/cucumber.json," +
                "html:target/cucumber-html-report"
        // Remove ExtentCucumberAdapter if you don't use it:
        // + "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "not @skip"
)

class TestRunner {
}
