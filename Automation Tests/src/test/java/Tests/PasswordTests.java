package Tests;

import com.tfp.config.Config;
import com.tfp.pages.SecurityPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PasswordTests extends PortalBaseTest {

    @Test(description = "TFP-176: Verify the password is not changed when the current password is wrong")
    public void TFP176_wrongCurrentPassword() {
        SecurityPage page = new SecurityPage(driver).openPage();
        page.submitPasswordChange("WrongCurrent#999", "NewPass#12345", "NewPass#12345");

        Assert.assertTrue(page.showsValidationError(), "An error should show for the wrong current password");
    }

    @Test(description = "TFP-179: Verify the password is not changed when New Password and Verify New Password do not match")
    public void TFP179_passwordsDoNotMatch() {
        SecurityPage page = new SecurityPage(driver).openPage();
        page.submitPasswordChange(Config.password(), "NewPass#12345", "Different#99999");

        Assert.assertTrue(page.showsValidationError(), "An error should show when the new passwords do not match");
    }

    @Test(description = "TFP-180: Verify validation when all fields are empty")
    public void TFP180_allFieldsEmpty() {
        SecurityPage page = new SecurityPage(driver).openPage();
        page.submitPasswordChange("", "", "");

        Assert.assertTrue(page.showsValidationError(), "Validation should show for empty fields");
    }
}
