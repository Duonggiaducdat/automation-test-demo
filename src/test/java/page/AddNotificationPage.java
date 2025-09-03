package page;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.security.Key;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class AddNotificationPage extends BasePage {

    public AddNotificationPage(WebDriver driver) {
        super(driver);
    }

    private By ddlNotificationType = By.xpath("//span[@class='ant-select-selection-search']");
    private By ddlNotificationTypeSelected = By.xpath("//span[@class='ant-select-selection-item']");
    private By ddlNotificationTypeOptions = By.xpath("//div[@class='rc-virtual-list-holder-inner']/child::div");
    private By txtTitle = By.id("title");
    private By msgErrorTitleRequired = By.xpath("//div[contains(text(),'Tiêu đề không được để trống')]");
    private By lblTitleInPreview = By.xpath("//div[@class='title___Lrw8U']");
    private By txtContent = By.xpath("//div[@aria-placeholder='Nhập nội dung thông báo ']");
    private By lblcontentInPreview = By.xpath("//div[@class='content___D8DiB']//div[@class='editor_inner___3lMZ4']");
    private By lblcontentPopup = By.xpath("//div[@class='ant-modal-confirm-content']");
    private By btnAddButton = By.xpath("//span[contains(text(),'Thêm nút')]");
    private By msgErrorButtonNameRequired = By.xpath("//div[contains(text(),'Tên nút không được để trống')]");
    private By msgErrorLinkRequired = By.xpath("//div[contains(text(),'Link không được để trống')]");
    private By videoInPreview = By.xpath("//div[@class='post-attachment-layout-video___1olxk']");
    private By btnInPreview = By.xpath("//a[@class='ant-btn ant-btn-primary ant-btn-lg primary___2c5PH']");
    private By inputUploadVideo = By.xpath("//span[text()='Thêm video']/parent::button/preceding-sibling::input");
    private By inputUploadPicture = By.xpath("//span[text()='Thêm ảnh']/parent::button/preceding-sibling::input");
    private By txtLink = By.id("bottom_url");
    private By pictureInPreview = By.xpath("//div[@class='card___3hDsv']");
    private By ddlLink = By.xpath("//div[@class='container___5C6f2']/div");
    private By txtNameButton = By.xpath("//input[@placeholder='Nhập tên nút']");
    private By txtmail = By.xpath("//div[@class='flex___2TM1E']//div[@class='ant-select-selection-overflow']");
    private By btnSendNow = By.xpath("//div[@class='ant-space-item']//span[text()='Gửi ngay']");
    private By btnDraftSave = By.xpath("//span[text()='Lưu Nháp']");
    private By btnCancel = By.xpath("//span[text()='Hủy']");
    private By btnNotiTemplate = By.xpath("//button[text()='Thông báo mẫu ']");
    private By ddlTemplate = By.xpath("//div[@class='item___YuVNm']");
    private By btnCancelPopup = By.xpath("//div[@class='ant-modal-confirm-btns']//span[text()='Hủy']");
    private By btnContinuePopup = By.xpath("//div[@class='ant-modal-confirm-btns']//span[text()='Tiếp tục']");
    private By popup = By.xpath("//div[@class='ant-modal-body']");
    private By image = By.xpath("//img[@class='ant-image-img image___1VrPo']");
    private By imageInPreview = By.xpath("//div[@class='media___15MIe']//img");
    private By txtStaff = By.xpath("//span[@class='fanpage_tag_content___Ct7av']");
    private By btnSetNotification = By.xpath("//span[text()='Đặt lịch']");
    private By txtDate = By.id("date");
    private By txtTime = By.id("time");
    private By lblFile = By.xpath("//article[text()='File phương tiện']");
    private By noticeMessage = By.xpath("//div[@class='ant-notification-notice-message']");
    private static final String objectType = "//span[text()='%s']";
    private static final String notiType = "//div[@title='%s']";
    private static final String templateType = "//div[@class='container___3kBi3']//div[text()='%s']";
    private static final String recipients = "//p[text()='%s']";


    public String getStaff() {
        wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(txtStaff, "")));
        return getText(txtStaff);
    }

    public void clickFile() {
        clickElement(lblFile);
    }

    public void setDate() {
        clickElement(txtDate);
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        String date = tomorrow.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        sendKeysElement(txtDate, date);
        getElement(txtDate).sendKeys(Keys.ENTER);
    }

    public String getImageInPreview() {
        return getAttributeValue(imageInPreview, "src");
    }

    public boolean imageInPreview() {
        if (getElements(imageInPreview).isEmpty()) {
            return false;
        }
        return true;
    }

    public String getContentInPreview() {
        return getElement(lblcontentInPreview).getText();
    }

    public String getDate() {
        return getAttributeValue(txtDate, "value");
    }

    public void setTime() {
        clickElement(txtTime);
        LocalTime timeNow = LocalTime.now();
        String time = timeNow.format(DateTimeFormatter.ofPattern("HH:mm"));
        sendKeysElement(txtTime, time);
        getElement(txtTime).sendKeys(Keys.ENTER);
    }

    public String getTime() {
        return getAttributeValue(txtTime, "value");
    }

    public void clickSetNotification() {
        clickElement(btnSetNotification);
    }

    public void clickCancelPopup() {
        clickElement(btnCancelPopup);
    }

    public String getImage() {
        return getAttributeValue(image, "src");
    }

    public void clickContinuePopup() {
        clickElement(btnContinuePopup);
    }


    public String getcontentPopup() {
        waitForLocator(popup);
        waitForPageLoad();
        return getText(lblcontentPopup);
    }

    private By getNotiRecipientLocator(String value) {
        moveAsJavascript(formatLocator(objectType, value));
        return formatLocator(objectType, value);
    }

    public void clickNotiRecipient(String value) {
        clickElement(getNotiRecipientLocator(value));
    }

    public void clickNotiTemplate() {
        waitForPageLoad();
        clickElement(btnNotiTemplate);
    }

    public void clickSendNow() {
        moveAsJavascript(btnSendNow);
        clickElement(btnSendNow);
        waitForPageLoad();
    }

    public void clickCancel() {
        clickElement(btnCancel);
    }

    public void clickDraftSave() {
        clickElement(btnDraftSave);
    }

    public void recipientChoice(List<String> values) {
        moveAsJavascript(txtmail);
        for (String value : values) {
            sendKeysElement(txtmail, value);
            By onlyChoic = formatLocator(recipients, value);
            clickElement(onlyChoic);
        }

    }

    public String getNotiMessage() {
        waitForLocator(noticeMessage);
        waitForPageLoad();
        return getElement(noticeMessage).getText();
    }

    public void clickNotiType() {
        clickElement(ddlNotificationType);
    }

    public String getRandomNotiType() {
        WebElement element = clickRandomElement(getElements(ddlNotificationTypeOptions));
        return element.getAttribute("title");
    }

    public String getRandomTemplate() {
        WebElement element = clickRandomElement(getElements(ddlTemplate));
        return element.getText();
    }

    public String getNotiType(String value) {
        By element = formatLocator(notiType, value);
        moveAsJavascript(element);
        clickElement(element);
        return getElement(element).getAttribute("title");
    }

    public void clickNotiTypeTemplate(String value) {
        By element = formatLocator(templateType, value);
        clickElement(element);
    }

    public String getTextNotiType() {
        waitForPageLoad();
        return getAttributeValue(ddlNotificationTypeSelected, "title");
    }

    public String getTitle() {
        waitForPageLoad();
        return getAttributeValue(txtTitle, "value");
    }

    public String verifyTitleField() {
        checkError(txtTitle, "Abc");
        return getText(msgErrorTitleRequired);
    }

    public String setTitle() {
        moveAsJavascript(txtTitle);
        clearText(txtTitle);
        sendKeysElement(txtTitle, "Test Title " + UUID.randomUUID().toString().substring(0, 4));
        return getElement(txtTitle).getAttribute("value");
    }

    public void setContent(String input) {
        clearText(txtContent);
        sendKeysElement(txtContent, input);
    }

    public String getContent() {
        return getText(txtContent);
    }

    public String getMaxLengthTitle() {
        return getAttributeValue(txtTitle, "maxlength");
    }

    public String getMaxLengthNameButton() {
        return getElement(txtNameButton).getAttribute("maxlength");
    }

    public String getTitlePreview() {
        return getElement(lblTitleInPreview).getText();
    }

    public boolean verifyTitleInPreview() {
        if (getElements(lblTitleInPreview).isEmpty()) {
            return true;
        }
        return false;
    }

    public void AddVideo(String filePath) {
        driver.findElement(inputUploadVideo).sendKeys(filePath);
    }

    public boolean isNotificationTypeValid(String notiType, String title) {
        List<String> types = Arrays.asList(
                "Bản cập nhật mới",
                "Tính năng mới",
                "Bảo trì hệ thống",
                "Khảo sát"
        );
        if (types.contains(notiType)) {
            return title.equals(notiType);
        } else {
            return title.isEmpty();
        }
    }

    public boolean checkVideoPreview() {
        try {
            getElement(videoInPreview);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clickAddButton() {
        clickElement(btnAddButton);
    }

    public String verifyLinkField() {
        checkError(txtLink, "abc");
        return getText(msgErrorLinkRequired);
    }

    public void addPicture(String path) {
        driver.findElement(inputUploadPicture).sendKeys(path);
    }

    public boolean checkBtnInPreview() {
        waitForPageLoad();
        if (getElements(btnInPreview).isEmpty()) {
            return false;
        } else {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getElement(btnInPreview));
            return true;
        }
    }

    public String checkRedirectAsPicture() {
        return checkRedirectNewTab(pictureInPreview);
    }

    public String checkRedirectAsButton() {
        return checkRedirectNewTab(btnInPreview);
    }

    public void clickLink() {
        clickElement(txtLink);
    }

    public void setLink(String link) {
        sendKeysElement(txtLink, link);
    }

    public void randomLink() {
        clickRandomElement(getElements(ddlLink));
    }

    public String getLink() {
        return getAttributeValue(txtLink, "value");
    }

    public String verifyNameButtonField() {
        checkError(txtNameButton, "abc");
        return getText(msgErrorButtonNameRequired);
    }

    public void setNameButton(String text) {
        clearText(txtNameButton);
        sendKeysElement(txtNameButton, text);
    }

}
