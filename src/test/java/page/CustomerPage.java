package page;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

public class CustomerPage {
    WebDriver driver;

    Actions actions;
    WebDriverWait wait;
    By btnCreateCus = By.xpath("//span[text()='Thêm khách hàng']");
    By txtName = By.xpath("//input[@id='name']");
    By txtPhone = By.xpath("//input[@id='phone.0']");
    By txtMail = By.xpath("//input[@id='email']");
    By date = By.xpath("//div[@class='ant-picker']");
    By gender = By.xpath("//span[@title='Khác']");
    By ddlGroup = By.xpath("//span[@class='ant-select-selection-placeholder' and text()='Nhóm']");
    By txtNote = By.xpath("//textarea[@placeholder='Ghi chú']");
    By txtSearch =By.xpath("//input[@id='rc_select_0']");
    By btnSearch = By.xpath("//span[text()='Tìm kiếm']");
    public boolean checkSearch(String phone){
        wait.until(ExpectedConditions.presenceOfElementLocated(txtSearch)).sendKeys(phone);
        wait.until(ExpectedConditions.presenceOfElementLocated(btnSearch)).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table")));
        List<WebElement> phoneCells = driver.findElements(
                By.xpath(String.format("//span[contains(text(),'%s')]", phone))
        );

        return !phoneCells.isEmpty();
    }
    public boolean checkName(String nameInTable){
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//table")));
        List<WebElement> customerCells = driver.findElements(
                By.xpath(String.format("//td[text()='%s']", nameInTable))
        );
        return !customerCells.isEmpty();
    }
    public void checkNoti(){
        WebElement notification = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='ant-notification-notice-message']")));
        String notificationMessage = notification.getText();
        Assert.assertEquals(notificationMessage,"Tạo khách hàng thành công!");
    }
    public void clickSave(){
        WebElement buttonSaveInfo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Lưu thông tin']")));
        buttonSaveInfo.click();

        WebElement buttonConfirmSave = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Xác nhận']")));
        buttonConfirmSave.click();
    }
    public void enterNote(String note){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",driver.findElement(txtNote));
        wait.until(ExpectedConditions.presenceOfElementLocated(txtNote)).sendKeys(note);
    }
    public  void  selectGroup(String group) {
        WebElement element =driver.findElement(ddlGroup);
        actions.moveToElement(element).click().perform();
        WebElement dropdownGroupList = driver.findElement(By.xpath("//div[@id='group_list']//following::div[@class='rc-virtual-list-holder']"));
        for (int i = 0; i < 10; i++) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> groupOptions = driver.findElements(By.xpath(String.format("//div[@label='%s']",group)));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            if (!groupOptions.isEmpty()) {
                actions.moveToElement(groupOptions.get(0)).click().perform();
                break;
            } else {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop= arguments[0].scrollTop + 200;", dropdownGroupList);
            }
        }
    }

    public void selectGender(String option){
        wait.until(ExpectedConditions.presenceOfElementLocated(gender)).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(String.format("//div[@title='%s']",option)))).click();
    }
    public void selectDate(int year, int month, int day) {
        driver.findElement(By.xpath("//button[@class='ant-picker-year-btn']")).click();
        for (int i = 0; i <= 20; i++) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> yearOptions = driver.findElements(By.xpath(String.format("//td[@title='%d']", year)));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            if (!yearOptions.isEmpty()) {
                yearOptions.get(0).click();
                break;
            } else {
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='ant-picker-header-super-prev-btn']"))).click();
            }
        }

        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(String.format("//div[text()='Tháng %d']",month)))).click();

        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(String.format("//div[text()='%d']",day)))).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='OK']"))).click();
    }
    public void openDate(){
        wait.until(ExpectedConditions.presenceOfElementLocated(date)).click();
    }

    public void enterMail(){
        wait.until(ExpectedConditions.presenceOfElementLocated(txtMail)).sendKeys("fpt@mail.com");
    }
    public String getName(){
        WebElement inputName = wait.until(ExpectedConditions.presenceOfElementLocated(txtName));
        inputName.sendKeys("Duong Gia Duc Dat " + UUID.randomUUID().toString().substring(0, 4));
        return inputName.getAttribute("value");
    }
    public String getPhone(){
        WebElement inputPhoneNumber = wait.until(ExpectedConditions.presenceOfElementLocated(txtPhone));
        inputPhoneNumber.sendKeys("09" + String.format("%08d", new Random().nextInt(90000000)));
        return inputPhoneNumber.getAttribute("value");
    }
    public void clickCreateCus (){
        wait.until(ExpectedConditions.presenceOfElementLocated(btnCreateCus)).click();
    }

    public CustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        this.actions = new Actions(driver);

    }

}
