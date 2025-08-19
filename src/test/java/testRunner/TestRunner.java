package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepDefinitions", "hooks"},
    plugin = {"pretty","html:target/cucumber-report.html",
    		  "json:target/cucumber-reports/cucumber.json"},
              
    monochrome = true,
    publish=true
)
public class TestRunner {

}
