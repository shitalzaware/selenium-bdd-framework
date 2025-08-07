package stepdefination;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.reporter.FileUtil;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import util.TestContextSetup;

public class Hooks {

	public TestContextSetup testContextSetup;
	public Hooks(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}
	
	@After 
	public void afterValidation() throws IOException, InterruptedException {
		testContextSetup.testBase.WebdriverManaGer().quit();
		Thread.sleep(2000);
	}
	
	@AfterStep
	public void screenShot(Scenario scenario) throws IOException {
		WebDriver driver = testContextSetup.testBase.WebdriverManaGer();
		if (scenario.isFailed()) {
			File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			byte[] byteFile = FileUtils.readFileToByteArray(source);
			scenario.attach(byteFile, "image/png", "image");
		}
		
	}
	
	
}
