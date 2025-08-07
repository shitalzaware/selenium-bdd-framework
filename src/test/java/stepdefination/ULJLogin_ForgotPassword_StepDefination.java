package stepdefination;

import static org.junit.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import PageObjects.ApplyNowECCourseTilePage;
import PageObjects.ApplyNowEECourseTilePage;
import PageObjects.ChangePasswordPage;
import PageObjects.CountryCodePage;
import PageObjects.DashboardPage;
import PageObjects.EnterOTPPage;
import PageObjects.ForgotPasswordPage;
import PageObjects.InternationalUserViaULJPage;
import PageObjects.LandingPage;
import PageObjects.MyApplicationPage;
import PageObjects.OnBoardingPage;
import PageObjects.PaymentPortalPage;
import PageObjects.ProfileWidgetPage;
import PageObjects.StartYourApplicationFormPage;
import PageObjects.ViewProfilePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import util.GenericUtils;
import util.TestBase;
import util.TestContextSetup;

public class ULJLogin_ForgotPassword_StepDefination {
	public TestContextSetup testContextSetup;
	public LandingPage landing;
	public ViewProfilePage viewProfile;
	public DashboardPage dashboard;
	public ProfileWidgetPage profileWidget; 
	public MyApplicationPage myApplication;
	public OnBoardingPage onBoarding;
	public ApplyNowEECourseTilePage applyNowEECourseTile;
	public ApplyNowECCourseTilePage applyNowECCourseTile;
	public PaymentPortalPage paymentPortal;
	public StartYourApplicationFormPage startYourApplicationForm;
	public InternationalUserViaULJPage internationalUserViaULJ;
	public EnterOTPPage enterOTP;
	public CountryCodePage countryCode;
	public ChangePasswordPage changePassWord;
	public ForgotPasswordPage forgotPasswordPage;
	public String otp;
	
	public ULJLogin_ForgotPassword_StepDefination(TestContextSetup testContextSetup) throws IOException {
		this.testContextSetup = testContextSetup;
		this.landing =testContextSetup.pageOjectManager.getLandingPageObject();
	    this.viewProfile= testContextSetup.pageOjectManager.getViewProfilePage();
	    this.dashboard = testContextSetup.pageOjectManager.getdashboardPage();
	    this.profileWidget = testContextSetup.pageOjectManager.getprofileWidgetPage();
	    this.myApplication = testContextSetup.pageOjectManager.getMyApplicationPage();
	    this.onBoarding = testContextSetup.pageOjectManager.getOnBoardingPage();
	    this.applyNowEECourseTile = testContextSetup.pageOjectManager.getApplyNowEECourseTilePage();
	    this.applyNowECCourseTile = testContextSetup.pageOjectManager.getApplyNowECCourseTilePage();
	    this.paymentPortal = testContextSetup.pageOjectManager.getPaymentPortalPage();
	    this.startYourApplicationForm = testContextSetup.pageOjectManager.getStartYourApplicationFormPage();
	    this.internationalUserViaULJ = testContextSetup.pageOjectManager.getInternationalUserViaULJPage();
	    this.enterOTP = testContextSetup.pageOjectManager.getEnterOTPPage();
	    this.countryCode = testContextSetup.pageOjectManager.getCountryCodePage();
	    this.changePassWord = testContextSetup.pageOjectManager.getChangePassword();
	    this.forgotPasswordPage = testContextSetup.pageOjectManager.getForgotPasswordPage();
	}

    @And("^Learner close otp screeen$")
    public void learner_close_otp_screeen() throws Throwable {
        enterOTP.clickOnCloseIcon();
        Thread.sleep(3000);
    }
    
    @And("^learner again enter (.+) in username$")
    public void learner_again_enter_in_username(String user) throws Throwable {
//        landing.sendValidDataInUserTextBox(user);
    	landing.clickOnContinueButton();
        Thread.sleep(2000);
    }
    
    @Then("^Learner validate error message below password field$")
    public void learner_validate_error_message_below_password_field() throws Throwable {
       Assert.assertTrue(landing.validateErrorMessageBelowpassword());
    }

    @And("^Learner enter second new password$")
    public void learner_enter_second_new_password() throws Throwable {
        landing.sendValidDataInPassTextBox("Pass@Invalid");
        landing.clickOnContinueButton();
    }

    @And("^Learner switch to mail box and enter (.+) and get otp$")
    public void learner_switch_to_mail_box_and_enter_and_get_otp(String user) throws Throwable {
        testContextSetup.genericUtils.openNewTabWithUrl(TestBase.getPropertyFromfiles("YopmailURL"));
        
        enterOTP.fillDataInEnterEmailTextFieldYopmail(user);
        enterOTP.clickOnEnterArrowButtonYopmail();
        Thread.sleep(2000);
        try {
        enterOTP.clickOnRefreshButtonYopmail();
        }catch(Exception e) {
        	enterOTP.clickOnCheckboxCaptcha();
        }
        enterOTP.clickOnotpMails_01_Yopmail();
       
        Thread.sleep(2000);
//        testContextSetup.testBase.driver.switchTo().frame(3);
        otp = enterOTP.getotpDigitMessageYopmail();       
    }

    @And("^Learner enter valid otp number$")
    public void learner_enter_valid_otp_number() throws Throwable {
        testContextSetup.genericUtils.switchWindowToParent();
        enterOTP.fillDataInOTPTextbox(otp);
        enterOTP.clickOnContinueButton();        
    }

    @And("^Learner enter valid first password (.+) and validate on boarding pages$")
    public void learner_enter_valid_first_password_and_validate_on_boarding_pages(String pass) throws Throwable {
        landing.sendValidDataInPassTextBox(pass);
        landing.clickOnContinueButton();
        Assert.assertTrue(onBoarding.validateIAmInterestedLabel());
    }
    
    @And("^Learner enter to forgot password and enter otp to reset password$")
    public void learner_enter_to_forgot_password_and_enter_otp_to_reset_password() throws Throwable {
        forgotPasswordPage.clickOnForgotPasswordLink();
        forgotPasswordPage.clickOnSendOTPButton();
        
    }

    @And("^Learner navigated to Reset password screen and enter New password$")
    public void learner_navigated_to_reset_password_screen_and_enter_new_password() throws Throwable {
        forgotPasswordPage.fillDataInResetNewPassField("Valid_New_Pass");
        forgotPasswordPage.fillDataInResetConfirmField("Valid_New_Pass");
        forgotPasswordPage.clickOnUpdateNowButton();
    }

    @And("^Laearner validate the success message of changed password$")
    public void laearner_validate_the_success_message_of_changed_password() throws Throwable {
        Assert.assertTrue(forgotPasswordPage.validateSuccessMessageOnChangePassword());
    }
    
    @And("^Learner switch again to mail box and again enter (.+) and get otp$")
    public void learner_switch_again_to_mail_box_and_again_enter_and_get_otp(String user) throws Throwable {
        testContextSetup.genericUtils.switchWindowToChild();
        Thread.sleep(6000);
        try {
        	enterOTP.clickOnRefreshButtonYopmail();
            enterOTP.clickOnRefreshButtonYopmail();
            Thread.sleep(2000);
            }catch(Exception e) {
            	enterOTP.clickOnCheckboxCaptcha();
            }
            enterOTP.clickOnotpMails_01_Yopmail();
            otp = enterOTP.getotpDigitMessageYopmail();  

    }
    
    @And("^Learner enter valid otp number to reset password$")
    public void learner_enter_valid_otp_number_to_reset_password() throws Throwable {
    	testContextSetup.genericUtils.switchWindowToParent();
        enterOTP.fillDataInOTPTextbox(otp);
        forgotPasswordPage.clickOnChangePassButton();  
    }
}
