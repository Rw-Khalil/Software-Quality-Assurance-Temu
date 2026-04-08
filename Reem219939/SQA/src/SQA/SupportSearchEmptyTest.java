package SQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

public class SupportSearchEmptyTest {
	 public static void main(String[] args) {
	
	        System.setProperty("webdriver.gecko.driver", "C:\\Users\\ACER\\Desktop\\geckodriver-v0.36.0-win64\\geckodriver.exe");
	  
	  FirefoxOptions options = new FirefoxOptions();
	  options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");
	  
	  FirefoxProfile profile = new FirefoxProfile(new java.io.File("C:\\Users\\ACER\\AppData\\Roaming\\Mozilla\\Firefox\\Profiles\\il9atcjx.Reem"));
	  
	  options.setProfile(profile);
    
    //Initialize firefox WebDriver
     WebDriver driver = new FirefoxDriver(options);

  try {
      // Maximize browser
      driver.manage().window().maximize();
      
      // Navigate to Temu Support Center
      driver.get("https://www.temu.com/support-center.html?refer_page_name=home&refer_page_id=10005_1744486477791_uhxu57fwve&refer_page_sn=10005&_x_sessn_id=06gbrpizbq");

      //Time to login & do the verification
//      Thread.sleep(45000);
      
      // Locate the search button
      WebElement search = driver.findElement(By.className("searchIconContainer-YnPN1"));
      search.click();
      
      Thread.sleep(500);
      
      WebElement Message = driver.findElement(By.cssSelector(".message"));
      
      
      if (Message.isDisplayed()) {
    	  System.out.println("Message displayed successfully.");
      }
      else {
    	  System.out.println("Message not displayed");
      }
     
  } catch (Exception e) {
      System.out.println("Test failed: " + e.getMessage());
  } finally {
      // Close the browser
      driver.quit();
  }
}
}
