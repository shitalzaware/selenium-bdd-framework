package PageObjects;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import util.GenericUtils;
import util.TestContextSetup;

public class LandingPage {
     public WebDriver driver;
     public Actions act;
     public WebDriverWait wait;
        
	  
	    By seconadaryUserInAvtarIcon = By.xpath("//span[@class='unverified']"); 
	    By nicknameInAvtarIcon = By.xpath("//div[@class='user-profile-container-header-right-username']");
	    
	    	    		
        //xpaths 
		//Welcome to TimesPro
		By imageOnLogInScreen = By.xpath("//img[@alt='bg-image' and @class='login-popup-container-left--bg-image']");
		By imageTitleOnLogInScreen = By.xpath("//div[@class='login-popup-container-left--title bold']");
	    By welcomeTitleLabel = By.xpath("//div[@class='start-login-container-title']");
	    By termsAndCondLink = By.xpath("//a[text()='T&C  ']");
	    By policyLink = By.xpath("//a[text()='Privacy Policy  ']");
	    By backIcon = By.xpath("//div[@class='container-close flex al-center jc-center']");
	    By logInButton = By.xpath("//div[@class='ulj-login-desktop']");
	    By emailTextbox = By.xpath("//input[@name='username']");
	    By continueButton = By.xpath("//button[text()='Continue']");
	    By countryFlagIcon = By.xpath("//div[@class='selected-flag']");
	    By emailIcon = By.xpath("//*[local-name()='svg' and @data-testid='MailOutlineOutlinedIcon']/*[local-name()='path']");
	    By showPasswordIcon = By.xpath("//*[name()='svg']//*[@d='m14.53 9.47-5.06 5.06a3.576 3.576 0 1 1 5.06-5.06Z']");
	    By countryFlagDropD = By.xpath("//ul[@class='country-list phone-field-dropdown']");
	    By errorMessageBelowpassword = By.xpath("//p[@class='MuiFormHelperText-root Mui-error css-1ql8b98']");
	   
	    
	    
	    //Welcome back
	    By imageOnLogInScreenWithExistUser = By.xpath("//img[@class='login-popup-container-left--bg-image']");
	    By welcomeBackTitleLabel = By.xpath("//div[@class='user-login-container-title mb-18']");
	    By keepMeSignedInButton = By.xpath("//span[text()='Keep me signed in']");
	    By forgotPassButton = By.xpath("//a[text()='Forgot Password?']");
	    By passwordTextbox = By.xpath("//input[@name='password']");
	    By continueButton1 = By.xpath("//button[text()='Continue']");
	    By yourEmailOrPhoneField = By.xpath("//input[@name='username']");
	    By avtarIcon = By.xpath("//div[@class='profilemenu']");
	    By userNameOnIcon = By.xpath("//span[@class='verified']");

	    //google login
	    By googleLogIntab = By.xpath("//div[@class='google flexbox-center cursor-pointer']");
		By googleUsernameTextBox = By.xpath("//input[@type='email']");
		By googleEmailNextbutton = By.xpath("//div[@id='identifierNext']");
		By googlePasswordTextBox = By.xpath("//input[@type='password']");
		By googlePassNextbutton = By.xpath("//div[@id='passwordNext']");
		
		//non registered //join times
		By passwordTextboxForNewUser = By.xpath("//input[@type='password']");
		By proceedButton = By.xpath("//button[text()='Proceed']");
		
		By continueButtonForNewUser = By.xpath("//button[text()='Continue']");
		
		By avtarIcon1 = By.xpath("//div[@class='profilemenu']");
		By successPopUpAfterLogInNewuser = By.xpath("//div[@class='welcome-toaster-content-right-text']");
		By joinTimesTitleLabel = By.xpath("//div[@class='user-register-container-title']");
				
		By setPasswordTextbox = By.xpath("//input[@id='password']");
		
		
		public LandingPage(WebDriver driver) throws IOException {
			this.driver = driver;
			 act = new Actions(driver);
			  wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		}
				
		public void clickLogInButton() throws InterruptedException {
			driver.findElement(logInButton).click();
			/*act.moveToElement(driver.findElement(logInButton)).click().build().perform();
			try {
			driver.findElement(emailTextbox).isDisplayed();
			}
            catch(Exception NoSuchElementException) {
            	driver.findElement(backIcon).click();
            	Thread.sleep(2000);
            	driver.findElement(logInButton).click();
            }*/
		}
		
		public void sendValidDataInUserTextBox(String user) {
			act.moveToElement(driver.findElement(emailTextbox)).sendKeys(user).build().perform();
		}
		
		public void clickOnContinueButton() {
			driver.findElement(continueButton).click();
		}
		
		public void clickOnContinue1Button() {
			driver.findElement(continueButton1).click();
		}
		
		public void clickOnShowPasswordIcon() {
			driver.findElement(showPasswordIcon).click();
		}

		public void clickOnAvtar() throws InterruptedException {
			act.moveToElement(driver.findElement(avtarIcon)).click().build().perform();
			Thread.sleep(3000);
		}
		
		public String getUserNameFromProfile() {
			
			return driver.findElement(userNameOnIcon).getText();
		}
				
	    public String getLandingPageTitle() {
		    return driver.getTitle();
	    }
		

		//google login
		public void clickOnGoogleLogIn(){
		act.moveToElement(driver.findElement(googleLogIntab)).click().build().perform();
		}

		public void clickOnNextEmailButtonOnGoogleLogIn() throws InterruptedException {
	    act.moveToElement(driver.findElement(googleEmailNextbutton)).click().build().perform();
			
		}
		
		public void clickOnNextPassButtonOnGoogleLogIn() throws InterruptedException {
			act.moveToElement(driver.findElement(googlePassNextbutton)).click().build().perform();	
		}
		
		public void clickOnProceedButtonOnNewUser() throws InterruptedException {
		act.moveToElement(driver.findElement(proceedButton)).click().build().perform();	
		}
		
	    //send data
		public void sendValidDataInPassTextBox(String pass) {
			driver.findElement(passwordTextbox).sendKeys(pass);
		}
	    
        public void sendValidDataInPassTextBoxForNewUser(String pass) throws InterruptedException{
        	GenericUtils.clearWebField(driver.findElement(passwordTextboxForNewUser));
        	act.moveToElement(driver.findElement(passwordTextboxForNewUser)).sendKeys(pass).build().perform();
        	Thread.sleep(2000);
        }
		public void enterPasswordOnGoogleLogIn(String pass) {
			act.moveToElement(driver.findElement(googlePasswordTextBox)).click().sendKeys(pass).build().perform();
		}
		
		public void enterUsernameOnGoogleLogIn(String gmailId) throws InterruptedException {
			driver.findElement(googleUsernameTextBox).sendKeys(gmailId);
			
		}
		//sanity
		//Welcome back
		public boolean validateImageOnLogInScreenWithExistUser() {
			return driver.findElement(imageOnLogInScreenWithExistUser).isDisplayed();
		}
		
		public boolean validateKeepMeSignedInButton() {
			return driver.findElement(keepMeSignedInButton).isDisplayed();
		}
		
		public boolean validateWelcomeBackTitleLabel() {
			return driver.findElement(welcomeBackTitleLabel).isDisplayed();
		}
		
		public boolean validateForgotPassButton() {
			return driver.findElement(forgotPassButton).isDisplayed();
		}
		
		public boolean validateEnterPassField() {
			wait.until(ExpectedConditions.visibilityOfElementLocated(passwordTextbox));
			return driver.findElement(passwordTextbox).isDisplayed();
		}
		
		
		//Welcome to TimesPro
					
		public boolean validateImageOnLogInScreen() {
			wait.until(ExpectedConditions.visibilityOfElementLocated(imageOnLogInScreen));
			return driver.findElement(imageOnLogInScreen).isDisplayed();
		}
		
		public boolean validateWelcomeTitleLabel() {
			return driver.findElement(welcomeTitleLabel).isDisplayed();
		}
		
		public boolean validateYourEmailOrPhoneField() {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(yourEmailOrPhoneField)).isDisplayed();
			
		}
		
		public boolean validateProfileIcon(){
			System.out.println("-=-=-=-=-Avtar is displayed-=-=---");
			return driver.findElement(avtarIcon).isDisplayed();	
		}
		
		public boolean validateContinueButton() {
			return driver.findElement(continueButton).isDisplayed();
		}
		
		public boolean validateTermsAndCondLink() {
			return driver.findElement(termsAndCondLink).isDisplayed();
		}
		
		public boolean validatePolicyLink() {
			return driver.findElement(policyLink).isDisplayed();
		}
		
		public boolean validateBackIcon() {
			return driver.findElement(backIcon).isDisplayed();
		}	
		
		public boolean validatecountryFlagIcon() {
			return driver.findElement(countryFlagIcon).isDisplayed();
        }
			
		public boolean validateEmailIcon() {
			return driver.findElement(emailIcon).isDisplayed();
		}
		
		public boolean validateJoinTimesTitleLabel() {
			return driver.findElement(joinTimesTitleLabel).isDisplayed();
		}
		
		public boolean validateProceedButton() {
			return driver.findElement(proceedButton).isDisplayed();
		}
		
		public boolean validateErrorMessageBelowpassword() {
			return driver.findElement(errorMessageBelowpassword).isDisplayed();
		}
		
		public boolean validateShowPasswordIcon() {
			return driver.findElement(showPasswordIcon).isDisplayed();
        }
		
		public boolean validateSuccessMessagePopUpAfterLoginNewUser() {
			wait.until(ExpectedConditions.presenceOfElementLocated(successPopUpAfterLogInNewuser));
			return driver.findElement(successPopUpAfterLogInNewuser).isDisplayed();
		}
		
		//get text on welcome to times screen
		public String getSuccessPopUpMessagedetails() {
			return driver.findElement(successPopUpAfterLogInNewuser).getText();
		}	
		
		public String getTextOnImageTitleOnLoginScreen() {
			return driver.findElement(imageOnLogInScreen).getText(); 
		}
		
		public String getTextOnWelcomeTitleLabel() {
			return driver.findElement(welcomeTitleLabel).getText(); 
		}
		
		//get text on welcome back
		public String getTextOnWelcomeBackTitleLabel() {
			return driver.findElement(welcomeBackTitleLabel).getText(); 
		}
		
		public String getTextOnKeepMeSignedInButton() {
			return driver.findElement(keepMeSignedInButton).getText(); 
		}

		public String getTextOnGoogleLogIntab() {
			return driver.findElement(googleLogIntab).getText(); 
		}
		
		public String getTextOnsuccessPopUpAfterLogInNewuser() {
			return driver.findElement(successPopUpAfterLogInNewuser).getText(); 
		}
		
		public String getOtpFromMail(String emailBody ) throws JsonMappingException, JsonProcessingException {
			String jsonString = emailBody;
				ObjectMapper mapper = new ObjectMapper();
				JsonNode rootNode = mapper.readTree(jsonString);
				JsonNode hobbiesNode = rootNode.path("data");
				String otpString = "";
				for (JsonNode hobbyNode : hobbiesNode) {
					jsonString = hobbyNode.toString();
					rootNode = mapper.readTree(jsonString);
					jsonString = rootNode.path("mail_source").toString();
					rootNode = mapper.readTree(jsonString);
					otpString = rootNode.path("text").toString();
				}
				
				System.out.println(otpString);
				
				String[] otpSpiltString = otpString.split("The OTP is ");
				System.out.println();
				otpString = otpSpiltString[1];
				
				String oTP = otpString.substring(0,6);
				System.out.println(oTP);
			return oTP;

		}
		public String getTextOnJoinTimesTitleLabel() {
			return driver.findElement(joinTimesTitleLabel).getText(); 
		}
		
		public String getTextOnErrorMessageBelowpassword() {
			return driver.findElement(errorMessageBelowpassword).getText(); 
		}
	    
		public String getSecondaryUserInAvtarIcon() {
	        return driver.findElement(seconadaryUserInAvtarIcon).getText();
	    }
}

