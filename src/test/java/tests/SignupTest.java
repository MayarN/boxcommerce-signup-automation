package tests;

import base.BaseTest;
import org.testng.Assert;

import org.testng.annotations.Test;

public class SignupTest extends BaseTest {

    String emailAddress = "testuser" + System.currentTimeMillis() + "@example.com";
    String phoneNumber = "4" + (long)(Math.random() * 1_0000_0000L);

    @Test(description = "Verify user can successfully sign up")
    public void testSignupFlow() {
        signupPage.open();
        signupPage.acceptPleaseNotePopup();
        signupPage.navigateToSignUpWithEmailPage();
        signupPage.enterFirstname("Mayar");
        signupPage.enterLastname("Nabil");
        signupPage.selectCountry("United Arab Emirates");
        signupPage.enterPhoneNumber(phoneNumber);
        signupPage.enterEmail(emailAddress);
        signupPage.enterPassword("StrongPass123!");
        signupPage.confirmPassword("StrongPass123!");
        signupPage.clickSignupButton();

        Assert.assertTrue(signupPage.getCurrentUrl().contains("dashboard-uat.boxcommerce.com"));
    }


}
