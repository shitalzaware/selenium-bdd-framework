package PageObjects;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import util.TestContextSetup;

public class MyApplicationPage {
     public WebDriver driver;
     public Actions act;
     public WebDriverWait wait;
           
  
		public MyApplicationPage(WebDriver driver) throws IOException {
			this.driver = driver;
			 act = new Actions(driver);
			  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		}
		
        //xpaths 
		//MyAdshboard screen
	    By timesProLogo = By.xpath("//img[@class='logo-image']");
	    By dashboardTab = By.xpath("//a[text()='Dashboard']");
	    By myApplicationTab = By.xpath("//a[text()='My Applications']");	
	    By myApplicationLabel = By.xpath("//div[@class='activities-container-title']");
		By profileIcon = By.xpath("//span[@class='MuiTouchRipple-root css-w0pj6f']");
		
		
		public boolean validateTimesProLogo() {
			return driver.findElement(timesProLogo).isDisplayed();
		}
		
		public boolean validateDashboardTab() {
			return driver.findElement(dashboardTab).isDisplayed();
		}
		
		public boolean validateMyApplicationTab() {
			return driver.findElement(myApplicationTab).isDisplayed();
		}
		
		public boolean validateProfileIcon() {
			return driver.findElement(profileIcon).isDisplayed();
		}	
		
		//get text on My application screen
		
		public String getTextOnMyApplicationLabel() {
			return driver.findElement(myApplicationLabel).getText();
		}
		
}

