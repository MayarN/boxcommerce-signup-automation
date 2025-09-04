package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.SignupPage;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
     protected SignupPage signupPage;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);   // no need for setProperty
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        signupPage = new SignupPage(driver);
    }

   /* @AfterMethod
    public void tearDown() {
        driver.quit();
    }*/
}
