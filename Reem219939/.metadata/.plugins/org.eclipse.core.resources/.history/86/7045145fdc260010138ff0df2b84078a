package testngpack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.testng.annotations.*;

public class BaseClass {

    protected static WebDriver driver;

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Test Suite Started");
        System.setProperty("webdriver.gecko.driver", "C:\\Users\\ACER\\Desktop\\geckodriver-v0.36.0-win64\\geckodriver.exe");

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");

        FirefoxProfile profile = new FirefoxProfile(new java.io.File(
                "C:\\Users\\ACER\\AppData\\Roaming\\Mozilla\\Firefox\\Profiles\\il9atcjx.Reem"));
        options.setProfile(profile);

        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("Test Suite Ended");
        if (driver != null) {
            driver.quit();
        }
    }
}