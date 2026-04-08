package testRunners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/SupportSearchInvalid.feature",
    glue = "stepDefinitions",
    plugin = {"pretty", "html:target/support-search-report-Invalid.html"},
    monochrome = true
)
public class SupportSearchStepsInvalidRunner  {
}
