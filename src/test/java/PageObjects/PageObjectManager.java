package PageObjects;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {

	public WebDriver driver;
	public LandingPage landing;
	public ChangePasswordPage changePassword;
	public ViewProfilePage viewProfile;
	public CountryCodePage countryCode;
	public InternationalUserViaULJPage internationalUserViaULJ;
	public DashboardPage dashboard;
	public ProfileWidgetPage profileWidget;
	public MyApplicationPage myApplication;
	public OnBoardingPage onBoarding;
	public ApplyNowECCourseTilePage applyNowECCourseTile;
	public ApplyNowEECourseTilePage ApplyNowEECourseTile;
	public PaymentPortalPage paymentPortal;
	public StartYourApplicationFormPage startYourApplicationForm;
	public EnterOTPPage enterOTP;
	public ForgotPasswordPage forgotPasswordPage;
		
	public PageObjectManager(WebDriver driver) {
		this.driver=driver;
	}
	
	public LandingPage getLandingPageObject() throws IOException {
		landing = new LandingPage(driver);
		return landing;
	}
	
	public ChangePasswordPage getChangePassword() throws IOException {
		changePassword = new ChangePasswordPage(driver);
		return changePassword;
	}

	public ViewProfilePage getViewProfilePage() throws IOException {
		return viewProfile = new ViewProfilePage(driver);
	}
	
	public CountryCodePage getCountryCodePage() throws IOException {
	return countryCode = new CountryCodePage(driver);
	}
	
	public InternationalUserViaULJPage getInternationalUserViaULJPage() throws IOException {
		return internationalUserViaULJ = new InternationalUserViaULJPage(driver);
	}
	
	public DashboardPage getdashboardPage() throws IOException {
		return dashboard = new DashboardPage(driver);
	}
	
	public ProfileWidgetPage getprofileWidgetPage() throws IOException {
		return profileWidget = new ProfileWidgetPage(driver);
	}
	
	public MyApplicationPage getMyApplicationPage() throws IOException {
		return myApplication = new MyApplicationPage(driver);
	}
	
	public OnBoardingPage getOnBoardingPage() throws IOException {
		return onBoarding = new OnBoardingPage(driver);
	}
	
	public ApplyNowECCourseTilePage getApplyNowECCourseTilePage() throws IOException {
		return applyNowECCourseTile = new ApplyNowECCourseTilePage(driver);
	}
	public ApplyNowEECourseTilePage getApplyNowEECourseTilePage() throws IOException {
		return ApplyNowEECourseTile = new ApplyNowEECourseTilePage(driver);
	}
	public PaymentPortalPage getPaymentPortalPage() throws IOException {
		return paymentPortal = new PaymentPortalPage(driver);
	}
	
	public StartYourApplicationFormPage getStartYourApplicationFormPage() throws IOException {
		return startYourApplicationForm = new StartYourApplicationFormPage(driver);
	}
	
	public EnterOTPPage getEnterOTPPage() throws IOException {
		return enterOTP = new EnterOTPPage(driver);
	}
	
	public ForgotPasswordPage getForgotPasswordPage() throws IOException {
		return forgotPasswordPage = new ForgotPasswordPage(driver);
	}
	
}
