package Testrunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/resources/Features/1_Hirelogin.feature",
                "src/test/resources/Features/Company.feature",
                "src/test/resources/Features/Job.feature"
        },
        glue = "TestSteps",
        dryRun = false,
       // tags = " @login or @company or @jobs",
        plugin = {"pretty", "html:target/reports/cucumber_report.html"}
)

public class RunApp {
}
