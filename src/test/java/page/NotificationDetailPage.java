package page;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NotificationDetailPage extends BasePage {

    public NotificationDetailPage(WebDriver driver) {
        super(driver);
    }

    private By lblStatus = By.xpath("//div[text()='Trạng thái']");
    private By valueStatus = By.xpath("//div[contains(@class,'text')]");
    private By valueNotiType = By.xpath("//div[text()='Loại thông báo']//following-sibling::div[contains(@class,'value')]");
    private By valueTitle = By.xpath("//div[text()='Tiêu đề']//following-sibling::div[contains(@class,'value')]");
    private By valueContent = By.xpath("//div[text()='Nội dung']//following-sibling::div[contains(@class,'value')]");
    private By valueButton = By.xpath("//div[text()='Nút']//following-sibling::div[contains(@class,'value')]");
    private By lblnavigation = By.xpath("//div[text()='Điều hướng']");
    private By lblNotilist = By.xpath("//div[text()='Danh sách nhận thông báo']");
    private By mediaInPreview = By.xpath("//div[contains(@class,'media')]//img");
    private By valueCreateDate = By.xpath("//div[text()='Ngày tạo']//following-sibling::div[contains(@class,'value')]");
    private By valueCreator = By.xpath("//div[text()='Người tạo']//following-sibling::div[contains(@class,'value')]");
    private By lblEditDate = By.xpath("//div[text()='Ngày sửa']");
    private By lblFixer = By.xpath("//div[text()='Người sửa']");
    private By valueSendDate = By.xpath("//div[text()='Ngày gửi']//following-sibling::div[contains(@class,'value')]");


    public String getValueStatus() {
        return getText(valueStatus);
    }

    public String getValueButton() {
        return getText(valueButton);
    }

    public String getValueNotiType() {
        return getText(valueNotiType);
    }

    public String getValueSendDate() {
        return getText(valueSendDate);
    }

    public String getValueTitle() {
        return getText(valueTitle);
    }

    public String getValueContent() {
        String text = getText(valueContent);
        String cleanText = text.replaceAll("(^“|”$)", "");
        return cleanText;
    }

    public String getValueCreator() {
        return getText(valueCreator);
    }

    public String getValueCreateDate() {
        return getText(valueCreateDate);
    }

    public boolean imageInPreview() {
        if (waitForAllElementsPresent(mediaInPreview).isEmpty()) {
            return false;
        }
        return true;
    }
}
