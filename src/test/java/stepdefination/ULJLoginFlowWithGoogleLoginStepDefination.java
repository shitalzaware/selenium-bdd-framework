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

public class ULJLoginFlowWithGoogleLoginStepDefination {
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
	
	public ULJLoginFlowWithGoogleLoginStepDefination(TestContextSetup testContextSetup) throws IOException {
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
	
	@When("^Learner click on google login$")
    public void user_click_on_google_login() throws Throwable {
    	landing.clickOnGoogleLogIn();
    	Thread.sleep(2000);
    }
	
	@And("^Learner enter username (.+) and password (.+)$")
    public void user_enter_username_and_password(String gmail, String pass) throws Throwable {
       landing.enterUsernameOnGoogleLogIn(gmail);
       Thread.sleep(4000);
       landing.clickOnNextEmailButtonOnGoogleLogIn();
       Thread.sleep(3000);
       landing.enterPasswordOnGoogleLogIn(pass);
       Thread.sleep(3000);
       landing.clickOnNextPassButtonOnGoogleLogIn();
       Thread.sleep(8000);
    }
	
	@And("^Learner validates Primary contact as Gmail, secondary contact as phonenumber ,and Full name$")
    public void learner_validates_primary_contact_as_gmail_secondary_contact_as_phonenumber_and_full_name() throws Throwable {
		Assert.assertTrue(profileWidget.getTextOnNickNameOnProfileWidget().equalsIgnoreCase(GenericUtils.readexcelData(2, 16))); 
    	Assert.assertTrue(profileWidget.validatePrimaryContactDetails()); 
    	Assert.assertTrue(profileWidget.getTextOnSecondaryContactDetails().contains(GenericUtils.readexcelData(3, 16))); 
    }
	
	@And("^Learner validate data fetched on fields like Gmail_account ,phone number, first and last name$")
    public void learner_validate_data_fetched_on_fields_like_gmailaccount_phone_number_first_and_last_name() throws Throwable {
		Assert.assertTrue(viewProfile.validateEmailTextField());
		Assert.assertTrue(viewProfile.getDataFromPhoneNumbertextField().contains(GenericUtils.readexcelData(3, 16)));
//    	String phoneNumber = viewProfile.getPhoneNumberTextField().split(" ")[1];
//    	Assert.assertTrue(phoneNumber.contains(GenericUtils.readexcelData(3, 2).substring(1, 5)));
//    	Assert.assertTrue(phoneNumber.contains(GenericUtils.readexcelData(3, 2).substring(6, 10)));
    	String firstName = GenericUtils.readexcelData(2, 16).split(" ")[0];
    	Assert.assertTrue(viewProfile.getDataFromFirstNameTextField().equalsIgnoreCase(firstName));
    	String secondName = GenericUtils.readexcelData(2, 16).split(" ")[1];
    	Assert.assertTrue(viewProfile.getDataFromLastNameTextField().equalsIgnoreCase(secondName));
   
	}
	
	@And("^Learner enter less than three charater in fullname field and validate error message below fullname field for new google user$")
    public void learner_enter_less_than_three_charater_in_fullname_field_and_validate_error_message_below_fullname_field_for_new_google_user() throws Throwable {
		onBoarding.fillValidDetailsInFullNameTextBox(GenericUtils.readexcelData(10, 16));
        Assert.assertTrue(onBoarding.validateErrorMessageBelowFullnameOnBoardingPage1());
        Thread.sleep(1000);
        onBoarding.fillValidDetailsInFullNameTextBox(GenericUtils.readexcelData(12, 16));
        Assert.assertTrue(onBoarding.validateErrorMessageBelowFullnameOnBoardingPage1());
    }
	
	@And("^Learner fills the users personal details on first onboarding page for new google user$")
    public void learner_fills_the_users_personal_details_on_first_onboarding_page_for_new_google_user() throws Throwable {
		onBoarding.fillValidDetailsInFullNameTextBox(GenericUtils.readexcelData(2, 16));
        Thread.sleep(2000);
        onBoarding.fillValidDetailsInMobileNumberTextBox(GenericUtils.readexcelData(3, 16));
        Thread.sleep(2000);
        onBoarding.fillValidDetailsInQualificationDropdown(GenericUtils.readexcelData(6, 16));
        Thread.sleep(2000);
        onBoarding.fillValidDetailsInWorkExperienceDropdown(GenericUtils.readexcelData(7, 16));
        Thread.sleep(2000);
        onBoarding.fillValidDetailsInCityDropdown(GenericUtils.readexcelData(8, 16));
        Thread.sleep(2000);
        onBoarding.clickSubmit1ButtonInStage1();
        Thread.sleep(5000);
    }
	
	@And("^Learner validate fullname and courses displayed on popular courses Scroller for new google user$")
    public void learner_validate_fullname_and_courses_displayed_on_popular_courses_scroller_for_new_google_user() throws Throwable {
		Assert.assertTrue(dashboard.getTextOnFullNameOnDashboard().equalsIgnoreCase(GenericUtils.readexcelData(2, 16)));
    	
    }
	
	@And("^Learner validate \"([^\"]*)\" icon shows for indian phone number and international phone number not shows that icon for new google use$")
    public void learner_validate_something_icon_shows_for_indian_phone_number_and_international_phone_number_not_shows_that_icon_for_new_google_use(String strArg1) throws Throwable {
		countryCode.clickOnCountryFlagIcon();
        internationalUserViaULJ.sendDataInSearchFieldInDropdown(GenericUtils.readexcelData(19, 16));
        internationalUserViaULJ.selectCountryFromDropdown(GenericUtils.readexcelData(19, 16));
        Assert.assertTrue(viewProfile.validateErrorMessageOnPhoneNumber());
        countryCode.clickOnCountryFlagIcon();
        internationalUserViaULJ.sendDataInSearchFieldInDropdown(GenericUtils.readexcelData(16, 16));
        internationalUserViaULJ.selectCountryFromDropdown(GenericUtils.readexcelData(16, 16));
        Assert.assertTrue(viewProfile.validateVerifyNowButtonOnPhoneNumber());
    }
	
	@And("^Learener enter invalid firstname and last name and validate error message for new google user$")
    public void learener_enter_invalid_firstname_and_last_name_and_validate_error_message_for_new_google_user() throws Throwable {
		viewProfile.fillDataInFirstnameField(GenericUtils.readexcelData(23, 16));
        viewProfile.fillDataInLastnameField(GenericUtils.readexcelData(24, 16));
        viewProfile.fillDataInCalenderField(GenericUtils.readexcelData(25, 16));
        viewProfile.clickSaveChangesButton();
        Assert.assertTrue(viewProfile.validateErrorMessageBelowFirstName());
        Assert.assertTrue(viewProfile.validateErrorMessageBelowLastName());
        Assert.assertTrue(viewProfile.validateErrorMessageBelowDOBField());
    }
	
	@And("^Learner validates fields like First name, Last name,Phone number, dob and About me should be editable and clicks gender radio button for new google user$")
    public void learner_validates_fields_like_first_name_last_namephone_number_dob_and_about_me_should_be_editable_and_clicks_gender_radio_button_for_new_google_user() throws Throwable {
		viewProfile.fillDataInFirstnameField(GenericUtils.readexcelData(14, 16));
    	viewProfile.fillDataInLastnameField(GenericUtils.readexcelData(15, 16));
    	viewProfile.fillDataInCalenderField(GenericUtils.readexcelData(20, 16));
        viewProfile.fillDataInAboutMeField(GenericUtils.readexcelData(18, 16));
        viewProfile.clickOnRadioButton(GenericUtils.readexcelData(21, 16));
    }
	
	@And("^Learner validates Primary contact as Gmail, secondary contact as phonenumber ,and Full name for existing google user$")
    public void learner_validates_primary_contact_as_gmail_secondary_contact_as_phonenumber_and_full_name_for_existing_google_user() throws Throwable {
		try{
		onBoarding.clickOnSkipButton();
		Thread.sleep(6000);
		landing.clickOnAvtar();	
		}catch(Exception e) {
			e.printStackTrace();
		}
		Thread.sleep(6000);
		Assert.assertTrue(profileWidget.getTextOnNickNameOnProfileWidget().equalsIgnoreCase(GenericUtils.readexcelData(2, 22))); 
    	Assert.assertTrue(profileWidget.validatePrimaryContactDetails()); 
    	Assert.assertTrue(profileWidget.getTextOnSecondaryContactDetails().contains(GenericUtils.readexcelData(3, 22))); 
    }
	
	@And("^Learner validate fullname and courses displayed on popular courses Scroller for existing google user$")
    public void learner_validate_fullname_and_courses_displayed_on_popular_courses_scroller_for_existing_google_user() throws Throwable {
		Assert.assertTrue(dashboard.getTextOnFullNameOnDashboard().equalsIgnoreCase(GenericUtils.readexcelData(2, 22)));
    }
	
	@And("^Learner validate data fetched on fields like Gmail_account ,phone number, first and last name for existing google user$")
    public void learner_validate_data_fetched_on_fields_like_gmailaccount_phone_number_first_and_last_name_for_existing_google_user() throws Throwable {
		Assert.assertTrue(viewProfile.validateEmailTextField());
		Assert.assertTrue(viewProfile.getDataFromPhoneNumbertextField().contains(GenericUtils.readexcelData(3, 22)));
    	String firstName = GenericUtils.readexcelData(2, 22).split(" ")[0];
    	Assert.assertTrue(viewProfile.getDataFromFirstNameTextField().equalsIgnoreCase(firstName));
    	String secondName = GenericUtils.readexcelData(2, 22).split(" ")[1];
    	Assert.assertTrue(viewProfile.getDataFromLastNameTextField().equalsIgnoreCase(secondName));
   
    }
	
	@And("^Learner validate \"([^\"]*)\" icon shows for indian phone number and international phone number not shows that icon for existing google user$")
    public void learner_validate_something_icon_shows_for_indian_phone_number_and_international_phone_number_not_shows_that_icon_for_existing_google_user(String strArg1) throws Throwable {
		countryCode.clickOnCountryFlagIcon();
        internationalUserViaULJ.sendDataInSearchFieldInDropdown(GenericUtils.readexcelData(19, 22));
        internationalUserViaULJ.selectCountryFromDropdown(GenericUtils.readexcelData(19, 22));
        Assert.assertTrue(viewProfile.validateErrorMessageOnPhoneNumber());
        countryCode.clickOnCountryFlagIcon();
        internationalUserViaULJ.sendDataInSearchFieldInDropdown(GenericUtils.readexcelData(16, 22));
        internationalUserViaULJ.selectCountryFromDropdown(GenericUtils.readexcelData(16, 22));
        Assert.assertTrue(viewProfile.validateVerifyNowButtonOnPhoneNumber());
    }
	
	@And("^Learner validates fields like First name, Last name,Phone number, dob and About me should be editable and clicks gender radio button for existing google user$")
    public void learner_validates_fields_like_first_name_last_namephone_number_dob_and_about_me_should_be_editable_and_clicks_gender_radio_button_for_existing_google_user() throws Throwable {
		viewProfile.fillDataInFirstnameField(GenericUtils.readexcelData(14, 22));
    	viewProfile.fillDataInLastnameField(GenericUtils.readexcelData(15, 22));
    	viewProfile.fillDataInCalenderField(GenericUtils.readexcelData(20, 22));
        viewProfile.fillDataInAboutMeField(GenericUtils.readexcelData(18, 22));
        viewProfile.clickOnRadioButton(GenericUtils.readexcelData(21, 22));
    }
	
	
	
}	
	