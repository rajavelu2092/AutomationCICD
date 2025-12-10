package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="src/test/java/features",
		glue="rahulshettyacademy.StepDefinition",
		monochrome = true,tags = "@Regression", plugin= {"pretty","html:target/cucumber.html"})
public class TestNGtestRunner extends AbstractTestNGCucumberTests {
	
}



