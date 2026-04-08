package stepDefinitions;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.*;
import io.cucumber.java.en.*;

public class SupportSearchStepsDef {

	WebDriver driver;

	@Given("User is logged into the system and in a country or region that supports this feature")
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

	@And("User is in the support center")
	public void supportCentre() throws InterruptedException {
		driver.get("https://www.temu.com/support-center.html");
		Thread.sleep(1000);
	}

	@When("User inputs {string}")
	public void input(String keyword) throws InterruptedException {
		WebElement searchBox = driver.findElement(By.xpath("//input[contains(@class, 'input-1Rrsq')]"));
		searchBox.clear();
		searchBox.sendKeys(keyword);
		Thread.sleep(1000);
	}

	@And("User clicks the search icon")
	public void btnClick() throws InterruptedException {
		WebElement search = driver.findElement(By.className("searchIconContainer-YnPN1"));
		search.click();
		Thread.sleep(1500);
	}

	@Then("User should see relevant articles with {string}")
	public void articlesDisplay(String expected) throws InterruptedException {
		String originalWindow = driver.getWindowHandle();
		for (String windowHandle : driver.getWindowHandles()) {
			if (!windowHandle.equals(originalWindow)) {
				driver.switchTo().window(windowHandle);
				System.out.println("Switched to new tab.");
				break;
			}
		}
		// Count all search results that contain the expected text
		java.util.List<WebElement> results = driver.findElements(By.xpath("//*[contains(text(), '" + expected + "')]"));
		int actualRes = results.size() - 2;

		if (actualRes < 0)
			actualRes = 0;

		System.out.println("Number of search results found containing '" + expected + "': " + results.size());

		if (results.size() > 0) {
			System.out.println("At least one result has been found.");
		} else {
			System.out.println("No results found for: " + expected);
		}
		Thread.sleep(1000);
		driver.quit();
	}
}
