package stepdefination;

import static org.junit.Assert.assertTrue;

import java.io.IOException;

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

public class ULJLoginFlowWithPhoneNumber_StepDefination {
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
	
	public ULJLoginFlowWithPhoneNumber_StepDefination(TestContextSetup testContextSetup) throws IOException {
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

	@And("^Learner validates Primary contact (.+), secondary contact,and Full name for existing phone number$")
    public void learner_validates_primary_contact_secondary_contactand_full_name_for_existing_phone_number(String user) throws Throwable {
		Assert.assertTrue(profileWidget.validateNickNameOnProfileWidget()); 
    	Assert.assertTrue(profileWidget.validatePrimaryContactDetails()); 
//    	Assert.assertTrue(profileWidget.validateSecondaryContactDetails()); 
//    
    }
	
	@And("^Learner validate the elements visible on view profile screen for existing phone number$")
    public void learner_validate_the_elements_visible_on_view_profile_screen_for_existing_phone_number() throws Throwable {
		Assert.assertTrue(viewProfile.validateAboutMeTextField());
    	Assert.assertTrue(viewProfile.validateBackButton());
    	Assert.assertTrue(viewProfile.validateCalenderIcon());
    	Assert.assertTrue(viewProfile.validateDateOfBirthTextField());
    	Assert.assertTrue(viewProfile.validateDiscardButton());
    	Assert.assertTrue(viewProfile.validateEmailIcon());
    	Assert.assertTrue(viewProfile.validateEmailTextField());
    	Assert.assertTrue(viewProfile.validateFirstNameTextField());
    	Assert.assertTrue(viewProfile.validateFlagIcon());
    	Assert.assertTrue(viewProfile.validateLastNameTextField());
    	Assert.assertTrue(viewProfile.validatePhoneNumberTextField());
    	Assert.assertTrue(viewProfile.validateProfileSticker());
    	Assert.assertTrue(viewProfile.validateRadioButtons());
    	Assert.assertTrue(viewProfile.validateSaveChangesButton());
    	Assert.assertTrue(viewProfile.validateUsernameLabel());
    	Assert.assertTrue(viewProfile.validateVerifiedFieldOnPhonenumber());
    	Assert.assertTrue(viewProfile.validateVerifyNowButtonOnEmailId());
    }
	
	@And("^Learner validate data fetched on fields like (.+),phone number, first name and last name for existing phone number$")
    public void learner_validate_data_fetched_on_fields_like_phone_number_first_name_and_last_name_for_existing_phone_number(String user) throws Throwable {
		Assert.assertTrue(viewProfile.getEmailTextField().equalsIgnoreCase(GenericUtils.readexcelData(3, 28)));
		Assert.assertTrue(viewProfile.getDataFromPhoneNumbertextField().contains(user));
		Assert.assertTrue(viewProfile.getDataFromFirstNameTextField().equalsIgnoreCase(GenericUtils.readexcelData(14, 28)));
    	Assert.assertTrue(viewProfile.getDataFromLastNameTextField().equalsIgnoreCase(GenericUtils.readexcelData(15, 28)));
    
	}
	
	@And("^Learener enter invalid firstname and last name and validate error message for existing phone number$")
    public void learener_enter_invalid_firstname_and_last_name_and_validate_error_message_for_existing_phone_number() throws Throwable {
		viewProfile.fillDataInFirstnameField(GenericUtils.readexcelData(23, 28));
        viewProfile.fillDataInLastnameField(GenericUtils.readexcelData(24, 28));
        viewProfile.fillDataInCalenderField(GenericUtils.readexcelData(25, 28));
        viewProfile.clickSaveChangesButton();
        Assert.assertTrue(viewProfile.validateErrorMessageBelowFirstName());
        Assert.assertTrue(viewProfile.validateErrorMessageBelowLastName());
        Assert.assertTrue(viewProfile.validateErrorMessageBelowDOBField());
    }
	
	@And("^Learner validates fields like First name, Last name,Phone number, dob and About me should be editable and clicks gender radio button for existing phone number$")
    public void learner_validates_fields_like_first_name_last_namephone_number_dob_and_about_me_should_be_editable_and_clicks_gender_radio_button_for_existing_phone_number() throws Throwable {
		viewProfile.fillDataInFirstnameField(GenericUtils.readexcelData(14, 28));
    	viewProfile.fillDataInLastnameField(GenericUtils.readexcelData(15, 28));
    	viewProfile.fillDataInCalenderField(GenericUtils.readexcelData(20, 28));
        viewProfile.fillDataInAboutMeField(GenericUtils.readexcelData(18, 28));
        viewProfile.clickOnRadioButton(GenericUtils.readexcelData(21, 28));
    }
	
	@And("^Learner clicks on Profile Avtar$")
    public void learner_clicks_on_profile_avtar() throws Throwable {
        landing.clickOnAvtar();
        Thread.sleep(3000);
    }
}
