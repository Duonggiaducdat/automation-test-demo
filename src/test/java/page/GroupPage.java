package page;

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

public class GroupPage {
    WebDriverWait wait;
    Actions actions;
    WebDriver driver;
    private By createGroup = By.id("btn__add___3hQBn");
    private By inputGroupName = By.id("modal_name");
    private By describe = By.id("modal_description");
    private  By colorGroup =By.xpath("//tr[@class='ant-table-measure-row']//following::input[@type='radio']");
    private By confirmCreateGroup =By.xpath("//span[text()='Tạo nhóm']//parent::button[@type='submit']");
    private By notification = By.xpath("//div[@class='ant-notification-notice-message']");
    private By resultGroupName = By.xpath("//tr[@class='ant-table-measure-row']//following::span[@class='dotdotdot___x8NrQ'][1]");
    public String notification(){
        WebElement noti = wait.until(ExpectedConditions.visibilityOfElementLocated(notification));
        return noti.getText();
    }
    public void clickConfirmCreateGroup(){
        wait.until(ExpectedConditions.presenceOfElementLocated(confirmCreateGroup)).click();
    }
    public void clickRandomColorGroup(){
        List < WebElement> radioButtons = driver.findElements(colorGroup);
        if(radioButtons.size()== 0){
            System.out.println("Lấy sai locator rồi");
        }
        int randomIndex = new Random().nextInt(radioButtons.size());
        radioButtons.get(randomIndex).click();
    }
    public void setDescribe(){
        wait.until(ExpectedConditions.presenceOfElementLocated(describe)).sendKeys("Đây là mô tả");
    }
    public String setInputGroupName(){
        String groupName = "Group" + UUID.randomUUID().toString().substring(0,4);
        wait.until(ExpectedConditions.presenceOfElementLocated(inputGroupName)).sendKeys(groupName);
        return groupName;
    }
    public boolean checkNameGroup(String nameInTable){
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//table")));
        List<WebElement> groupCells = driver.findElements(
                By.xpath(String.format("//a[text()='%s']", nameInTable))
        );
        return !groupCells.isEmpty();
    }
    public void clickCreateGroup(){
        wait.until(ExpectedConditions.presenceOfElementLocated(createGroup)).click();
    }

    public GroupPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
    }
    public void deleteGroup() throws InterruptedException {
        List<WebElement> paginationOption = driver.findElements(By.xpath("//li[@title='3']"));
        if (!paginationOption.isEmpty()) {
            for (int i = 0; i < 10; i++) {
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
                List<WebElement> groupToDelete = driver.findElements(By.xpath("//a[text()='datdgd']"));
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                if (!groupToDelete.isEmpty()) {
                    break;
                } else {
                    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//thead/tr//input[@type='checkbox']"))).click();
                    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Đã chọn: ']//following-sibling::button//span[text()='Xóa']"))).click();
                    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h2[text()='Bạn có chắc chắn xoá các nhóm đã chọn?']//parent::div//following::span[text()='Xóa']"))).click();
                    String kq = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='ant-notification-notice-message']"))).getText();
                    Assert.assertEquals(kq,"Xóa nhóm thành công");
                    Thread.sleep(1000);
                }
            }
        } else {
            System.out.println("Không nhiều group, không cần xoá");
        }
    }

}
