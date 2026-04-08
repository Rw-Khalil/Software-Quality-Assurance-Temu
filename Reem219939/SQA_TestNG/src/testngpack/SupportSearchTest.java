package testngpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;

public class SupportSearchTest extends BaseClass {

	@BeforeClass
	public void display()
	{
		System.out.println("Support Search Test Started.");
	}
    @Test
    public void validSearchTest() throws InterruptedException {

    	// Then continue:
    	driver.get("https://www.temu.com/support-center.html");
        driver.get("https://www.temu.com/support-center.html");
        Thread.sleep(1000);
        
        WebElement searchBox = driver.findElement(By.xpath("//input[contains(@class, 'input-1Rrsq')]"));
        searchBox.sendKeys("order");
        Thread.sleep(1000);
        
        WebElement search = driver.findElement(By.className("searchIconContainer-YnPN1"));
        search.click();
        Thread.sleep(1000);
        
     // Switch to new tab if it opened
        String originalWindow = driver.getWindowHandle();
     		for (String windowHandle : driver.getWindowHandles()) {
     			if (!windowHandle.equals(originalWindow)) {
     				driver.switchTo().window(windowHandle);
     				System.out.println("Switched to new tab.");
     				break;
     			}
     		}

        Thread.sleep(5000);

        WebElement result = driver.findElement(By.xpath("//*[contains(text(), 'Order')]"));

        if (result != null) {
            System.out.println("Expected result containing 'Order' is displayed.");
        } else {
            System.out.println("Expected result is not displayed.");
        }
    }
}
