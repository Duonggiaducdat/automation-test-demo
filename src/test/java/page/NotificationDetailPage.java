package page;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class NotificationDetailPage extends BasePage {

    public NotificationDetailPage(WebDriver driver) {
        super(driver);
    }

    private By lblStatus = By.xpath("//div[text()='Trạng thái']");
    private By valueStatus = By.xpath("//div[@class='text___2bAVv']");
    private By valueNotiType = By.xpath("//div[text()='Loại thông báo']//parent::div/div[@class='value___3d5PV']");
    private By valueTitle = By.xpath("//div[text()='Tiêu đề']//parent::div/div[@class='value___3d5PV']");
    private By valueContent = By.xpath("//div[text()='Nội dung']//parent::div/div[@class='value___3d5PV']");
    private By lblButton = By.xpath("//div[text()='Nút']");
    private By lblnavigation = By.xpath("//div[text()='Điều hướng']");
    private By lblNotilist = By.xpath("//div[text()='Danh sách nhận thông báo']");
    private By valueCreateDate = By.xpath("//div[text()='Ngày tạo']//parent::div/div[@class='value___3d5PV']");
    private By valueCreator = By.xpath("//div[text()='Người tạo']//parent::div/div[@class='value___3d5PV']");
    private By lblEditDate = By.xpath("//div[text()='Ngày sửa']");
    private By lblFixer = By.xpath("//div[text()='Người sửa']");
    private By valueSendDate = By.xpath("//div[text()='Ngày gửi']//parent::div/div[@class='value___3d5PV']");
    private By srcImage = By.xpath("//div[@class='media___15MIe']//img");


    public String getValueStatus() {
        return getElement(valueStatus).getText();
    }

    public boolean checkSrcImageInDetail() {
        if (getElements(srcImage).isEmpty()) {
            return false;
        }
        return true;
    }

    public String getValueContent() {
        return getElement(valueContent).getText();
    }

    public String getValueNotiType() {
        return getElement(valueNotiType).getText();
    }

    public String getValueSendDate() {
        return getElement(valueSendDate).getText();
    }

    public String getValueTitle() {
        return getElement(valueTitle).getText();
    }

    public String getValueCreator() {
        return getElement(valueCreator).getText();
    }

    public String getValueCreateDate() {
        return getElement(valueCreateDate).getText();
    }
}
