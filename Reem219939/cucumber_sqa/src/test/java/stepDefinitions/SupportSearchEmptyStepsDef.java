package stepDefinitions;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.*;
import io.cucumber.java.en.*;

public class SupportSearchEmptyStepsDef {

	WebDriver driver;

	@Given("User is logged in and in a country or region that supports this feature")
	public void setup() {
		System.setProperty("webdriver.gecko.driver",
				"C:\\Users\\ACER\\Desktop\\geckodriver-v0.36.0-win64\\geckodriver.exe");
		FirefoxOptions options = new FirefoxOptions();
		FirefoxProfile profile = new FirefoxProfile(
				new java.io.File("C:\\Users\\ACER\\AppData\\Roaming\\Mozilla\\Firefox\\Profiles\\il9atcjx.Reem"));
		options.setProfile(profile);
		driver = new FirefoxDriver(options);
		driver.manage().window().maximize();

	}

	@And("User navigates to the support center page")
	public void navigate() throws InterruptedException {
		driver.get("https://www.temu.com/support-center.html");
		Thread.sleep(1000);
	}

	@When("User clicks the search button without typing")
	public void buttonClick() throws InterruptedException {
		WebElement searchBox = driver.findElement(By.xpath("//input[contains(@class, 'input-1Rrsq')]"));
		searchBox.clear();
		WebElement search = driver.findElement(By.className("searchIconContainer-YnPN1"));
		search.click();
		Thread.sleep(1000);
	}

	@Then("Prompt stating {string} is displayed")
	public void display(String expected) throws InterruptedException {
		boolean found = false;
		List<WebElement> messages = driver.findElements(By.cssSelector(".message"));
		for (WebElement message : messages) {

			if (message.isDisplayed() && message.getText().equals(expected)) {
				System.out.println("Message displayed successfully.");
				System.out.println("Message:" + message.getText());
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Message not found.");
		}
		Thread.sleep(1000);
		driver.quit();
	}
}
