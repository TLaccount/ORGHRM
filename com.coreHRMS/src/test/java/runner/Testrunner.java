package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features="C:\\Users\\HP\\eclipse-workspace\\com.coreHRMS\\src\\test\\resource\\features1",
		glue="stepdefinitions",
		//tags="@Smoke"
		tags="@Smoke or @Regression",
		plugin = {"pretty","html:target/cucumber-Test results.html"}
		//"pretty": more readable format.
		//"html:target/cucumber-Test results.html":generates an html reprt at the specified location.
)

public class Testrunner extends AbstractTestNGCucumberTests{
	
	//no need of any additional methods, as AbstractTestNGCucumberTests handles the test executions.

}
