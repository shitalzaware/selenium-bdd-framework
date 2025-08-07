package PageObjects;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ChangePasswordPage {
    
	public WebDriver driver;
    public Actions act;
    public WebDriverWait wait;
 
	    public ChangePasswordPage(WebDriver driver) throws IOException {
			this.driver = driver;
			 act = new Actions(driver);
			  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		}
	    
	    By changePasswordTab = By.xpath("//span[text()='Change Password']");
	    By currentPasswordTextField = By.xpath("//input[@name='oldpassword']");
	    By newPasswordTextField = By.xpath("//input[@name='newpassword']");
	    By confirmNewPasswordTextField = By.xpath("//input[@name='confirmnewpassword']");
	    By updateNow = By.xpath("//button[text()='Update Now']");
	    By successPopUpAfterChangePassword = By.xpath("//div[@class='profileverify-toaster-content-right-subtitle']");
	    By changePasswordTiltleLabel = By.xpath("//div[@class='changepassword-form-container-title']");
	    By closeButton = By.xpath("//div[@class='container-close flex al-center jc-center']");
	    
	    
	    
	    public void enterCurrentPasswordInTextField(String currentPass) {
	    	driver.findElement(currentPasswordTextField).sendKeys(currentPass);
		}
	    
	    public void enterNewPasswordTextField(String newPassword) {
	    	driver.findElement(newPasswordTextField).sendKeys(newPassword);
	    }
	    
	    public void enterConfirmNewPasswordTextField(String confirmNewPassword) {
	    	driver.findElement(confirmNewPasswordTextField).sendKeys(confirmNewPassword);
	    }
	    
	    
	    
	  //Sanity
	    public boolean validateCurrentPasswordTextField() {
			return driver.findElement(currentPasswordTextField).isDisplayed();
		}
		
		public boolean validateNewPasswordTextField() {
			return driver.findElement(newPasswordTextField).isDisplayed();
		}
		
		public boolean validateConfirmNewPasswordTextField() {
			return driver.findElement(confirmNewPasswordTextField).isDisplayed();
		}
		
		public boolean validateUpdateNow() {
			return driver.findElement(updateNow).isDisplayed();
		}
		
		public boolean validateChangePasswordTiltleLabel() {
			return driver.findElement(changePasswordTiltleLabel).isDisplayed();
		}
		
		public boolean validateCloseButton() {
			return driver.findElement(closeButton).isDisplayed();
		}

	    public boolean validateSuccessPopUpAfterChangePassword() {
	    	wait.until(ExpectedConditions.presenceOfElementLocated(successPopUpAfterChangePassword));
	    	return driver.findElement(successPopUpAfterChangePassword).isDisplayed();
	    }
		
		//click action
		public void clickOnCloseButton() {
			driver.findElement(closeButton).click();
		}
		
		public void clickOnUpdateNow() {
			driver.findElement(updateNow).click();
		}
		
		public void clickOnChangePasswordTab() {
	    	wait.until(ExpectedConditions.elementToBeClickable(changePasswordTab));
	    	driver.findElement(changePasswordTab).click();
	    }			
}
