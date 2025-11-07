package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/java/features",
		glue = "steps",
		monochrome = true,
		dryRun= false,
		tags = "@Regression"
		
		)
public class RunnerTest extends AbstractTestNGCucumberTests{

}
