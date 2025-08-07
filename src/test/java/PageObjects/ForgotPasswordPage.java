package PageObjects;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import util.GenericUtils;

public class ForgotPasswordPage {
	public WebDriver driver;
    public Actions act;
    public WebDriverWait wait;
 
	    public ForgotPasswordPage(WebDriver driver) throws IOException {
			this.driver = driver;
			 act = new Actions(driver);
			  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		}
	    
	    By forgotPasswordLink = By.xpath("//a[@class='MuiTypography-root MuiTypography-inherit MuiLink-root MuiLink-underlineHover  css-r8f5pj']");
	    By sendOTPButton = By.xpath("//button[text()='Send OTP']");
	    By resetNewPassField = By.xpath("//input[@name='newpassword']");
	    By resetConfirmField = By.xpath("//input[@name='confirmnewpassword']");
	    By updateNowButton = By.xpath("//div[@class='confirmpassowrd-form-container-form-box-button']");
	    By changePassButton = By.xpath("//button[text()='Change Password']");
	    By successMessageOnChangePassword = By.xpath("//div[@class='profileverify-toaster-content-right-subtitle']");
	    
	    
	    //sanity testing
	    public boolean validateForgotPasswordLink() {
	    	return driver.findElement(forgotPasswordLink).isDisplayed();
	    }
	    
	    public boolean validateSendOTPButton() {
	    	return driver.findElement(sendOTPButton).isDisplayed();
	    }
	    
	    
	    public boolean validateSuccessMessageOnChangePassword() {
	    	return driver.findElement(successMessageOnChangePassword).isDisplayed();
	    }
	    
	    
	    //click action
	    public void clickOnForgotPasswordLink() {
	    	driver.findElement(forgotPasswordLink).click();
	    }
	    
	    public void clickOnSendOTPButton() {
	    	driver.findElement(sendOTPButton).click();
	    }
	    
	    public void clickOnUpdateNowButton() {
	    	driver.findElement(updateNowButton).click();
	    }
	    
	    
	    public void clickOnChangePassButton() {
	    	driver.findElement(changePassButton).click();
	    }
	    
	    //sendkeys    
	    public void fillDataInResetNewPassField(String pass) {
	    	driver.findElement(resetNewPassField).sendKeys(pass);
	    }
	    
	    public void fillDataInResetConfirmField(String pass) {
	    	driver.findElement(resetConfirmField).sendKeys(pass);
	    }
	    
	    
	    //get text 
	    public String getDataWithSuccessMessageOnChangePassword() {
	    	return driver.findElement(successMessageOnChangePassword).getText();
	    }  
 
}
