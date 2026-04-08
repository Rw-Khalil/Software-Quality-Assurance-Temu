package SQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

public class RequestItemInvalid {
	public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "C:\\Users\\ACER\\Desktop\\geckodriver-v0.36.0-win64\\geckodriver.exe");
  	  
  	  FirefoxOptions options = new FirefoxOptions();
  	  options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");
  	  
  	  FirefoxProfile profile = new FirefoxProfile(new java.io.File("C:\\Users\\ACER\\AppData\\Roaming\\Mozilla\\Firefox\\Profiles\\il9atcjx.Reem"));
  	  
  	  options.setProfile(profile);
        
  	//Initialize firefox WebDriver
        WebDriver driver = new FirefoxDriver(options);

      try {
    	  //This code closes any windows that might open while testing
    	  String originalWindow = driver.getWindowHandle();
    	  for (String windowHandle : driver.getWindowHandles()) {
    		    if (!originalWindow.contentEquals(windowHandle)) {
    		        driver.switchTo().window(windowHandle);
    		        driver.close(); 
    		        driver.switchTo().window(originalWindow); // Back to main
    		        break;
    		    }
    		}
         
          // Maximize browser
          driver.manage().window().maximize();
          
          // Navigate to Temu Support Center
          driver.get("https://www.temu.com/bgch_request_item.html?enter_scene=support&_x_sessn_id=27msnu1a61&refer_page_name=support-center&refer_page_id=10318_1744543279120_hjfsoq2kdl&refer_page_sn=10318");
          Thread.sleep(3000);

          WebElement input = driver.findElement(By.cssSelector(".input-2sdxr"));
          // Type a keyword(s)
          input.sendKeys("hello");
          
          WebElement submit = driver.findElement(By.className("btn-2ugbv"));
          submit.click();
          Thread.sleep(4000);
          
          //Get the message that appears below the text area
          WebElement errorMessage = driver.findElement(By.xpath("//div[contains(@class, 'warningWrap')]//span"));
          System.out.println(errorMessage.getText());
        
          Thread.sleep(4000);
          
      } catch (Exception e) {
          System.out.println("Test failed: " + e.getMessage());
      } finally {
          // Close the browser
          driver.quit();
      }
  }
}
