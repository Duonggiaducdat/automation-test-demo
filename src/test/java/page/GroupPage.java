package page;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class GroupPage extends BasePage {

    private By chatbox = By.xpath("//iframe[@src='https://hrai-dev.fstats.ai/ai-agent/sdk/bubble']/parent::div/parent::div");
    private By createGroup = By.id("btn__add___3hQBn");
    private By inputGroupName = By.id("modal_name");
    private By describe = By.id("modal_description");
    private By colorGroup = By.xpath("//tr[@class='ant-table-measure-row']//following::input[@type='radio']");
    private By confirmCreateGroup = By.xpath("//span[text()='Tạo nhóm']//parent::button[@type='submit']");
    private By notification = By.xpath("//div[@class='ant-notification-notice-message']");
    private By resultGroupName = By.xpath("//tr[@class='ant-table-measure-row']//following::span[@class='dotdotdot___x8NrQ'][1]");
    private By table = By.xpath("//table");
    private By checkBoxs = By.xpath("//thead/tr//input[@type='checkbox']");
    private By checkBox = By.xpath("//input[@type='checkbox']");
    private By btxDelete = By.xpath("//span[text()='Đã chọn: ']//following-sibling::button//span[text()='Xóa']");
    private By confirmDelete = By.xpath("//h2[text()='Bạn có chắc chắn xoá các nhóm đã chọn?']//parent::div//following::span[text()='Xóa']");
    private By noti = By.xpath("//div[@class='ant-notification-notice-message']");
    private By nextPage = By.xpath("//li[@title = 'Next Page']/button");

    public GroupPage(WebDriver driver) {
        super(driver);
    }

    public String getTextNotification() {
        return getText(notification);
    }

    public void clickConfirmCreateGroup() {
        clickElement(confirmCreateGroup);
    }

    public void clickRandomColorGroup() {
        List<WebElement> radioButtons = driver.findElements(colorGroup);
        if (radioButtons.size() == 0) {
            System.out.println("Lấy sai locator rồi");
        }
        int randomIndex = new Random().nextInt(radioButtons.size());
        radioButtons.get(randomIndex).click();
    }

    public void setDescribe() {
        sendKeysElement(describe, "Đây là mô tả");
    }

    public String setInputGroupName() {
        String groupName = "Group" + UUID.randomUUID().toString().substring(0, 4);
        sendKeysElement(inputGroupName, groupName);
        return groupName;
    }

    public boolean checkNameGroup(String nameInTable) {
        waitForPageLoad();
        moveToCenter(chatbox);
        while (true) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> groupCells = driver.findElements(By.xpath(String.format("//a[text()='%s']", nameInTable)));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            if (!groupCells.isEmpty()) {
                return true;
            }
            if (getElement(nextPage).isEnabled()) {
                clickElement(nextPage);
            } else {
                break;
            }
        }
        return false;
    }

    public void clickCreateGroup() {
        clickElement(createGroup);
    }

    public void deleteGroup(String name) throws InterruptedException {
        moveToCenter(chatbox);
        boolean found = true;
        while (found) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> elements = driver.findElements(By.xpath(String.format("//a[contains(text(),'%s')]", name)));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
            if (!elements.isEmpty()) {
                for (WebElement group : elements) {
                    WebElement checkBoxGroup = group.findElement(By.xpath("./ancestor::tr//input[@type='checkbox']"));
                    checkBoxGroup.click();
                }
                clickElement(btxDelete);
                clickElement(confirmDelete);
                driver.navigate().refresh();
                waitForPageLoad();
                moveToCenter(chatbox);
            }
            if (getElement(nextPage).isEnabled()) {
                clickElement(nextPage);
            } else {
                System.out.println("Khong con de xoa");
                found = false;
            }
        }
    }

}
