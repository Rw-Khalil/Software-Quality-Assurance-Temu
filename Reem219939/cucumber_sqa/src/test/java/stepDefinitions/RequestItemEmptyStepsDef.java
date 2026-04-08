package stepDefinitions;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.*;
import io.cucumber.java.en.*;

public class RequestItemEmptyStepsDef {

    WebDriver driver;

    @Given("user is logged into the system")
    public void logIn() {
        System.setProperty("webdriver.gecko.driver",
                "C:\\Users\\ACER\\Desktop\\geckodriver-v0.36.0-win64\\geckodriver.exe");

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");

        FirefoxProfile profile = new FirefoxProfile(
                new java.io.File("C:\\Users\\ACER\\AppData\\Roaming\\Mozilla\\Firefox\\Profiles\\il9atcjx.Reem"));
        options.setProfile(profile);

        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
    }

    @Given("user is on the request an item page")
    public void goToPage() throws InterruptedException {
        driver.get("https://www.temu.com/bgch_request_item.html");
        Thread.sleep(3000);
    }

    @When("user leaves the field empty")
    public void user_leaves_the_field_empty() {
        WebElement input = driver.findElement(By.cssSelector(".input-2sdxr"));
        input.clear(); 
    }

    @When("clicks on the submit button")
    public void subBtn() throws InterruptedException {
        String originalWindow = driver.getWindowHandle();

        WebElement submit = driver.findElement(By.className("btn-2ugbv"));
        submit.click();
        Thread.sleep(2500);

        // If new tab opened, switch back
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(originalWindow);
                System.out.println("Switched back to original tab.");
                break;
            }
        }
        Thread.sleep(1500);
    }

    @Then("a prompt stating {string} is shown")
    public void display(String expectedMessage) throws InterruptedException {
        Thread.sleep(1000);

        try {
            WebElement errorMessage = driver.findElement(By.cssSelector(".message"));
            String actualMessage = errorMessage.getText();
            System.out.println("Message displayed: " + actualMessage);

            if (actualMessage.contains(expectedMessage)) {
                System.out.println("Correct prompt displayed.");
            } else {
                System.out.println("Prompt did not match expected.");
                assert false : "Expected: '" + expectedMessage + "' but found: '" + actualMessage + "'";
            }

        } catch (NoSuchElementException e) {
            System.out.println("No prompt found.");
            assert false : "No prompt found for empty input.";
        }

        Thread.sleep(1000);
        driver.quit();
    }
}
