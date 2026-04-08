package SQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

public class SupportSearchInvalidTest {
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
           Thread.sleep(3000);  
           
        // Switch to the correct window if a new one opened
           String originalWindow = driver.getWindowHandle();
           for (String handle : driver.getWindowHandles()) {
               if (!handle.equals(originalWindow)) {
                   driver.switchTo().window(handle);
                   break;
               }
           }
           
           //Time to login & do the verification
//           Thread.sleep(45000);
           
           // Locate the search input field
           WebElement searchBox = driver.findElement(By.xpath("//input[contains(@class, 'input-1Rrsq')]"));

           // Type a keyword(s)
           searchBox.sendKeys("sfs");
                   
//           Thread.sleep(3000);  
           WebElement search = driver.findElement(By.className("searchIconContainer-YnPN1"));
           search.click();

           // Wait for results to load 
           Thread.sleep(5000);
           
           WebElement result = driver.findElement(By.xpath("//*[contains(text(), 'No results for')]"));
//           System.out.println(result);
//           String res = result.getText();
//           System.out.println(res);
//           
           if (result != null)
           {
        	   System.out.println("Expected result is displayed");
           }
           else {
        	   System.out.println("Expected result is not displayed.");
           }
           
       } catch (Exception e) {
           System.out.println("Test failed: " + e.getMessage());
       } finally {
           // Close the browser
           driver.quit();
       }
   }
}
