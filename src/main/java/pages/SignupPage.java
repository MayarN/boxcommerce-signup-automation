package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignupPage {
    WebDriver driver;

    // Locators
    private By signUpWithEmailButton = By.xpath("//button[contains(.,' Sign up with email/phone no')]");
    private By firstnameInput = By.xpath("//input[@formcontrolname='firstName']");
    private By lastnameInput = By.xpath("//input[@formcontrolname='lastName']");
    private By selectCountry = By.id("mat-select-value-0");
    private By phoneNumberInput = By.xpath("//input[@placeholder='Phone number']");
    private By emailInput = By.xpath("//input[@formcontrolname='email']");
    private By password = By.xpath("//input[@formcontrolname='password']");
    private By confirmPassword = By.xpath("//input[@formcontrolname='confirmPassword']");
    private By submitButton = By.xpath("//button[@type='submit']");
    private By okButton = By.xpath("//button[@class='w-full bc-accent']");

    public SignupPage(WebDriver driver) {
        this.driver = driver;
    }

    //actions
    public void open() {
        driver.get("https://dashboard-uat.boxcommerce.com/en-GB/auth/sign-up");
    }

    public void navigateToSignUpWithEmailPage() {
        driver.findElement(signUpWithEmailButton).click();
    }

    public void enterFirstname(String firstname) {
        driver.findElement(firstnameInput).sendKeys(firstname);
    }

    public void enterLastname(String lastname) {
        driver.findElement(lastnameInput).sendKeys(lastname);
    }

    public void selectCountry(String countryName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement countryDropdown = wait.until(ExpectedConditions.elementToBeClickable(selectCountry));
        countryDropdown.click();
        WebElement countryOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'" + countryName + "')]")));
        countryOption.click();
    }

    public void enterPhoneNumber(String phoneNumber) {
        driver.findElement(phoneNumberInput).sendKeys(phoneNumber);
    }
    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(this.password).sendKeys(password);
    }

    public void confirmPassword(String confirmPassword) {
        driver.findElement(this.confirmPassword).sendKeys(confirmPassword);
    }


    public void clickSignupButton() {
        driver.findElement(submitButton).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void acceptPleaseNotePopup() {
        driver.findElement(okButton).click();
    }
}
