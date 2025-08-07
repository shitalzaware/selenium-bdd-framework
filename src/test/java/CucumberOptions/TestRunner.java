package
CucumberOptions;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/java/features",
		glue = "stepdefination",tags = "@ULJ_unverified_Login_closeOTP_again_Login_",
		 plugin = {"pretty","html:target/cucumber.html","json:target/cucumber.json",
				"junit:target/cucumber.xml","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"rerun:target/failed_scenarios.txt"}, 
		 dryRun = false , monochrome = true)
public class TestRunner extends AbstractTestNGCucumberTests{
	
}