package stepDefinitions;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.*;
import io.cucumber.java.en.*;

public class RequestItemInvalidStepsDef {

    WebDriver driver;

    @Given("user is logged in")
    public void user_is_logged_in() {
        System.setProperty("webdriver.gecko.driver", "C:\\Users\\ACER\\Desktop\\geckodriver-v0.36.0-win64\\geckodriver.exe");

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");

        FirefoxProfile profile = new FirefoxProfile(
                new java.io.File("C:\\Users\\ACER\\AppData\\Roaming\\Mozilla\\Firefox\\Profiles\\il9atcjx.Reem"));
        options.setProfile(profile);

        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
    }

    @Given("user navigates to Request an item")
    public void user_navigates_to_request_an_item() throws InterruptedException {
        driver.get("https://www.temu.com/bgch_request_item.html");
        Thread.sleep(3000);
    }

    @When("user enters {string} into the field")
    public void user_enters_into_the_field(String link) {
        WebElement input = driver.findElement(By.cssSelector(".input-2sdxr"));
        input.sendKeys(link);
    }

    @When("clicks on the button")
    public void clicks_on_the_button() throws InterruptedException {
        String originalWindow = driver.getWindowHandle();

        WebElement submit = driver.findElement(By.className("btn-2ugbv"));
        submit.click();
        Thread.sleep(2500);

        // If a new tab opened, switch back to original tab
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(originalWindow);
                System.out.println("Switched back to original tab.");
                break;
            }
        }
        Thread.sleep(1500);
    }

    @Then("a warning stating {string} appears")
    public void a_warning_stating_appears(String expectedMessage) throws InterruptedException {
        Thread.sleep(1000);

        try {
            WebElement errorMessage = driver.findElement(By.xpath("//div[contains(@class, 'warningWrap')]//span"));
            String actualMessage = errorMessage.getText();
            System.out.println("Warning message found: " + actualMessage);

            if (actualMessage.contains(expectedMessage)) {
                System.out.println("Correct warning displayed.");
            } else {
                System.out.println("Warning did not match expected.");
                assert false : "Expected: '" + expectedMessage + "' but found: '" + actualMessage + "'";
            }

        } catch (NoSuchElementException e) {
            System.out.println("No warning message found at all.");
            assert false : "No warning message found.";
        }

        Thread.sleep(1000);
        driver.quit();
    }
}
