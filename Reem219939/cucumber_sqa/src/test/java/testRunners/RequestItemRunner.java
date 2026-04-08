package testRunners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/RequestItem.feature",
    glue = "stepDefinitions",
    plugin = {"pretty", "html:target/request-item-report.html"},
    monochrome = true
)
public class RequestItemRunner  {
}
