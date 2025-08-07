package util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;

public class GenericUtils {
	public WebDriver driver;
	public WebDriverWait wait;
	
	public GenericUtils(WebDriver driver) {
		this.driver=driver;
	}

	
	public void switchWindowToChild() {
		Set<String> win =driver.getWindowHandles();
        Iterator<String> itr = win.iterator();
        String parentWindow = itr.next();
        String childWindow = itr.next();
        driver.switchTo().window(childWindow);
	}
	
	public void switchWindowToParent() {
		Set<String> win =driver.getWindowHandles();
        Iterator<String> itr = win.iterator();
        String parentWindow = itr.next();
        String childWindow = itr.next();
        driver.switchTo().window(parentWindow);
	}
	
	 public static void clearWebField(WebElement element){
		while(!element.getAttribute("value").equals("")){
		   element.sendKeys(Keys.BACK_SPACE);
		}
	}
	 
	public void openNewTabWithUrl(String url){
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get(url);
	} 
	 
	public void refreshUrlDriver() {
		driver.navigate().refresh();
	}
	
	public void navigateToURL(String url) {
		driver.navigate().to(url);
	}
	
   public String getOtpMainBodyFromMail(String user1) throws UnirestException {

	   String user = user1.split("@")[0];
		System.out.println("user_+_+_+_"+user);
	    final String EMAIL_DOMAIN = "mail7.io";
	    final String EMAIL_APIKEY = "74a19512-bdd9-43f6-beb6-65579b5c8908";
	    final String EMAIL_APISecret = "28589bff-8f0e-47e0-9237-835e72d5f3fb";    
	    HttpResponse<String> httpResponse = Unirest.get("https://api.mail7.io/inbox?apikey=" + EMAIL_APIKEY + "&apisecret=" + EMAIL_APISecret + "&to=" + user)
	    .asString();
	    System.out.println( "Content-Type_-=-=-=-===-=_"+httpResponse.getHeaders().get("Content-Type"));
	    System.out.println("mail_body_-=-=-=-=_"+httpResponse.getBody());
	    return httpResponse.getBody();
   }
	


   public String generateMailId() {
	   String username = RandomStringUtils.randomAlphanumeric(8).toLowerCase();
	   System.out. println("Random Username is" + username);
	   return username;
   }
   
   public static String readexcelData(int i ,int j) throws EncryptedDocumentException, IOException {
	    
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//Testdata.xlsx");
		Sheet excel = WorkbookFactory.create(file).getSheet("Sheet1");
		String value = excel.getRow(i).getCell(j).getStringCellValue();
	   	return value;
   }
}
