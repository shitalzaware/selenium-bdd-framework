package PageObjects;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CountryCodePage {
    
	public WebDriver driver;
    public Actions act;
    public WebDriverWait wait;

	    public CountryCodePage(WebDriver driver) throws IOException {
			this.driver = driver;
			 act = new Actions(driver);
			  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		}
	    
	    By welocomeToTimesLable = By.xpath("//div[@class='start-login-container-title']");
	    By welcomeBackLabel = By.xpath("//div[@class='user-login-container-title']");
	    By joinTimesLabel = By.xpath("//div[@class='user-register-container-title']");
	    By countryFlagIcon = By.xpath("//div[@class='select--label-value']");
	    By forgotPassword = By.xpath("//span[@class='hyperlink-cta']"); 
	    By forgotPassLabel = By.xpath("//div[@class='forgotpassword-form-container-title']");
	    
	    public String getWelcomeToTimesLabel() {
	    	return driver.findElement(welocomeToTimesLable).getText();
	    }
	    
	    public String getWelcomeBackLabel() {
	    	return driver.findElement(welcomeBackLabel).getText();
		}
	    
	    public String getJoinTimesLabel() {
	    	return driver.findElement(joinTimesLabel).getText();
		}
	    
	    public String getForgotPassLablel() {
			return driver.findElement(forgotPassLabel).getText();
	    }
	    
	    public boolean validatecountryFlagIcon() {
			return driver.findElement(countryFlagIcon).isDisplayed();
        }
	    
	    public void clickOnForgotPasswordButton() {
	    	driver.findElement(forgotPassword).click();
	    }
	    
	    public void clickOnCountryFlagIcon() {
	    	driver.findElement(countryFlagIcon).click();
	    } 
	    
	    public String getCountryFlagIcon() {
			return driver.findElement(countryFlagIcon).getAttribute("title");
        }
}
