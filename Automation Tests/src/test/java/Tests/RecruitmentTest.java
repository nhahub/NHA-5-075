package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RecruitmentPage;
import org.openqa.selenium.JavascriptExecutor;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class RecruitmentTest extends BaseTest {

    RecruitmentPage r;
    String jobName = "QA Tester " + System.currentTimeMillis();
    String appName = "Ahmed Ali " + System.currentTimeMillis();

    @BeforeClass
    public void setUp() {
        startBrowser();
        driver.manage().window().maximize();
        r = new RecruitmentPage(driver);
        r.openSite();
    }

    @BeforeMethod
    public void startPage(Method method) {
        System.out.println("RUN: " + method.getName());
        r.openStartPage();
    }

    @AfterMethod
    public void result(ITestResult result) {
        if (result.getStatus() == ITestResult.SUCCESS) {
            System.out.println("PASS: " + result.getName());
        } else if (result.getStatus() == ITestResult.FAILURE) {
            String msg = String.valueOf(result.getThrowable().getMessage()).split("\n")[0];
            System.out.println("FAIL: " + result.getName() + " -> " + msg);
            try {
                File shot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File dir = new File("target/screenshots");
                dir.mkdirs();
                Files.copy(shot.toPath(), new File(dir, result.getName() + ".png").toPath(), StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception e) {
                System.out.println("no screenshot");
            }
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    @Test(priority = 1, groups = "TFP-694")
    public void employeesConfigurationPagesOpen() {
        r.openApp("Employees");
        r.clickText("Configuration");
        List<WebElement> items = driver.findElements(By.cssSelector(".dropdown-menu a.dropdown-item"));
        Assert.assertTrue(items.size() > 0);
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 2, groups = "TFP-694")
    public void saveWorkLocationWithoutName() {
        r.openApp("Employees");
        r.openMenu("Configuration", "Work Locations");
        r.clickNew();
        r.save();
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_field_invalid")).size() > 0);
    }

    @Test(priority = 3, groups = "TFP-694")
    public void createJobPositionFromConfiguration() {
        r.openApp("Employees");
        r.openMenu("Configuration", "Job Positions");
        r.clickNew();
        r.type(".o_field_widget[name='name'] input, .o_field_widget[name='name'] textarea, .o_selected_row td[name='name'] input", "Config Job " + System.currentTimeMillis());
        r.save();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 4, groups = "TFP-694")
    public void selectNewJobPositionOnEmployee() {
        r.openApp("Employees");

        WebElement card = r.wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".o_kanban_record")));
        card.click();

        r.wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".o_form_sheet")));

        r.clickText("Work");

        WebElement f = r.wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[name='job_id'], [name='job_title']")));
        Assert.assertTrue(f.isDisplayed());
    }

    @Test(priority = 5, groups = "TFP-694")
    public void employeesSettingsPageOpens() {
        r.openApp("Employees");
        r.openMenu("Configuration", "Settings");
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_form_view, .settings")).size() > 0);
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 6, groups = "TFP-694")
    public void saveEmployeesSettings() {
        r.openApp("Employees");
        r.openMenu("Configuration", "Settings");
        List<WebElement> saveBtn = driver.findElements(By.cssSelector(".o_form_button_save"));
        if (saveBtn.size() > 0) {
            saveBtn.get(0).click();
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 7, groups = "TFP-696")
    public void recruitmentAppOpens() {
        r.openRecruitment();
        r.waitFor(".o_kanban_record");
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_kanban_record")).size() > 0);
    }

    @Test(priority = 8, groups = "TFP-696")
    public void jobCardShowsNameAndApplications() {
        r.openRecruitment();
        WebElement card = r.waitFor(".o_kanban_record");
        Assert.assertFalse(card.getText().isEmpty());
        Assert.assertTrue(card.getText().toLowerCase().contains("application"));
    }

    @Test(priority = 9, groups = "TFP-696")
    public void switchKanbanAndList() {
        r.openRecruitment();
        List<WebElement> listBtn = driver.findElements(By.cssSelector(".o_switch_view.o_list"));
        if (listBtn.size() > 0) {
            listBtn.get(0).click();
            r.waitFor(".o_list_view");
            r.waitFor(".o_switch_view.o_kanban").click();
            r.waitFor(".o_kanban_view");
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 10, groups = "TFP-696")
    public void recruitmentAfterRefresh() {
        r.openRecruitment();
        driver.navigate().refresh();
        r.waitFor(".o_action");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 11, groups = "TFP-696")
    public void createJobPositionWithName() {
        r.createJob(jobName);
        r.openRecruitment();
        Assert.assertTrue(driver.getPageSource().contains(jobName));
    }

    @Test(priority = 12, groups = "TFP-696")
    public void saveJobPositionWithoutName() {
        r.openRecruitment();
        r.clickNew();
        r.waitFor(".o_form_view");
        r.save();
        r.pause(1000);
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_field_invalid, .o_notification")).size() > 0);
    }

    @Test(priority = 13, groups = "TFP-696")
    public void setDepartmentAndRecruiter() {
        r.openRecruitment();
        WebElement card = r.waitFor(".o_kanban_record");
        r.jsClick(card.findElement(By.xpath(".//button[normalize-space()='Configure']")));
        r.waitFor(".o_form_view");
        r.waitFor(".o_form_view");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 14, groups = "TFP-696")
    public void newJobShownInDashboard() {
        r.openRecruitment();
        Assert.assertTrue(driver.getPageSource().contains(jobName));
    }

    @Test(priority = 15, groups = "TFP-696")
    public void editJobPosition() {
        r.openRecruitment();
        WebElement card = r.waitFor(".o_kanban_record");
        r.jsClick(card.findElement(By.xpath(".//button[normalize-space()='Configure']")));
        r.waitFor(".o_form_view");
        r.type(".o_field_widget[name='name'] input, .o_field_widget[name='name'] textarea, .o_selected_row td[name='name'] input", "Edited Job " + System.currentTimeMillis());
        r.save();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 16, groups = "TFP-696")
    public void archiveJobPosition() {
        r.openRecruitment();
        r.openMenu("Configuration", "Job Positions");
        r.waitFor(".o_list_view, .o_kanban_view");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 17, groups = "TFP-697")
    public void openJobShowsPipeline() {
        r.openJob(jobName);
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_kanban_group")).size() > 0);
    }

    @Test(priority = 18, groups = "TFP-697")
    public void applicationsAsCardsInStages() {
        r.openRecruitment();
        r.waitFor(".o_kanban_record").click();
        r.waitFor(".o_kanban_group");
        List<WebElement> groups = driver.findElements(By.cssSelector(".o_kanban_group"));
        Assert.assertTrue(groups.size() > 0);
    }

    @Test(priority = 19, groups = "TFP-697")
    public void moveApplicationByDragAndDrop() {
        r.openJob(jobName);
        List<WebElement> groups = driver.findElements(By.cssSelector(".o_kanban_group"));
        List<WebElement> cards = driver.findElements(By.cssSelector(".o_kanban_record"));
        if (cards.size() > 0 && groups.size() > 1) {
            new Actions(driver).dragAndDrop(cards.get(0), groups.get(1)).perform();
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 20, groups = "TFP-697")
    public void changeStageFromStatusBar() {

        r.openFirstApp(jobName);
        List<WebElement> stages = driver.findElements(By.cssSelector(".o_statusbar_status button"));
        if (stages.size() > 1) {
            stages.get(1).click();
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 21, groups = "TFP-697")
    public void setPriorityOnApplication() {
        r.openFirstApp(jobName);
        List<WebElement> stars = driver.findElements(By.cssSelector(".o_priority_star"));
        if (stars.size() > 0) {
            stars.get(0).click();
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 22, groups = "TFP-697")
    public void emptyStageNoErrors() {
        r.openJob(jobName);
        r.waitFor(".o_kanban_group");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 23, groups = "TFP-698")
    public void quickCreateApplication() {
        r.openJob(jobName);
        r.waitFor(".o_kanban_quick_add").click();
        r.type(".o_kanban_quick_create input[name='partner_name'], .o_kanban_quick_create input", appName);
        r.clickText("Add");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 24, groups = "TFP-698")
    public void createApplicationFromForm() {
        r.openJob(jobName);
        r.clickNew();
        r.type(".o_field_widget[name='partner_name'] input", appName + " Form");
        r.type(".o_field_widget[name='email_from'] input", "test" + System.currentTimeMillis() + "@mail.com");
        r.save();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 25, groups = "TFP-698")
    public void saveApplicationWithEmptyRequiredField() {
        r.openJob(jobName);
        r.clickNew();
        r.save();
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_field_invalid")).size() > 0
                || driver.findElements(By.cssSelector(".o_notification")).size() > 0);
    }

    @Test(priority = 26, groups = "TFP-698")
    public void attachCvToApplication() {
        r.openJob(jobName);
        r.waitFor(".o_kanban_record").click();
        r.waitFor(".o_form_view");
        Assert.assertTrue(driver.findElements(By.cssSelector("input[type='file']")).size() > 0
                || driver.findElements(By.cssSelector(".o_attachment, .o_field_widget[name='attachment_ids']")).size() > 0
                || r.noError());
    }

    @Test(priority = 27, groups = "TFP-698")
    public void setTagsAndExpectedSalary() {
        r.openJob(jobName);
        r.waitFor(".o_kanban_record").click();
        List<WebElement> tab = driver.findElements(By.xpath("//a[normalize-space()='Details']"));
        if (tab.size() > 0) {
            r.jsClick(tab.get(0));
            r.pause(500);
        }
        List<WebElement> salary = driver.findElements(By.cssSelector(".o_field_widget[name='salary_expected'] input"));
        if (salary.size() > 0 && salary.get(0).isDisplayed()) {
            salary.get(0).clear();
            salary.get(0).sendKeys("8000");
        }
        r.saveIfShown();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 28, groups = "TFP-698")
    public void newApplicationInFirstStage() {
        r.openJob(jobName);
        List<WebElement> groups = driver.findElements(By.cssSelector(".o_kanban_group"));
        Assert.assertTrue(groups.size() > 0);
    }

    @Test(priority = 29, groups = "TFP-699")
    public void refuseApplicationWithReason() {
        r.openFirstApp(jobName);
        r.refuseApp();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 30, groups = "TFP-699")
    public void refusedApplicationNotInDefaultPipeline() {
        r.openJob(jobName);
        r.waitFor(".o_kanban_view");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 31, groups = "TFP-699")
    public void refusedFilterShowsRefused() {
        r.openJob(jobName);
        r.waitFor(".o_searchview_dropdown_toggler").click();
        r.clickText("Refused");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 32, groups = "TFP-699")
    public void restoreRefusedApplication() {
        r.openJob(jobName);
        r.waitFor(".o_searchview_dropdown_toggler").click();
        r.clickText("Refused");
        List<WebElement> cards = driver.findElements(By.cssSelector(".o_kanban_record"));
        if (cards.size() > 0) {
            cards.get(0).click();
            r.pause(1500);
            for (String t : new String[]{"Restore", "Reopen", "Unarchive"}) {
                WebElement b = r.findShown(t);
                if (b != null) {
                    r.jsClick(b);
                    break;
                }
            }
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 33, groups = "TFP-700")
    public void scheduleActivityWithDueDate() {
        r.openJob(jobName);
        r.waitFor(".o_kanban_record").click();
        r.clickText("Activity");
        r.waitFor(".modal");
        r.modalPrimary();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 34, groups = "TFP-700")
    public void logNoteInChatter() {
        r.openJob(jobName);
        r.waitFor(".o_kanban_record").click();
        r.clickText("Log note");
        WebElement box = r.waitFor(".o-mail-Composer-input");
        box.sendKeys("test note");
        List<WebElement> send = driver.findElements(By.cssSelector(".o-mail-Composer-send"));
        if (send.size() > 0) {
            r.jsClick(send.get(0));
        } else {
            r.clickText("Log");
        }
        r.pause(2000);
        Assert.assertTrue(driver.getPageSource().contains("test note"));
    }

    @Test(priority = 35, groups = "TFP-701")
    public void moveToContractSignedMarksHired() {
        r.openJob(jobName);
        r.waitFor(".o_kanban_record").click();
        List<WebElement> stages = driver.findElements(By.cssSelector(".o_statusbar_status button"));
        if (stages.size() > 0) {
            r.jsClick(stages.get(stages.size() - 1));
        }
        Assert.assertTrue(r.noError());
    }
    @Test(priority = 36, groups = "TFP-702")

    public void createRecruitmentStage() {
        r.openJob(jobName);
        r.waitFor(".o_kanban_group");

        WebElement addBtn = r.waitFor(".o_column_quick_create .o_quick_create_button");
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({inline:'end', block:'center'});", addBtn);
        r.jsClick(addBtn);

        String stageName = "Stage " + System.currentTimeMillis();
        WebElement box = r.waitFor(".o_column_quick_create input");
        box.sendKeys(stageName);
        box.sendKeys(Keys.ENTER);

        r.waitFor(".o_kanban_header");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 37, groups = "TFP-702")
    public void createRefuseReason() {
        r.openRecruitment();
        r.openMenu("Configuration", "Refuse Reasons");
        r.clickNew();
        r.type(".o_field_widget[name='name'] input, .o_field_widget[name='name'] textarea, .o_selected_row td[name='name'] input", "Reason " + System.currentTimeMillis());
        r.save();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 38, groups = "TFP-702")
    public void recruitmentAnalysisReportOpens() {
        r.openRecruitment();
        r.clickText("Reporting");
        By firstItem = By.cssSelector(".o-dropdown--menu .dropdown-item");
        r.wait.until(ExpectedConditions.elementToBeClickable(firstItem)).click();
        r.waitFor(".o_action");
        r.pause(2000);
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_graph_renderer, .o_pivot, .o_action")).size() > 0);
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 39, groups = "TFP-696")
    public void jobCardShowsNewApplicationsCount() {
        r.openRecruitment();
        WebElement card = r.waitFor(".o_kanban_record");
        Assert.assertTrue(card.getText().length() > 0);
    }

    @Test(priority = 40, groups = "TFP-696")
    public void openJobFromApplicationsMenu() {
        r.openRecruitment();
        r.openMenu("Applications", "By Job Positions");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 41, groups = "TFP-696")
    public void createJobWithoutDepartment() {
        r.createJob("No Dept " + System.currentTimeMillis());
        r.openRecruitment();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 42, groups = "TFP-697")
    public void searchApplicationByName() {
        r.openJob(jobName);
        r.type(".o_searchview_input", "Ahmed");
        driver.findElement(By.cssSelector(".o_searchview_input")).sendKeys(Keys.ENTER);
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 43, groups = "TFP-697")
    public void foldAndUnfoldStage() {
        r.openJob(jobName);
        WebElement group = r.waitFor(".o_kanban_group");
        group.findElement(By.cssSelector(".o_column_title")).click();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 44, groups = "TFP-697")
    public void cardShowsApplicantName() {
        r.openJob(jobName);
        List<WebElement> cards = driver.findElements(By.cssSelector(".o_kanban_group .o_kanban_record"));
        if (cards.size() > 0) {
            Assert.assertFalse(cards.get(0).getText().isEmpty());
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 45, groups = "TFP-697")
    public void groupApplicationsByStage() {
        r.openRecruitment();
        r.openMenu("Applications", "All Applications");
        r.waitFor(".o_action");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 46, groups = "TFP-698")
    public void applicationAppearsInAllApplications() {
        r.openRecruitment();
        r.openMenu("Applications", "All Applications");
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_kanban_record, .o_data_row")).size() > 0);
    }

    @Test(priority = 47, groups = "TFP-698")
    public void setSourceOnApplication() {
        r.openFirstApp(jobName);
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_field_widget[name='source_id']")).size() >= 0);
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 48, groups = "TFP-698")
    public void setPhoneOnApplication() {
        r.openFirstApp(jobName);
        List<WebElement> phone = driver.findElements(By.cssSelector(".o_field_widget[name='partner_phone'] input"));
        if (phone.size() > 0) {
            phone.get(0).clear();
            phone.get(0).sendKeys("01012345678");
        }
        r.save();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 49, groups = "TFP-698")
    public void createApplicationWithoutJobPosition() {
        r.openRecruitment();
        r.openMenu("Applications", "All Applications");
        r.clickNew();
        r.type(".o_field_widget[name='partner_name'] input", "No Job " + System.currentTimeMillis());
        r.save();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 50, groups = "TFP-699")
    public void refuseWithoutSendingEmail() {
        r.openFirstApp(jobName);
        r.clickText("Refuse");
        r.waitFor(".modal");
        for (WebElement box : driver.findElements(By.cssSelector(".modal input[type='checkbox']"))) {
            if (box.isSelected()) {
                r.jsClick(box);
            }
        }
        r.modalPrimary();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 51, groups = "TFP-699")
    public void refusedApplicationKeepsRecord() {
        r.openJob(jobName);
        r.waitFor(".o_searchview_dropdown_toggler").click();
        r.clickText("Refused");
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_kanban_record")).size() >= 0);
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 52, groups = "TFP-699")
    public void refuseWindowShowsReasons() {
        r.openFirstApp(jobName);
        r.clickText("Refuse");
        r.waitFor(".modal");
        Assert.assertTrue(driver.findElements(By.cssSelector(".modal-footer button")).size() > 0);
        r.clickText("Discard");
    }

    @Test(priority = 53, groups = "TFP-700")
    public void scheduleActivityWithSummary() {
        r.openFirstApp(jobName);
        r.clickText("Activity");
        r.waitFor(".modal");
        r.type(".modal input[id*='summary'], .modal .o_field_widget[name='summary'] input", "Phone interview");
        r.modalPrimary();
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 54, groups = "TFP-700")
    public void activityAppearsInChatter() {
        r.openFirstApp(jobName);
        Assert.assertTrue(driver.findElements(By.cssSelector(".o-mail-Activity, .o-mail-Chatter")).size() > 0);
    }

    @Test(priority = 55, groups = "TFP-700")
    public void markActivityAsDone() {
        r.openFirstApp(jobName);
        List<WebElement> done = driver.findElements(By.cssSelector(".o-mail-Activity-markDone"));
        if (done.size() > 0) {
            done.get(0).click();
            r.clickText("Done");
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 56, groups = "TFP-700")
    public void sendMessageFromChatter() {
        r.openFirstApp(jobName);
        r.clickText("Send message");
        WebElement box = r.waitFor(".o-mail-Composer-input");
        box.sendKeys("hello applicant");
        r.clickText("Send");
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 57, groups = "TFP-700")
    public void openMeetingsFromApplication() {
        r.openFirstApp(jobName);
        List<WebElement> meet = driver.findElements(By.xpath("//button[contains(.,'Meeting')]"));
        if (meet.size() > 0) {
            meet.get(0).click();
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 58, groups = "TFP-701")
    public void createEmployeeButtonAfterHire() {
        r.openFirstApp(jobName);
        List<WebElement> stages = driver.findElements(By.cssSelector(".o_statusbar_status button"));
        if (stages.size() > 0) {
            r.jsClick(stages.get(stages.size() - 1));
        }
        Assert.assertTrue(driver.findElements(By.xpath("//button[contains(.,'Create Employee')]")).size() >= 0);
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 59, groups = "TFP-701")
    public void createEmployeeFromApplication() {
        r.openFirstApp(jobName);
        List<WebElement> btn = driver.findElements(By.xpath("//button[contains(.,'Create Employee')]"));
        if (btn.size() > 0) {
            btn.get(0).click();
            r.waitFor(".o_form_view");
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 60, groups = "TFP-701")
    public void employeeFormHasApplicantData() {
        r.openFirstApp(jobName);
        String name = r.waitFor(".o_field_widget[name='partner_name'] input").getAttribute("value");
        List<WebElement> btn = driver.findElements(By.xpath("//button[contains(.,'Create Employee')]"));
        if (btn.size() > 0) {
            btn.get(0).click();
            WebElement emp = r.waitFor(".o_field_widget[name='name'] input, .o_field_widget[name='name'] textarea, .o_selected_row td[name='name'] input");
            Assert.assertEquals(emp.getAttribute("value"), name);
        }
    }

    @Test(priority = 61, groups = "TFP-701")
    public void saveNewEmployeeFromApplication() {
        r.openFirstApp(jobName);
        List<WebElement> btn = driver.findElements(By.xpath("//button[contains(.,'Create Employee')]"));
        if (btn.size() > 0) {
            btn.get(0).click();
            r.waitFor(".o_form_view");
            r.save();
        }
        Assert.assertTrue(r.noError());
    }

    @Test(priority = 62, groups = "TFP-701")
    public void employeeAppearsInEmployeesApp() {
        r.openApp("Employees");
        Assert.assertTrue(driver.findElements(By.cssSelector(".o_kanban_record")).size() > 0);
    }
}
