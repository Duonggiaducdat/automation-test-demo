package page;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage extends BasePage {
    private By iconCustomer = By.xpath("//span[@title='Quản lý khách hàng']");
    private By group = By.xpath("//li[@title='Nhóm']");
    private By customer = By.xpath("//li[@title='Khách hàng của tôi']");
    private By btnAdmin = By.id("switch");
    private By menuSystemConfig = By.xpath("//li[@title='Cấu hình hệ thống']");
    private By btnNotification = By.xpath("//span[text()='Quản lý thông báo']");
    private By btnAddNoti = By.xpath("//span[text()='Thêm thông báo']");
    private By btnBell = By.xpath("//span[@class='ant-badge']");
    private By btnClose = By.xpath("//button[@aria-label='Close']");
    private By lblTitlePopup = By.xpath("//div[@class='title___Lrw8U']");
    private By lblcontentPopup = By.xpath("//div[@class='editor_inner___3lMZ4']");
    private By popup = By.xpath("//div[@class='ant-modal-body']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickIconCustomer() {
        clickElement(iconCustomer);
    }

    public boolean checkHidePopup() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(popup));
        if (getElements(popup).isEmpty()) {
            return true;
        }
        return false;
    }

    public String getTitlePopup() {
        return getElement(lblTitlePopup).getText();
    }

    public String getcontentPopup() {
        return getElement(lblcontentPopup).getText();
    }

    public void clickClose() {
        clickElement(btnClose);
    }

    public void clickNoti(String title) {
        By locator = By.xpath(String.format("//p[text()='%s']", title));
        clickElement(locator);
    }

    public void clickBell() {
        clickElement(btnBell);
    }

    public void clickGroup() {
        clickElement(group);

    }

    public void clickCustomer() {
        clickElement(customer);
    }

    public void clickMenuAdmin() {
        clickElement(btnAdmin);
    }

    public void clickSystemConfig() {
        clickElement(menuSystemConfig);
    }

    public void clickNotification() {
        clickElement(btnNotification);
    }
}
