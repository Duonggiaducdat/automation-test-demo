package page;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class NotificationManagementPage extends BasePage {
    public NotificationManagementPage(WebDriver driver) {
        super(driver);
    }

    private By chatbox = By.xpath("//iframe[@src='https://hrai-dev.fstats.ai/ai-agent/sdk/bubble']/parent::div/parent::div");
    private By btnAddNoti = By.xpath("//span[text()='Thêm thông báo']");
    private By txtSearch = By.xpath("//input[@placeholder='Tìm kiếm']");
    private By tblNotiLists = By.xpath("//tbody[@class='ant-table-tbody']/tr");
    private By tblRow1 = By.xpath("//th[text()='Loại thông báo']");
    private By btnSelect = By.xpath("//span[text()='Bộ lọc ']");
    private By btnStatus = By.xpath("//span[text()='Trạng thái']");
    private By btnApply = By.xpath("//span[text()='Áp dụng']");
    private By btnNextPage = By.xpath("//li[@title='Next Page']/button");
    private By tableRows = By.xpath("//tr[@class='ant-table-row ant-table-row-level-0']");
    private By colCreator = By.xpath("//td[@class='ant-table-cell'][6]");
    private By colTitle = By.xpath("//td[@class='ant-table-cell'][2]");
    private By colStatus = By.xpath("//div[@class='text___1pEXz']");
    private By btnOptionPage = By.xpath("//span[text()='10 kết quả/ trang']");
    private By btnIconMore = By.xpath("//tr[@class='ant-table-measure-row']/following::tr[1]//button[@type='button']");
    private By btnDelete = By.xpath("//span[text()='Xóa']");
    private By btnEdit = By.xpath("//div[@class='ant-popover ant-popover-placement-bottomRight ']//span[text()='Chỉnh sửa']");
    private By btnDeleteInPopup = By.xpath("   //div[@role='dialog']//span[text()='Xóa']");
    private By lblTitlePopup = By.xpath("//div[@class='title___2rEa-']");
    private By lblcontentPopup = By.xpath("//p[@class='desc___1mTx9']");
    private By noticeMessage = By.xpath("//div[@class='ant-notification-notice-message']");
    private By btnCopy = By.xpath("//span[text()='Sao chép']");
    private By txtTitlePopup = By.xpath("//input[@placeholder='Nhập tiêu đề cho bản sao']");
    private By btnCreateCopy = By.xpath("//span[text()='Tạo một bản sao']");
    private static final String createDate = "//p[text()='%s']//ancestor::tr/td[6]";
    private static final String sendDate = "//p[text()='%s']//ancestor::tr/td[10]";
    private static final String creator = "//p[text()='%s']//ancestor::tr/td[7]";

    public String getNotiMessage() {
        waitForLocator(noticeMessage);
        waitForPageLoad();
        return getText(noticeMessage);
    }

    public void clickCreateCopy() {
        clickElement(btnCreateCopy);
    }

    public String getMaxLengthTitlePopupCopy() {
        return getAttributeValue(txtTitlePopup, "maxlength");
    }

    public String getTitlePopupCopy() {
        return getAttributeValue(txtTitlePopup, "value");
    }

    public void clickCopy() {
        clickElement(btnCopy);
    }

    public void clickDeleteInPopup() {
        clickElement(btnDeleteInPopup);
    }

    public String getTitlePopup() {
        return getText(lblTitlePopup);
    }

    public String getcontentPopup() {
        return getText(lblcontentPopup);
    }

    public String getCreateDate(String title) {
        By locator = formatLocator(createDate, title);
        return getText(locator);
    }

    public String getSendDate(String title) {
        By locator = formatLocator(sendDate, title);
        return getText(locator);

    }

    public String getCreator(String title) {
        By locator = formatLocator(creator, title);
        return getText(locator);

    }

    public boolean checkHide(String title) {
        By locator = By.xpath(String.format("//p[text()='%s']//ancestor::tr//button", title));
        List<WebElement> element = driver.findElements(locator);
        if (element.isEmpty()) {
            return true;
        }
        return false;
    }

    public void clickEdit() {
        clickElement(btnEdit);
    }

    public boolean checkHideBtnDelete() {
        List<WebElement> element = driver.findElements(btnDelete);
        if (element.isEmpty()) {
            return true;
        }
        return false;
    }

    public void clickIconMore(String title) {
        By locator = By.xpath(String.format("//p[text()='%s']//ancestor::tr//button", title));
        clickElement(locator);
    }

    public boolean checkStatusByTitle(String title) {
        By locator = By.xpath(String.format("//p[text()='%s']//ancestor::tr//div[@class='text___1pEXz']", title));
        if ((getElement(locator).getText()).equals("Lưu nháp")) {
            return true;
        }
        return false;
    }

    public void clickDelete() {
        clickElement(btnDelete);
    }

    public void clickOptionPage() {
        moveToCenter(chatbox);
        clickElement(btnOptionPage);
    }

    public boolean verifySearchResultsAllPages(String keyword) throws InterruptedException {
        String lowerKeyword = keyword.toLowerCase();
        Thread.sleep(2000);
        moveToCenter(chatbox);

        while (true) {
            List<WebElement> rows = driver.findElements(tableRows);
            if (rows.isEmpty()) {
                return false;
            }
            for (WebElement row : rows) {
                WebElement creator = row.findElement(colCreator);
                WebElement title = row.findElement(colTitle);

                String creatorText = creator.getText().toLowerCase();
                String titleText = title.getText().toLowerCase();
                if (!(creatorText.contains(lowerKeyword) || titleText.contains(lowerKeyword))) {
                    return false;
                }
            }

            if (!getElement(btnNextPage).isEnabled()) {
                break;
            }
            clickElement(btnNextPage);
            waitForPageLoad();
        }
        return true;
    }

    public void clickAddNoti() {
        clickElement(btnAddNoti);
    }

    public void clickSelect() {
        clickElement(btnSelect);
    }

    public void clickStatus() {
        clickElement(btnStatus);
    }

    public void clickDetail(String title) {
        By element = By.xpath(String.format("//p[text()='%s']", title));
        clickElement(element);
    }

    public boolean checkSearch(String text) {
        sendKeysElement(txtSearch, text);
        waitForPageLoad();
        if (getElements(tblNotiLists).size() > 2) {
            return true;
        }
        return false;
    }


    public Boolean verifyStatusChose(List<String> statuses) {
        for (String status : statuses) {
            By element = By.xpath(String.format("//label[@class='ant-checkbox-wrapper']//span[text()='%s']", status));
            clickElement(element);
        }
        clickElement(btnApply);
        moveToCenter(chatbox);
        while (true) {
            List<WebElement> rows = driver.findElements(tableRows);
            if (rows.isEmpty()) {
                return true;
            }
            for (WebElement row : rows) {
                WebElement status = row.findElement(colStatus);
                String statusText = status.getText();
                if (!statuses.contains(statusText)) {
                    return false;
                }
            }

            if (!getElement(btnNextPage).isEnabled()) {
                break;
            }
            moveAsJavascript(btnNextPage);
            clickElement(btnNextPage);
            waitForPageLoad();
        }
        return true;
    }

    public boolean verifyDefaultList() {
        List<WebElement> rows = driver.findElements(tableRows);
        if (rows.size() <= 10) {
            return true;
        }
        return false;
    }

    public boolean verifyPagination(int rowPerPage) {
        By option = By.xpath(String.format("//div[text()='%s kết quả/ trang']", rowPerPage));
        clickElement(option);
        while (true) {
            List<WebElement> rows = driver.findElements(tableRows);
            if (rows.isEmpty()) {
                return true;
            }
            if (!getElement(btnNextPage).isEnabled()) {
                if (rows.size() <= rowPerPage) {
                    return true;
                } else {
                    return false;
                }
            }
            if (rows.size() != rowPerPage) {
                return false;
            }
            moveAsJavascript(btnNextPage);
            clickElement(btnNextPage);
            waitForPageLoad();
        }
    }
}
