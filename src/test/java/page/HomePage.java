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
    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickIconCustomer() {
        clickElement(iconCustomer);

    }
    public void clickGroup(){
        clickElement(group);

    }
    public  void clickCustomer() {
                clickElement(customer);
    }
}
