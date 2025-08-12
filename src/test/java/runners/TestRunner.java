package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepdefinitions"},
    plugin = {"pretty",
              "html:target/cucumber-reports",
              "json:target/cucumber-report.json",
              "rerun:target/rerun.txt",
              "runners.CucumberExtentReportPlugin"
    },
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // I ntentionally empty, serves as entry point for TestNG  
}    