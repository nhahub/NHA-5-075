package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TimesheetsPlanningTests extends EmployeeBaseTest {

    @Test(description = "TFP-2695: Verify employee can access the Timesheets module")
    public void TFP2695_accessTimesheets() {
        String home = backend.openHome().currentUrl();
        backend.openApp("Timesheets");

        Assert.assertTrue(backend.waitForUrlChange(home), "Timesheets module should open");
        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-2696: Verify navigating between weeks in Timesheets")
    public void TFP2696_navigateBetweenWeeks() {
        backend.openApp("Timesheets");
        String current = backend.contentText();
        backend.clickNext();

        Assert.assertNotEquals(backend.contentText(), current, "A different week should be displayed");
    }

    @Test(description = "TFP-2708: Verify navigating to a previous week and returning to the current week")
    public void TFP2708_previousWeekAndBack() {
        backend.openApp("Timesheets");
        String current = backend.contentText();
        backend.clickPrevious();
        backend.clickNext();

        Assert.assertEquals(backend.contentText(), current, "The current week should be displayed again");
    }

    @Test(description = "TFP-2711: Verify viewing scheduled shifts in Planning")
    public void TFP2711_viewScheduledShifts() {
        backend.openApp("Planning");

        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
        Assert.assertFalse(backend.contentText().isBlank(), "The schedule should be displayed");
    }

    @Test(description = "TFP-2713: Verify navigating between schedule weeks in Planning")
    public void TFP2713_navigateScheduleWeeks() {
        backend.openApp("Planning");
        String current = backend.contentText();
        backend.clickNext();

        Assert.assertNotEquals(backend.contentText(), current, "A different week should be displayed");
    }
}
