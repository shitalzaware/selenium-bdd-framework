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

public class DashboardPage {
     public WebDriver driver;
     public Actions act;
     public WebDriverWait wait;
           
  
		public DashboardPage(WebDriver driver) throws IOException {
			this.driver = driver;
			 act = new Actions(driver);
			  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		}
		
        //xpaths 
		//MyAdshboard screen
		By successPopUpAfterLogIn = By.xpath("//div[@class='welcome-back-toaster-content-right']");
	    By timesProLogo = By.xpath("//img[@class='logo-image']");
	    By dashboardTab = By.xpath("//a[text()='Dashboard']");
	    By myApplicationTab = By.xpath("//a[text()='My Applications']");
	    By welcomeBackLabelOnDashboard = By.xpath("//div[@class='dashboard-container-title']");		
		By profileIcon = By.xpath("//span[@class='MuiTouchRipple-root css-w0pj6f']");
		By recentActivitiesLabel = By.xpath("//div[@class='activities-container-title px-gtr']");
		By coursesTilesOnRecentTab = By.xpath("//div[@class='cardcontainer-description']");
		By lazyLoader = By.xpath("//div[@class='flex card-grid-container lazy-loader']");
		By fullNameOnDashboard = By.xpath("//div[@class='dashboard-container-title-name']");
		By coursesOnLoader = By.xpath("//div[@class='cardcontainer-description']");
		
		
		public boolean validateSuccessPopUpAfterExistLogIn() {
			return driver.findElement(successPopUpAfterLogIn).isDisplayed();
		}
		
		public boolean validateTimesProLogo() {
			return driver.findElement(timesProLogo).isDisplayed();
		}
		
		public boolean validateDashboardTab() {
			return driver.findElement(dashboardTab).isDisplayed();
		}
		
		public boolean validateMyApplicationTab() {
			return driver.findElement(myApplicationTab).isDisplayed();
		}
		
		public boolean validateWelcomeBackLabelOnDashboard() {
			wait.until(ExpectedConditions.presenceOfElementLocated(welcomeBackLabelOnDashboard));
			return driver.findElement(welcomeBackLabelOnDashboard).isDisplayed();
		}
		
		public boolean validateProfileIcon() {
			return driver.findElement(profileIcon).isDisplayed();
		}
		
		public boolean validateLazyLoader() {
			return driver.findElement(lazyLoader).isDisplayed();
		}
		
		//click action on dashboard screen
		public void clickOnProfileAvtar() {
			driver.findElement(profileIcon).click();
		}
		
		public void clickOnDashboardTab() {
			driver.findElement(dashboardTab).click();
		}
		
		public void clickOnMyApplicationTab() {
			driver.findElement(myApplicationTab).click();
		}
		
		public String getCoursesAvailableOnTiles() {
			return driver.findElements(coursesTilesOnRecentTab).get(0).getText();
		}
		
		//get text on dashboard screen
		 
		public String getTextOnSuccessPopUpAfterLogIn() {
			return driver.findElement(successPopUpAfterLogIn).getText(); 
		}
		
		public String getTextOnFirstCoursesWithLoader() {
			return driver.findElements(coursesOnLoader).get(0).getText(); 
		}
		
		public String getTextOnSecondCoursesWithLoader() {
			return driver.findElements(coursesOnLoader).get(1).getText(); 
		}
		
		public String getTextOnThirdCoursesWithLoader() {
			return driver.findElements(coursesOnLoader).get(2).getText(); 
		}
          
		public String getTextOnWelcomeBackLabelOnDashboard() {
			 return driver.findElement(welcomeBackLabelOnDashboard).getText(); 
		}
		 
		public String getTextOnFullNameOnDashboard() {
			return driver.findElement(fullNameOnDashboard).getText(); 
		}
		 
	    public String getSuccessMessageTextPopUpAfterLogin() {
		    wait.until(ExpectedConditions.presenceOfElementLocated(successPopUpAfterLogIn));
		return driver.findElement(successPopUpAfterLogIn).getText();		 
		}
			
		public boolean validateSuccessMessagePopUpAfterLogin() {
			wait.until(ExpectedConditions.presenceOfElementLocated(successPopUpAfterLogIn));	
			return driver.findElement(successPopUpAfterLogIn).isDisplayed();
		}	
}