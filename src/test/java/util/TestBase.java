package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.github.bonigarcia.wdm.WebDriverManager;


public class TestBase {
 
	public WebDriver driver;
	public ChromeOptions options;
	
	
	public static String getPropertyFromfiles(String name) throws IOException {
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/global.properties");
		Properties prop = new Properties();
		prop.load(file);
		return prop.getProperty(name);
	}
	
		
	public WebDriver WebdriverManaGer() throws IOException {
				
		String url = getPropertyFromfiles("SITUrl");
		String browser_properties = getPropertyFromfiles("browser");
		String browser_maven = System.getProperty("browser");
		//result = condition ? value1 : value2;
		String browser = browser_maven!=null ? browser_maven : browser_properties;
		
		if (driver== null) {
		
			if (browser.equalsIgnoreCase("chromedriver")) {		
			
		//System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"\\src\\test\\Resources\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--no-sandbox");
		options.addArguments("--remote-allow-origins=*");
		options.addArguments("--headless");
		options.addArguments("window-size=1400,2100");
		options.addArguments("user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_6) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/85.0.4183.102 Safari/537.36");
		HashMap<String, Integer> contentSettings = new HashMap<String, Integer>();
	    HashMap<String, Object> profile = new HashMap<String, Object>();
	    HashMap<String, Object> prefs = new HashMap<String, Object>();

	    // 0 - Default, 1 - Allow, 2 - Block
	    contentSettings.put("geolocation", 2);
	    profile.put("managed_default_content_settings", contentSettings);
	    prefs.put("profile", profile);
	    options.setExperimentalOption("prefs", prefs);
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver(options);
		}
		else if (browser.equalsIgnoreCase("firefox")){
//				 System.setProperty("webdriver.gecko.driver",System.getProperty("/usr/local/bin/geckodriver"));
//				 FirefoxOptions geoDisabled = new FirefoxOptions();
//				 geoDisabled.addPreference("geo.enabled", false);
//				 geoDisabled.addPreference("geo.provider.use_corelocation", false);
//				 geoDisabled.addPreference("geo.prompt.testing", false);
//				 geoDisabled.addPreference("geo.prompt.testing.allow", false);
//				 driver = new FirefoxDriver(geoDisabled);
           
			FirefoxOptions options = new FirefoxOptions();  
		    options.setHeadless(true);
			WebDriverManager.firefoxdriver().setup(); 
			driver = new FirefoxDriver(options);
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	    driver.get(url);
		}
				
		
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	    return driver;
	}
}
