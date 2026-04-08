package testngpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;

public class SupportSearchInvalidTest extends BaseClass {
	
	@BeforeClass
	public void display()
	{
		System.out.println("Support Search Invalid Test Started.");
	}

	String originalWindow; // Stored before search
	String newWindow; // Stored when switching to new tab

	@Test
	public void invalidSearchTest() throws InterruptedException {
		driver.get("https://www.temu.com/support-center.html");
		Thread.sleep(1000);

		originalWindow = driver.getWindowHandle();

		WebElement searchBox = driver.findElement(By.xpath("//input[contains(@class, 'input-1Rrsq')]"));
		searchBox.sendKeys("sfs");
		Thread.sleep(1000);

		WebElement search = driver.findElement(By.className("searchIconContainer-YnPN1"));
		search.click();
		Thread.sleep(1000);

		 for (String windowHandle : driver.getWindowHandles()) {
	            if (!windowHandle.equals(originalWindow)) {
	                driver.switchTo().window(windowHandle);
	                newWindow = windowHandle;  // Save new window handle
	                System.out.println("Switched to new tab.");
	                break;
	            }
	        }


		Thread.sleep(5000);

		WebElement result = driver.findElement(By.xpath("//*[contains(text(), 'No results for')]"));

		if (result != null) {
			System.out.println(result.getText());
			System.out.println("Expected result was displayed");
		} else {
			System.out.println("Expected result was not displayed.");
		}
	}

	@AfterClass
	public void originalWindow() {
		if (newWindow != null && !newWindow.equals(originalWindow)) {
			// Close the new tab
			driver.close();
			System.out.println("Closed the new tab.");

			// Switch back to the original window
			driver.switchTo().window(originalWindow);
			System.out.println("Switched back to original tab.");
		} else {
			System.out.println("No new tab to close.");
		}
	}
}
