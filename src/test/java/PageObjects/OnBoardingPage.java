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

import util.GenericUtils;
import util.TestContextSetup;

public class OnBoardingPage {
     public WebDriver driver;
     public Actions act;
     public WebDriverWait wait;
           
  
		public OnBoardingPage(WebDriver driver) throws IOException {
			this.driver = driver;
			 act = new Actions(driver);
			  wait = new WebDriverWait(driver, Duration.ofSeconds(12));
		}
		
        //xpaths 
        //Onboarding page1
		By fullNameTextBoxOnBoarding = By.xpath("//input[@name='full_name']");
		By mobileNumberTextBoxOnBoarding = By.xpath("//input[@name='phone_number']");
		By qualificationDropD_Onbording = By.xpath("(//div[@class='select--placeholder'])[1]");
		//By qualification_Exp_DropD_Onboarding = By.xpath("//li[@role='option']")		
		By qualification_10th_OnBoarding = By.xpath("//li[text()='10th']");
		By qualification_12th_OnBoarding = By.xpath("//li[text()='12th']");
		By qualification_Diploma_OnBoarding = By.xpath("//li[text()='Diploma']");
		By qualification_Graduation_OnBoarding = By.xpath("//li[text()='Graduation']");
		By workExperienceDropD_OnBoarding = By.xpath("(//div[@class='select--label-value'])[3]");
		By workExperience_0to2_years_OnBoarding = By.xpath("//li[text()='0-2 years']");
		By workExperience_2to5_years_years_OnBoarding = By.xpath("//li[text()='2-5 years']");
		By workExperience_5to10_years_years_OnBoarding = By.xpath("//li[text()='5-10 years']");
		By workExperience_10plus_years_years_OnBoarding = By.xpath("//li[text()='10+ years']");
		By cityTextBox = By.xpath("//input[@aria-autocomplete='list']");
		By cityDropdown1 = By.xpath("//li[@role='option']");
	    By submit1Button = By.xpath("//span[text()='Submit']");    
	    By imageInOnboardingPage1 = By.xpath("//img[@class='onboarding-image']");
	    By tellUsMorelabel = By.xpath("//h5[@class='MuiTypography-root MuiTypography-h5 css-ms9b8r']");
	    By skipButtonOnboardingPage1 = By.xpath("//span[@class='MuiTouchRipple-root css-w0pj6f']");
	    By countryFlagIcon = By.xpath("//div[@class='select--label-value']");
	    By countryFlagDropD = By.xpath("//span[@class='phone-dropdown-name']");
	    By timesLogoOnboardingPage1 = By.xpath("//img[@class='logo-image']");
	    By profileIconOnboardingPage1 = By.xpath("//div[@class='profilemenu']");
	    By instructionLabelOnboardingPage1 = By.xpath("//p[@class='MuiTypography-root MuiTypography-body1 css-11vcpri']");
	   // By workExperienceDropDOnBoardingPage1 = By.xpath("//ul[@role='listbox']");
	    By errorMessageBelowFullnameOnBoardingPage1 = By.xpath("//p[@class='MuiFormHelperText-root Mui-error css-ku1eeq']");
	    By errorMessageBelowPhoneNumberOnBoardingPage1 = By.xpath("(//p[@class='MuiFormHelperText-root Mui-error css-1gbo3vj'])[1]");
	    
	    
	  //Onboarding page2
	    By categoryTabs = By.xpath("//div[@class='MuiGrid-root MuiGrid-item MuiGrid-grid-xs-12 MuiGrid-grid-md-6 css-iol86l']");
	    By nextbutton1 = By.xpath("//button[text()='Next']");
	    By imageInOnboardingPage2 = By.xpath("//img[@class='onboarding-image']");
	    By letUsCostmizeLabel = By.xpath("//h5[@class='MuiTypography-root MuiTypography-h5 MuiTypography-gutterBottom css-197r525']");
	    By skipButtonOnboardingPage2 = By.xpath("//button[text()='Skip Now']");
	    By instructionLabelOnboardingPage2 = By.xpath("//p[@class='MuiTypography-root MuiTypography-body1 css-1bcumm1']");
	    By backButtonOnboarding = By.xpath("//button[text()='Back']");
	    By timesLogoOnboardingPage2 = By.xpath("//img[@class='logo-image']");
	    By profileIconOnboardingPage2 = By.xpath("//div[@class='profilemenu']");	    
	    
	    //Onboarding page3
	    By coursesTabs = By.xpath("//div[@class='MuiGrid-root MuiGrid-item MuiGrid-grid-xs-12 MuiGrid-grid-md-6 css-iol86l']");
		By submitButton = By.xpath("//button[text()='Submit']");
	    By imageInOnboardingPage3 = By.xpath("//img[@class='onboarding-image']");
	    By iAmInterestedLabel = By.xpath("//h5[@class='MuiTypography-root MuiTypography-h5 css-ms9b8r']");
	    By skipButtonOnboardingPage3 = By.xpath("//button[text()='Skip Now']");
	    By instructionLabelOnboardingPage3 = By.xpath("//p[@class='MuiTypography-root MuiTypography-body1 css-1bcumm1']");
	    By backButtonOnboarding3 = By.xpath("//button[text()='Back']");
	    By timesLogoOnboardingPage3 = By.xpath("//img[@class='logo-image']");
	    By profileIconOnboardingPage3 = By.xpath("//div[@class='profilemenu']");
		By skipButtonOnboardingPage = By.xpath("//button[@data-testid='skips']");
		
		
	//New user
			
		public void fillValidDetailsInFullNameTextBox(String fullname) throws InterruptedException {
			wait.until(ExpectedConditions.visibilityOfElementLocated(fullNameTextBoxOnBoarding));
			GenericUtils.clearWebField(driver.findElement(fullNameTextBoxOnBoarding));
			act.moveToElement(driver.findElement(fullNameTextBoxOnBoarding)).click().build().perform();
			act.moveToElement(driver.findElement(fullNameTextBoxOnBoarding)).sendKeys(fullname).build().perform();
			
		}
		
		public void fillValidDetailsInMobileNumberTextBox(String Mobile) throws InterruptedException {
			wait.until(ExpectedConditions.elementToBeClickable(mobileNumberTextBoxOnBoarding));
			act.moveToElement(driver.findElement(mobileNumberTextBoxOnBoarding)).click().build().perform();
			act.moveToElement(driver.findElement(mobileNumberTextBoxOnBoarding)).sendKeys(Mobile).build().perform();
		}
		
		public void clearPhoneNumberField() {
			driver.findElement(mobileNumberTextBoxOnBoarding).clear();
		}
		
		/*
		public void fillValidDetailsInQualificationDropdown(String qualification) throws InterruptedException {
			wait.until(ExpectedConditions.elementToBeClickable(qualificationDropD_Onbording));
			WebElement qualificationDropD = driver.findElement(qualificationDropD_Onbording);
			qualificationDropD.click();
			List<WebElement> dropD = driver.findElements(qualification_Exp_DropD_Onboarding);
			for(int i=0;i<dropD.size();i++)
			{  String exp = qualification;
			   String actual  = dropD.get(i).getText();
			   if(exp.equalsIgnoreCase(actual)) { 
				   dropD.get(i).click();
				   break;
			   }
			}
		}
		*/
		
		public void fillValidDetailsInQualificationDropdown(String qualification) throws InterruptedException {
			wait.until(ExpectedConditions.elementToBeClickable(qualificationDropD_Onbording));
			WebElement qualificationDropD = driver.findElement(qualificationDropD_Onbording);
			qualificationDropD.click();
			
			if(qualification.equalsIgnoreCase(driver.findElement(qualification_10th_OnBoarding).getText())) {
				driver.findElement(qualification_10th_OnBoarding).click();
			}
			else if(qualification.equalsIgnoreCase(driver.findElement(qualification_12th_OnBoarding).getText())) {
				driver.findElement(qualification_12th_OnBoarding).click();
			}
			else if(qualification.equalsIgnoreCase(driver.findElement(qualification_Diploma_OnBoarding).getText())) {
				driver.findElement(qualification_Diploma_OnBoarding).click();
			}
			else if(qualification.equalsIgnoreCase(driver.findElement(qualification_Graduation_OnBoarding).getText())) {
				driver.findElement(qualification_Graduation_OnBoarding).click();
			}	
		}
		
		
		/*public void fillValidDetailsInWorkExperienceDropdown(String workExperience) {
			WebElement workExperienceDropD = driver.findElement(workExperienceDropD_OnBoarding);
			wait.until(ExpectedConditions.elementToBeClickable(workExperienceDropD_OnBoarding)).click();
			if(workExperience.equalsIgnoreCase("0-2")) {
			     for(int i=1;i<2;i++)
			     {
				    act.sendKeys(Keys.UP).build().perform();
				    break;
			     }
			}
			else if(workExperience.equalsIgnoreCase("2-5")) {
				 for(int i=1;i<2;i++)
				 {
					act.sendKeys(Keys.DOWN).build().perform();
					break;
				 }
			}
			else if(workExperience.equalsIgnoreCase("5-10")) {
				 for(int i=1;i<3;i++)
				 {
					act.sendKeys(Keys.DOWN).build().perform();
					break;
				 }
			}
			else if(workExperience.equalsIgnoreCase("10+")) {
				 for(int i=1;i<3;i++)
				 {
					act.sendKeys(Keys.DOWN).build().perform();
				 }
			}
				act.sendKeys(Keys.ENTER).build().perform();	
		}*/
		
		public void fillValidDetailsInWorkExperienceDropdown(String workExperience) {
			wait.until(ExpectedConditions.elementToBeClickable(workExperienceDropD_OnBoarding));
			WebElement workExperienceDropD = driver.findElement(workExperienceDropD_OnBoarding);
			workExperienceDropD.click();

			if(driver.findElement(workExperience_0to2_years_OnBoarding).getText().contains(workExperience)) {
				act.moveToElement(driver.findElement(workExperience_0to2_years_OnBoarding)).click().build().perform();
			}
			else if(driver.findElement(workExperience_2to5_years_years_OnBoarding).getText().contains(workExperience)) {
				act.moveToElement(driver.findElement(workExperience_2to5_years_years_OnBoarding)).click().build().perform();
			}
			else if(driver.findElement(workExperience_5to10_years_years_OnBoarding).getText().contains(workExperience)) {
				act.moveToElement(driver.findElement(workExperience_5to10_years_years_OnBoarding)).click().build().perform();
			}
			else if(driver.findElement(workExperience_10plus_years_years_OnBoarding).getText().contains(workExperience)) {
				act.moveToElement(driver.findElement(workExperience_10plus_years_years_OnBoarding)).click().build().perform();
			}	
			
		}

		public void fillValidDetailsInCityDropdown(String city) {
			WebElement cityText = driver.findElement(cityTextBox);
			 while (!cityText.getAttribute("value").equals("")) {
				 act.moveToElement(cityText).sendKeys(Keys.BACK_SPACE).build().perform();
			       }
			 act.moveToElement(cityText).click().build().perform();
			 act.moveToElement(cityText).sendKeys("Sangli").build().perform();
			
			List<WebElement> cityDropdown = driver.findElements(cityDropdown1);
			for(int i=0;i<cityDropdown.size();i++)
			{
				String exp = city;
				String actual = cityDropdown.get(i).getText();
				if(exp.equalsIgnoreCase(actual))
				{
					cityDropdown.get(i).click();
					break;
				}	
			}
		}
		
		public void clickSubmit1ButtonInStage1() {
			driver.findElement(submit1Button).click();
		}
			
		public void clickCategoryTabinSecondPage(String category) {
			 List<WebElement> categoryTabsAll = driver.findElements(categoryTabs);
			 for (int i=0;i<categoryTabsAll.size();i++) {
				 String exp = category;
				 String actual = categoryTabsAll.get(i).getText();
				 if (exp.equalsIgnoreCase(actual)) {
					 categoryTabsAll.get(i).click();
					 break;
				 } 
			 }
		}
		
		public void clickOnNextButton1() {
			 driver.findElement(nextbutton1).click(); 
		}
		
		public void clickCourseTabsInThirdPage(String course1 ,String course2,String course3) {
			List<WebElement> coursesTabsAll = driver.findElements(categoryTabs);
			for (int i=0;i<coursesTabsAll.size();i++) {
			   String exp1 = course1;
			   String exp2 = course2;
			   String exp3 = course3;
					 
				 String actual = coursesTabsAll.get(i).getText();
				 if (exp1.equalsIgnoreCase(actual) || exp2.equalsIgnoreCase(actual) || exp3.equalsIgnoreCase(actual) ) {
						 coursesTabsAll.get(i).click();
			
				}		 
		    }
		}
		
		
		public void clickOnSubmitButton() throws InterruptedException {
			driver.findElement(submitButton).click();
		}
		
		//page1
		public boolean validateFullNameTextBoxOnBoarding() {			
			return driver.findElement(fullNameTextBoxOnBoarding).isDisplayed();	
		}

		public boolean validateMobileNumberTextBoxOnBoarding() {			
			return driver.findElement(mobileNumberTextBoxOnBoarding).isDisplayed();	
		}
		
		public boolean validateQualificationDropD_Onbording() {			
			return driver.findElement(qualificationDropD_Onbording).isDisplayed();	
		}
		
		public boolean validateWorkExperienceDropD_OnBoarding() {			
			return driver.findElement(workExperienceDropD_OnBoarding).isDisplayed();	
		}
		
		public boolean validateCityTextBox() {		
			wait.until(ExpectedConditions.presenceOfElementLocated(cityTextBox));
			return driver.findElement(cityTextBox).isDisplayed();	
		}
		
		public boolean validateImageInOnboardingPage1() {	
			wait.until(ExpectedConditions.visibilityOfElementLocated(imageInOnboardingPage1));
			return driver.findElement(imageInOnboardingPage1).isDisplayed();	
		}
		
		public boolean validateTellUsMorelabel() {			
			wait.until(ExpectedConditions.visibilityOfElementLocated(tellUsMorelabel));
			return driver.findElement(tellUsMorelabel).isDisplayed();	
		}
		
		public boolean validateSkipButtonOnboardingPage1() {			
			return driver.findElement(skipButtonOnboardingPage1).isDisplayed();	
		}
		public boolean validateCountryFlagIcon() {			
			return driver.findElement(countryFlagIcon).isDisplayed();	
		}
		public boolean validateTimesLogoOnboardingPage1() {			
			return driver.findElement(timesLogoOnboardingPage1).isDisplayed();	
		}
		
		public boolean validateSubmit1Button() {			
			return driver.findElement(submit1Button).isDisplayed();	
		}
		
		public boolean validateProfileIconOnboardingPage1() {			
			return driver.findElement(profileIconOnboardingPage1).isDisplayed();	
		}
		public boolean validateInstructionLabelOnboardingPage1() {			
			return driver.findElement(instructionLabelOnboardingPage1).isDisplayed();	
		}
//		public boolean validateWorkExperienceDropDOnBoardingPage1() {
//			wait.until(ExpectedConditions.visibilityOfElementLocated(workExperienceDropDOnBoardingPage1));
//			return driver.findElement(workExperienceDropDOnBoardingPage1).isDisplayed();	
//		}
		
		public boolean validateCountryFlagDropD() {			
			return driver.findElement(countryFlagDropD).isDisplayed();	
		}
		
		public boolean validateErrorMessageBelowFullnameOnBoardingPage1() {			
			wait.until(ExpectedConditions.presenceOfElementLocated(errorMessageBelowFullnameOnBoardingPage1));
			return driver.findElement(errorMessageBelowFullnameOnBoardingPage1).isDisplayed();	
		}
		
		public boolean validateErrorMessageBelowPhoneNumberOnBoardingPage1() {			
			return driver.findElement(errorMessageBelowPhoneNumberOnBoardingPage1).isDisplayed();	
		}
		
		//page2		
		public boolean validateCategoryTabs() {			
			return driver.findElement(categoryTabs).isDisplayed();	
		}
		
		
		public boolean validateNextbutton1() {			
			return driver.findElement(nextbutton1).isDisplayed();	
		}
		
		public boolean validateImageInOnboardingPage2() {			
			return driver.findElement(imageInOnboardingPage2).isDisplayed();	
		}
		public boolean validateLetUsCostmizeLabel() {			
			return driver.findElement(letUsCostmizeLabel).isDisplayed();	
		}
		public boolean validateSkipButtonOnboardingPage2() {			
			return driver.findElement(skipButtonOnboardingPage2).isDisplayed();	
		}
		public boolean validateInstructionLabelOnboardingPage2() {			
			return driver.findElement(instructionLabelOnboardingPage2).isDisplayed();	
		}
		
		public boolean validateIAmInterestedLabel() {			
			wait.until(ExpectedConditions.presenceOfElementLocated(iAmInterestedLabel));
			return driver.findElement(iAmInterestedLabel).isDisplayed();	
		}
		
		public boolean validatetImesLogoOnboardingPage2() {			
			return driver.findElement(timesLogoOnboardingPage2).isDisplayed();	
		}
		public boolean validateProfileIconOnboardingPage2() {			
			return driver.findElement(profileIconOnboardingPage2).isDisplayed();	
		}
		
		//Page3
		public boolean validateCoursesTabs() {			
			return driver.findElement(coursesTabs).isDisplayed();	
		}
		public boolean validateSubmitButton() {			
			return driver.findElement(submitButton).isDisplayed();	
		}
		public boolean validateImageInOnboardingPage3() {			
			return driver.findElement(imageInOnboardingPage3).isDisplayed();	
		}
		public boolean validateSkipButtonOnboardingPage3() {			
			return driver.findElement(skipButtonOnboardingPage3).isDisplayed();	
		}
		public boolean validateInstructionLabelOnboardingPage3() {			
			return driver.findElement(instructionLabelOnboardingPage3).isDisplayed();	
		}
		public boolean validateBackButtonOnboarding3() {	
			wait.until(ExpectedConditions.visibilityOfElementLocated(backButtonOnboarding));
			return driver.findElement(backButtonOnboarding3).isDisplayed();	
		}
		public boolean validateTimesLogoOnboardingPage3() {			
			return driver.findElement(timesLogoOnboardingPage3).isDisplayed();	
		}
		public boolean validateProfileIconOnboardingPage3() {			
			return driver.findElement(profileIconOnboardingPage3).isDisplayed();	
		}	
		
		//click action page1
		public void clickOnCountryFlagIcon() {
			driver.findElement(countryFlagIcon).click();
		}
		
		public void clickOnQualificationDropD_Onbording() {
			wait.until(ExpectedConditions.elementToBeClickable(qualificationDropD_Onbording));
			act.moveToElement(driver.findElement(qualificationDropD_Onbording)).click().build().perform();
		}
		
//		public void clickOnWorkExperienceDropDOnBoardingPage1() {
//			act.moveToElement(driver.findElement(workExperienceDropDOnBoardingPage1)).click().build().perform();
//		}
		
		public void clickOnImageInOnboardingPage1() {
			driver.findElement(imageInOnboardingPage1).click();
		}
		
		//get textdata in onboarding page1
		
		public String getTextOnTellUsMorelabel() {
			return driver.findElement(tellUsMorelabel).getText();
		}
		
		public String getTextOnInstructionLabelOnboardingPage1() {
			return driver.findElement(instructionLabelOnboardingPage1).getText();
		}
		
		public String getTextOnErrorMessageBelowFullnameOnBoardingPage1() {
			return driver.findElement(errorMessageBelowFullnameOnBoardingPage1).getText();
		}
		
		//get textdata in onboarding page2
		public String getTextOnLetUsCostmizeLabel() {
			return driver.findElement(letUsCostmizeLabel).getText();
		}
		
		public String getTextOnCourses1() {
			return driver.findElements(categoryTabs).get(0).getText();
		}
		
		public String getTextOnCourses2() {
			return driver.findElements(categoryTabs).get(1).getText();
		}
		
		public String getTextOnCourses3() {
			return driver.findElements(categoryTabs).get(2).getText();
		}
		
		public String getTextOnInstructionLabelOnboardingPage2() {
			return driver.findElement(instructionLabelOnboardingPage2).getText();
		}
		
		//get textdata in onboarding page3
		public String getTextOnIAmInterestedLabel() {
			return driver.findElement(iAmInterestedLabel).getText();
		}
		
		public String getTextOnInstructionLabelOnboardingPage3() {
			return driver.findElement(instructionLabelOnboardingPage3).getText();
		}
		
		public String getTextOnErrorMessageBelowPhoneNumberOnBoardingPage1() {
			return driver.findElement(errorMessageBelowPhoneNumberOnBoardingPage1).getText();
		}

		public void clickOnSkipButton() {
			//button[@data-testid='skips']
			driver.findElement(skipButtonOnboardingPage).click();;
		}
}

