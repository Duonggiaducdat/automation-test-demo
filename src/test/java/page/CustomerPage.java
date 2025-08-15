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
    private By btnCreateCus = By.xpath("//span[text()='Thêm khách hàng']");
    private By txtName = By.xpath("//input[@id='name']");
    private By txtPhone = By.xpath("//input[@id='phone.0']");
    private By txtMail = By.xpath("//input[@id='email']");
    private By date = By.xpath("//div[@class='ant-picker']");
    private By gender = By.xpath("//span[@title='Khác']");
    private By ddlGroup = By.xpath("//span[@class='ant-select-selection-placeholder' and text()='Nhóm']");
    private By txtNote = By.xpath("//textarea[@placeholder='Ghi chú']");
    private By txtSearch =By.xpath("//input[@id='rc_select_0']");
    private By btnSearch = By.xpath("//span[text()='Tìm kiếm']");
    private By table = By.xpath("//table");
    private By notiCus = By.xpath("//div[@class='ant-notification-notice-message']");
    private By btnSaveInfo =By.xpath("//span[text()='Lưu thông tin']");
    private By btnConfirmSave = By.xpath("//span[text()='Xác nhận']");
    private By dropdownGroupList = By.xpath("//div[@id='group_list']//following::div[@class='rc-virtual-list-holder']");
    private By calendar = By.xpath("//button[@class='ant-picker-year-btn']");
    private By backYear= By.xpath("//button[@class='ant-picker-header-super-prev-btn']");
    public CustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);

    }
    public void clickElement(By locator){
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
    }
    public void sendKeysElement(By locator, String text){
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
        WebElement element =  wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
    public void wait(By locator){
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    public String getTextElement(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getText();
    }
    public boolean checkSearch(String phone){
        sendKeysElement(txtSearch,phone);
        clickElement(btnSearch);
        wait(table);
        List<WebElement> phoneCells = driver.findElements(
                By.xpath(String.format("//span[contains(text(),'%s')]", phone))
        );

        return !phoneCells.isEmpty();
    }
    public boolean checkName(String nameInTable){
        wait(table);
        List<WebElement> customerCells = driver.findElements(
                By.xpath(String.format("//span[text()='%s']", nameInTable))
        );
        return !customerCells.isEmpty();
    }
    public void checkNoti(){
        String notificationMessage = getTextElement(notiCus);
        Assert.assertEquals(notificationMessage,"Tạo khách hàng thành công!");
    }
    public void clickSave(){
        clickElement(btnSaveInfo);
        clickElement(btnConfirmSave);
    }
    public void enterNote(String note){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",driver.findElement(txtNote));
        sendKeysElement(txtNote,note);
    }
    public  void  selectGroup(String group) {
        WebElement element = driver.findElement(ddlGroup);
        actions.moveToElement(element).pause(Duration.ofSeconds(1)).click().perform();
        WebElement dropdownGroup = driver.findElement(dropdownGroupList);
        for (int i = 0; i < 10; i++) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> groupOptions = driver.findElements(By.xpath(String.format("//div[@label='%s']",group)));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            if (!groupOptions.isEmpty()) {
                actions.moveToElement(groupOptions.get(0)).click().perform();
                break;
            } else {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop= arguments[0].scrollTop + 200;", dropdownGroup);
            }
        }
    }

    public void selectGender(String option){
        clickElement(gender);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(String.format("//div[@title='%s']",option)))).click();
    }
    public void selectDate(int year, int month, int day) {
        clickElement(calendar);
        for (int i = 0; i <= 20; i++) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> yearOptions = driver.findElements(By.xpath(String.format("//td[@title='%d']", year)));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            if (!yearOptions.isEmpty()) {
                yearOptions.get(0).click();
                break;
            } else {
                clickElement(backYear);
            }
        }

        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(String.format("//div[text()='Tháng %d']",month)))).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(String.format("//div[text()='%d']",day)))).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='OK']"))).click();
    }
    public void openDate(){
        clickElement(date);
    }

    public void enterMail(){
        sendKeysElement(txtMail,"fpt@mail.com");
    }
    public String getName(){
        sendKeysElement(txtName,"Duong Gia Duc Dat " + UUID.randomUUID().toString().substring(0, 4));
        return driver.findElement(txtName).getAttribute("value");
    }
    public String getPhone(){
        sendKeysElement(txtPhone,"09" + String.format("%08d", new Random().nextInt(90000000)));
        return driver.findElement(txtPhone).getAttribute("value");
    }
    public void clickCreateCus (){
        clickElement(btnCreateCus);
    }

}
