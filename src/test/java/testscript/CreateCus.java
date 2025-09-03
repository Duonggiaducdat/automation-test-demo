package testscript;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import page.CustomerPage;
import page.GroupPage;
import page.HomePage;
import page.LoginPage;

import java.io.IOException;
import java.time.Duration;

public class CreateCus extends BaseTest {
    LoginPage loginPage;
    GroupPage groupPage;
    CustomerPage customerPage;
    HomePage homePage;

    @BeforeMethod
    @Parameters({"username", "password"})
    public void setUplogin(@Optional("qc.kietht5") String username, @Optional("1") String password) {
        loginPage = new LoginPage(getDriver());
        groupPage = new GroupPage(getDriver());
        customerPage = new CustomerPage(getDriver());
        homePage = new HomePage(getDriver());
        loginPage.login(username, password);
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.urlContains("https://portal-sop-uat.fpt.vn/trang-chu"));

    }

    @Test(priority = 1, dataProvider = "customerData", dataProviderClass = provider.CustomerData.class)
    public void createNewCustomerSuccessfully(int year, int month, int day, String gender, String group, String Note) throws InterruptedException {
        homePage.clickIconCustomer();
        homePage.clickCustomer();
        customerPage.clickCreateCus();
        String Name = customerPage.getName();
        customerPage.getPhone();
        customerPage.enterMail();
        customerPage.openDate();
        customerPage.selectDate(year, month, day);
        customerPage.selectGender(gender);
        customerPage.selectGroup(group);
        customerPage.enterNote(Note);
        customerPage.clickSave();
        Assert.assertEquals(customerPage.checkNoti(), "Tạo khách hàng thành công!");
        Assert.assertTrue(customerPage.checkName(Name));

    }

    @Test(priority = 2, dataProvider = "phoneData", dataProviderClass = provider.CustomerData.class)
    public void searchPhone(String phone) {
        homePage.clickIconCustomer();
        homePage.clickCustomer();
        Assert.assertTrue(customerPage.checkSearch(phone), "Không tìm thấy số điện thoại");
    }

    @Test(priority = 3)
    public void createGroup() throws InterruptedException {
        homePage.clickIconCustomer();
        homePage.clickGroup();
        groupPage.clickCreateGroup();
        String a = groupPage.setInputGroupName();
        groupPage.setDescribe();
        groupPage.clickRandomColorGroup();
        groupPage.clickConfirmCreateGroup();
        String b = groupPage.getTextNotification();
        getDriver().navigate().refresh();
        Assert.assertEquals(b, "Thêm nhóm thành công");
        Assert.assertTrue(groupPage.checkNameGroup(a));
    }

    @Test(priority = 4)
    public void deleteGroup() throws InterruptedException {
        homePage.clickIconCustomer();
        homePage.clickGroup();
        groupPage.deleteGroup("Group");
    }
}
