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

public class ULJ_LogInFlow_With_Email_and_Enrol_now {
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
	
	public ULJ_LogInFlow_With_Email_and_Enrol_now(TestContextSetup testContextSetup) throws IOException {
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
	    
	}

    @And("^Learner click on enrol now button$")
    public void learner_click_on_enrol_now_button() throws Throwable {
        applyNowEECourseTile.clickOnEnrolNowButton();
    }
    
    @And("^Learner validates elements dispayed on start your application widget$")
    public void learner_validates_elements_dispayed_on_start_your_application_widget() throws Throwable {
    	Assert.assertTrue(startYourApplicationForm.validateCityField());
    	Assert.assertTrue(startYourApplicationForm.validateCloseIcon());
    	Assert.assertTrue(startYourApplicationForm.validateCourseName());
    	Assert.assertTrue(startYourApplicationForm.validateEmailField());
    	Assert.assertTrue(startYourApplicationForm.validateFullNameField());
    	Assert.assertTrue(startYourApplicationForm.validateImageOnForm());
    	Assert.assertTrue(startYourApplicationForm.validatePhoneNumberFieldn());
    	Assert.assertTrue(startYourApplicationForm.validateStartYourApplicationLabel());
    	Assert.assertTrue(startYourApplicationForm.validateImageOfLogo());
    	Assert.assertTrue(startYourApplicationForm.validateCountryFlagIcon());
    	startYourApplicationForm.clickOnCountryFlagIcon();
    	Assert.assertTrue(startYourApplicationForm.validateCountryFlagDropD());
    	Thread.sleep(2000);
    }
    
    @And("^Learner validates Fullname, Mobile number, City, DOB , (.+)fetched automatically and submit application$")
    public void learner_validates_fullname_mobile_number_city_dob_fetched_automatically_and_submit_application(String user) throws Throwable {
    	Assert.assertEquals(GenericUtils.readexcelData(2, 4), startYourApplicationForm.getDataWithFullNameField());
        Assert.assertEquals(user, startYourApplicationForm.getDataWithEmailField());
        Assert.assertEquals(GenericUtils.readexcelData(4, 4), startYourApplicationForm.getDataWithCountryFlagIcon());
        Assert.assertEquals(GenericUtils.readexcelData(8, 4), startYourApplicationForm.getDataWithCityField());
        Assert.assertEquals(GenericUtils.readexcelData(33, 4), startYourApplicationForm.getDataWithStartYourApplicationLabel());
    }
}
