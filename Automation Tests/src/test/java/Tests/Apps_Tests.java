package Tests;

import base.BaseTest;
import pages.Apps;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class Apps_Tests extends BaseTest {
    private Apps appsStore;

    @BeforeMethod
    public void setUp() {
        startBrowser();
        driver.manage().window().maximize();
        appsStore = new Apps(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    private void checkCard(String appName) {
        List<String> problems = appsStore.checkCard(appName);
        Assert.assertTrue(problems.isEmpty(), appName + ": " + problems);
    }

    @Test(priority = 1)
    public void sales() {
        checkCard("Sales");
    }

    @Test(priority = 2)
    public void restaurant() {
        checkCard("Restaurant");
    }
    @Test(priority = 3)
    public void invoicing() {
        checkCard("Invoicing");
    }

    @Test(priority = 4)
    public void crm() {
        checkCard("CRM");
    }

    @Test(priority = 5)
    public void website() {
        checkCard("Website");
    }

    @Test(priority = 6)
    public void inventory() {
        checkCard("Inventory");
    }

    @Test(priority = 7)
    public void accounting() {
        checkCard("Accounting");
    }

    @Test(priority = 8)
    public void equity() {
        checkCard("Equity");
    }

    @Test(priority = 9)
    public void purchase() {
        checkCard("Purchase");
    }

    @Test(priority = 10)
    public void pointOfSale() {
        checkCard("Point of Sale");
    }

    @Test(priority = 11)
    public void project() {
        checkCard("Project");
    }

    @Test(priority = 12)
    public void eCommerce() {
        checkCard("eCommerce");
    }

    @Test(priority = 13)
    public void manufacturing() {
        checkCard("Manufacturing");
    }

    @Test(priority = 14)
    public void emailMarketing() {
        checkCard("Email Marketing");
    }

    @Test(priority = 15)
    public void timesheets() {
        checkCard("Timesheets");
    }

    @Test(priority = 16)
    public void expenses() {
        checkCard("Expenses");
    }

    @Test(priority = 17)
    public void studio() {
        checkCard("Studio");
    }

    @Test(priority = 18)
    public void documents() {
        checkCard("Documents");
    }

    @Test(priority = 19)
    public void timeOff() {
        checkCard("Time Off");
    }

    @Test(priority = 20)
    public void recruitment() {
        checkCard("Recruitment");
    }

    @Test(priority = 21)
    public void employees() {
        checkCard("Employees");
    }

    @Test(priority = 22)
    public void ai() {
        checkCard("AI");
    }

    @Test(priority = 23)
    public void dataRecycle() {
        checkCard("Data Recycle");
    }

    @Test(priority = 24)
    public void databases() {
        checkCard("Databases");
    }

    @Test(priority = 25)
    public void dhlExpressShipping() {
        checkCard("DHL Express Shipping");
    }

    @Test(priority = 26)
    public void enviaShipping() {
        checkCard("Envia Shipping");
    }

    @Test(priority = 27)
    public void fedexShipping() {
        checkCard("Fedex Shipping");
    }

    @Test(priority = 28)
    public void shipStationShipping() {
        checkCard("ShipStation Shipping");
    }

    @Test(priority = 29)
    public void starshipitShipping() {
        checkCard("Starshipit Shipping");
    }

    @Test(priority = 30)
    public void upsShipping() {
        checkCard("UPS Shipping");
    }

    @Test(priority = 31)
    public void esg() {
        checkCard("ESG");
    }

    @Test(priority = 32)
    public void frontdesk() {
        checkCard("Frontdesk");
    }

    @Test(priority = 33)
    public void knowledge() {
        checkCard("Knowledge");
    }

    @Test(priority = 34)
    public void maintenance() {
        checkCard("Maintenance");
    }

    @Test(priority = 35)
    public void marketingCard() {
        checkCard("Marketing Card");
    }

    @Test(priority = 36)
    public void oboxOdooIoTManagement() {
        checkCard("Obox - Odoo IoT management");
    }

    @Test(priority = 37)
    public void fieldService() {
        checkCard("Field Service");
    }

    @Test(priority = 38)
    public void meetingRooms() {
        checkCard("Meeting Rooms");
    }

    @Test(priority = 39)
    public void lazadaConnector() {
        checkCard("Lazada Connector");
    }

    @Test(priority = 40)
    public void whatsAppMessaging() {
        checkCard("WhatsApp Messaging");
    }

    @Test(priority = 41)
    public void sign() {
        checkCard("Sign");
    }

    @Test(priority = 42)
    public void helpdesk() {
        checkCard("Helpdesk");
    }

    @Test(priority = 43)
    public void subscriptions() {
        checkCard("Subscriptions");
    }

    @Test(priority = 44)
    public void quality() {
        checkCard("Quality");
    }

    @Test(priority = 45)
    public void eLearning() {
        checkCard("eLearning");
    }

    @Test(priority = 46)
    public void planning() {
        checkCard("Planning");
    }

    @Test(priority = 47)
    public void events() {
        checkCard("Events");
    }

    @Test(priority = 48)
    public void discuss() {
        checkCard("Discuss");
    }

    @Test(priority = 49)
    public void contacts() {
        checkCard("Contacts");
    }

    @Test(priority = 50)
    public void productLifecycleManagementPlm() {
        checkCard("Product Lifecycle Management (PLM)");
    }

    @Test(priority = 51)
    public void rental() {
        checkCard("Rental");
    }

    @Test(priority = 52)
    public void calendar() {
        checkCard("Calendar");
    }

    @Test(priority = 53)
    public void socialMarketing() {
        checkCard("Social Marketing");
    }

    @Test(priority = 54)
    public void appraisals() {
        checkCard("Appraisals");
    }

    @Test(priority = 55)
    public void fleet() {
        checkCard("Fleet");
    }

    @Test(priority = 56)
    public void approvals() {
        checkCard("Approvals");
    }

    @Test(priority = 57)
    public void marketingAutomation() {
        checkCard("Marketing Automation");
    }

    @Test(priority = 58)
    public void liveChat() {
        checkCard("Live Chat");
    }

    @Test(priority = 59)
    public void appointments() {
        checkCard("Appointments");
    }

    @Test(priority = 60)
    public void surveys() {
        checkCard("Surveys");
    }

    @Test(priority = 61)
    public void repairs() {
        checkCard("Repairs");
    }

    @Test(priority = 62)
    public void employeeReferral() {
        checkCard("Employee Referral");
    }

    @Test(priority = 63)
    public void attendances() {
        checkCard("Attendances");
    }

    @Test(priority = 64)
    public void smsMarketing() {
        checkCard("SMS Marketing");
    }

    @Test(priority = 65)
    public void internetOfThings() {
        checkCard("Internet of Things");
    }

    @Test(priority = 66)
    public void barcode() {
        checkCard("Barcode");
    }

    @Test(priority = 67)
    public void toDo() {
        checkCard("To-Do");
    }

    @Test(priority = 68)
    public void skillsManagement() {
        checkCard("Skills Management");
    }

    @Test(priority = 69)
    public void phone() {
        checkCard("Phone");
    }

    @Test(priority = 70)
    public void payroll() {
        checkCard("Payroll");
    }

    @Test(priority = 71)
    public void lunch() {
        checkCard("Lunch");
    }

    @Test(priority = 72)
    public void unitedStatesPostalServiceUspsShipping() {
        checkCard("United States Postal Service (USPS) Shipping");
    }

    @Test(priority = 73)
    public void onlineJobs() {
        checkCard("Online Jobs");
    }

    @Test(priority = 74)
    public void easypostShipping() {
        checkCard("Easypost Shipping");
    }

    @Test(priority = 75)
    public void sendcloudShipping() {
        checkCard("Sendcloud Shipping");
    }

    @Test(priority = 76)
    public void shiprocketShipping() {
        checkCard("Shiprocket Shipping");
    }

    @Test(priority = 77)
    public void amazonConnector() {
        checkCard("Amazon Connector");
    }

    @Test(priority = 78)
    public void shopeeConnector() {
        checkCard("Shopee Connector");
    }

    @Test(priority = 79)
    public void tikTokShopConnector() {
        checkCard("TikTok Shop Connector");
    }

    @Test(priority = 80)
    public void bpostShipping() {
        checkCard("bpost Shipping");
    }
}
