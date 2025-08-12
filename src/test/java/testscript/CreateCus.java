package testscript;

import base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.*;
import page.CustomerPage;
import page.GroupPage;
import page.LoginPageandHome;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class CreateCus extends BaseTest {
    LoginPageandHome loginPage;
    GroupPage groupPage;
    CustomerPage customerPage;

    @BeforeMethod
    @Parameters({"username", "password"})
    public void setUplogin1(@Optional("qc.phucdn7") String username,@Optional("1") String password) {
        loginPage = new LoginPageandHome(getDriver());
        groupPage = new GroupPage(getDriver());
        customerPage = new CustomerPage(getDriver());
        loginPage.login(username, password);
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.urlContains("https://portal-sop-uat.fpt.vn/trang-chu"));

    }

    @Test(priority = 1, dataProvider = "customerData", dataProviderClass = provider.CustomerData.class)
    public void createNewCustomerSuccessfully(int year, int month, int day, String gender, String group, String Note) throws InterruptedException, IOException {
        loginPage.clickIconCustomer();
        loginPage.clickcustomer();
        customerPage.clickCreateCus();
        String Name = customerPage.getName();
        customerPage.getPhone();
        customerPage.enterMail();
        customerPage.openDate();
        customerPage.selectDate(year,month,day);
        customerPage.selectGender(gender);
        customerPage.selectGroup(group);
        customerPage.enterNote(Note);
        customerPage.clickSave();
        customerPage.checkNoti();
        getDriver().navigate().refresh();
        Assert.assertTrue(customerPage.checkName(Name));

    }
    @Test(priority = 2)
    public void searchPhone() throws InterruptedException {
        loginPage.clickIconCustomer();
        loginPage.clickcustomer();
        Assert.assertTrue(customerPage.checkSearch("0976"));
    }

    @Test(priority = 3)
    public void createGroup() throws InterruptedException, IOException {
        loginPage.clickIconCustomer();
        loginPage.clickgroup();
        groupPage.clickCreateGroup();
        String a = groupPage.setInputGroupName();
        groupPage.setDescribe();
        groupPage.clickRandomColorGroup();
        groupPage.clickConfirmCreateGroup();
        String b= groupPage.notification();
        getDriver().navigate().refresh();
        Assert.assertEquals(b, "Thêm nhóm thành công");
        Assert.assertEquals(groupPage.getResultGroupName(), a);
    }

    @Test(priority = 4)
    public void deleteGroup() throws InterruptedException, IOException {
        loginPage.clickIconCustomer();
        loginPage.clickgroup();
        groupPage.deleteGroup();
    }
}
