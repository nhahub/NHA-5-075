package Tests;

import com.tfp.config.Config;
import com.tfp.pages.SignUpPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTests extends PublicBaseTest {

    private static String uniqueEmail() {
        return "auto_" + System.currentTimeMillis() + "@example.com";
    }

    @Test(description = "TFP-150: Verify that the user can click on Sign up and the form opens")
    public void TFP150_signUpFormOpens() {
        SignUpPage page = new SignUpPage(driver);
        page.openFromLoginPage();

        page.waitForUrlContains("signup");
        Assert.assertTrue(page.isFormDisplayed(), "The sign up form should be displayed");
    }

    @Test(description = "TFP-151: Verify that an error appears when a required field is empty")
    public void TFP151_requiredFieldEmpty() {
        SignUpPage page = new SignUpPage(driver).openPage();
        page.fillAndSubmit(null, null, null, null);

        Assert.assertTrue(page.showsError(), "An error should appear for the empty required fields");
        Assert.assertTrue(page.isOnSignupPage(), "The user should remain on the sign up page");
    }

    @Test(description = "TFP-152: Verify that an error appears when the email is already registered")
    public void TFP152_emailAlreadyRegistered() {
        SignUpPage page = new SignUpPage(driver).openPage();
        page.fillAndSubmit(Config.user(), "Test User", "Passw0rd#12345", "Passw0rd#12345");

        Assert.assertTrue(page.showsError(), "An error should appear for an already registered email");
        Assert.assertTrue(page.isOnSignupPage(), "The user should remain on the sign up page");
    }

    @Test(description = "TFP-157: Verify that an error appears when the password and confirm password do not match")
    public void TFP157_passwordsDoNotMatch() {
        SignUpPage page = new SignUpPage(driver).openPage();
        page.fillAndSubmit(uniqueEmail(), "Test User", "Passw0rd#12345", "Different#99999");

        Assert.assertTrue(page.showsError(), "An error should appear when the passwords do not match");
        Assert.assertTrue(page.isOnSignupPage(), "The user should remain on the sign up page");
    }

    @Test(description = "TFP-158: Verify that an error appears when the email format is invalid")
    public void TFP158_invalidEmailFormat() {
        SignUpPage page = new SignUpPage(driver).openPage();
        page.fillAndSubmit("userexample.com", "Test User", "Passw0rd#12345", "Passw0rd#12345");

        Assert.assertTrue(page.showsError(), "An error should appear for the invalid email");
        Assert.assertTrue(page.isOnSignupPage(), "The user should remain on the sign up page");
    }
}
