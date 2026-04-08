package stepDefinitions;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.*;
import io.cucumber.java.en.*;

public class SupportSearchInvalidStepsDef {

	WebDriver driver;

	@Given("User is logged in and is in a country or region that supports this feature")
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

	@And("User navigates to support")
	public void navigation() throws InterruptedException {
		driver.get("https://www.temu.com/support-center.html");
		Thread.sleep(1000);
	}

	@When("User searches for {string}")
	public void searchInvalid(String keyword) throws InterruptedException {
		WebElement searchBox = driver.findElement(By.xpath("//input[contains(@class, 'input-1Rrsq')]"));
		searchBox.clear();
		searchBox.sendKeys(keyword);
		Thread.sleep(500);
	}

	@And("User clicks search")
	public void click() throws InterruptedException {
		WebElement search = driver.findElement(By.className("searchIconContainer-YnPN1"));
		search.click();
		Thread.sleep(1000);
		System.out.println("Bye");
	}

	@Then("User should see {string}")
    public void message(String expected) throws InterruptedException {
    	String originalWindow = driver.getWindowHandle();
		for (String windowHandle : driver.getWindowHandles()) {
			if (!windowHandle.equals(originalWindow)) {
				driver.switchTo().window(windowHandle);
				System.out.println("Switched to new tab.");
				break;
			} 
		}
		try {
        WebElement result = driver.findElement(By.xpath("//*[contains(text(), '" + expected + "')]"));
        if (result.isDisplayed()) {
            System.out.println("Result displayed: " + result.getText());
        } else {
            System.out.println("Result not found");
        }
        Thread.sleep(1000);
        driver.quit();	
		}catch (NoSuchElementException e) {
		    System.out.println("No result found for expected text: " + expected);
		    assert false : "Test failed - expected result not found.";
			
		
    }
    }
}
