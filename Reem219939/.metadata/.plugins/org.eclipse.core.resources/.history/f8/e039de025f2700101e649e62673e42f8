package stepDefinitions;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.*;
import io.cucumber.java.en.*;

public class RequestItemStepsDef {

    WebDriver driver;

    @Given("user is logged in and has a linked copied")
    public void user_is_logged_in_and_has_a_linked_copied() {
        System.setProperty("webdriver.gecko.driver", "C:\\Users\\ACER\\Desktop\\geckodriver-v0.36.0-win64\\geckodriver.exe");

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");

        FirefoxProfile profile = new FirefoxProfile(
                new java.io.File("C:\\Users\\ACER\\AppData\\Roaming\\Mozilla\\Firefox\\Profiles\\il9atcjx.Reem"));
        options.setProfile(profile);

        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
    }

    @Given("user navigates to the Request an item page")
    public void user_navigates_to_the_request_an_item_page() throws InterruptedException {
        driver.get(
                "https://www.temu.com/bgch_request_item.html?enter_scene=support&_x_sessn_id=27msnu1a61&refer_page_name=support-center&refer_page_id=10318_1744543279120_hjfsoq2kdl&refer_page_sn=10318");
        Thread.sleep(1000);
    }

    @When("user pastes the link into the text box")
    public void user_pastes_the_link_into_the_text_box() {
        WebElement input = driver.findElement(By.cssSelector(".input-2sdxr"));
        input.sendKeys("https://surl.li/rfydjv");
    }

    @When("clicks on the submit feedback button")
    public void clicks_on_the_submit_feedback_button() throws InterruptedException {
    	 String originalWindow = driver.getWindowHandle();
    	WebElement submit = driver.findElement(By.className("btn-2ugbv"));
        submit.click();
        Thread.sleep(1000);
        
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(originalWindow);
                System.out.println("Switched back to original tab.");
                break;
            }
        }
        Thread.sleep(1500);
        
    }

    @Then("a prompt stating {string} appears")
    public void a_prompt_stating(String expectedMessage) throws InterruptedException {
    	System.out.println("snda");
    	Thread.sleep(2000); // Wait for the message to appear

    	List<WebElement> messageElements = driver.findElements(By.cssSelector(".message"));
        System.out.println("Total .message elements found: " + messageElements.size());

        boolean expectedMessageFound = false;

        for (WebElement messageElement : messageElements) {
            String text = messageElement.getText();
            System.out.println("Message found: " + text);
            if (text.contains(expectedMessage)) {
                expectedMessageFound = true;
                break;
            }
        }

        if (expectedMessageFound) {
            System.out.println("Expected message found: " + expectedMessage);
        } else {
            System.out.println("Expected message NOT found: " + expectedMessage);
            assert false : "Test failed - Expected message not found.";
        }

        Thread.sleep(1000);
        driver.quit();
    }
}
