package testngpack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;

public class SupportSearchEmptyTest extends BaseClass {

	@BeforeClass
	public void display()
	{
		System.out.println("Support Search Empty Test Started.");
	}
	
	@Test
	public void emptySearchTest() throws InterruptedException {
		driver.get("https://www.temu.com/support-center.html");
		Thread.sleep(1000);

		WebElement search = driver.findElement(By.className("searchIconContainer-YnPN1"));
		search.click();
		Thread.sleep(1000);

		boolean found = false;
		List<WebElement> messages = driver.findElements(By.cssSelector(".message"));
		for (WebElement message : messages) {

			if (message.isDisplayed() && message.getText().equals("Please enter your question")) {
				System.out.println("Message displayed successfully.");
				System.out.println("Message:" + message.getText());
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Message not found.");
		}
	}
}
