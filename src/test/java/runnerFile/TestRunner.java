package runnerFile;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= {"C:\\Users\\ADMIN\\eclipse-workspace\\Cucumber_Tutorials_Framework\\features\\login.feature", "C:\\Users\\ADMIN\\eclipse-workspace\\Cucumber_Tutorials_Framework\\features\\search.feature"},
		glue= {"stepDefinition"},
		plugin = {"pretty", "html:target/cucumber-reports"},
		monochrome = true,
		dryRun=false, //It will check if automation scripts are written correctly or not
		publish = true	
		)

public class TestRunner extends AbstractTestNGCucumberTests{

}
