package testngpack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.testng.annotations.*;

public class RequestItemTests {

    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Starting Test On Firefox Browser");
        System.setProperty("webdriver.gecko.driver", "C:\\Users\\ACER\\Desktop\\geckodriver-v0.36.0-win64\\geckodriver.exe");

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");

        FirefoxProfile profile = new FirefoxProfile(new java.io.File("C:\\Users\\ACER\\AppData\\Roaming\\Mozilla\\Firefox\\Profiles\\il9atcjx.Reem"));
        options.setProfile(profile);

        driver = new FirefoxDriver(options);
    }

    @Test(dataProvider = "linkProvider")
    public void testRequestItemSubmission(String link, String expectedMessage) {
        try {
            driver.manage().window().maximize();
            driver.get("https://www.temu.com/bgch_request_item.html");
            Thread.sleep(3000);

            WebElement input = driver.findElement(By.cssSelector(".input-2sdxr"));
            input.sendKeys(link);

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

            if (expectedMessage.equals("Please paste the link")) {
                // Special case: invalid input -> check warning below the text field
                WebElement errorMessage = driver.findElement(By.xpath("//div[contains(@class, 'warningWrap')]//span"));
                String actualMessage = errorMessage.getText();
                System.out.println("Warning message: " + actualMessage);

                if (actualMessage.contains(expectedMessage)) {
                    System.out.println("Correct warning found: " + expectedMessage);
                } else {
                    System.out.println("Warning message did not match.");
                }
            } else {
                // Normal case: look for .message elements
                List<WebElement> messageElements = driver.findElements(By.cssSelector(".message"));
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
                }
            }
            Thread.sleep(1500);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @DataProvider(name = "linkProvider")
    public Object[][] linkProviderMethod() {
        return new Object[][] {
            {"https://surl.li/rfydjv", "Submitted successfully"},
            {"hello", "Please paste the link"},
            {"", "Please select at least one option"}
        };
    }

    @AfterMethod
    public void afterMethod() {
        driver.quit();
        System.out.println("Finished Test On Firefox Browser");
    }
}
