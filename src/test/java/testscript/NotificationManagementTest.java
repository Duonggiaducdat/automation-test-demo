package testscript;

import base.BaseTest;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import page.*;
import provider.NotificationData;

import java.nio.file.Path;
import java.time.Duration;
import java.util.Arrays;

public class NotificationManagementTest extends BaseTest {
    LoginPage loginPage;
    HomePage homePage;
    AddNotificationPage addNotificationPage;
    NotificationManagementPage notificationManagementPage;
    NotificationDetailPage notificationDetailPage;
    private static String draftTitle;
    private static String titleSchedule;
    private static String notiList;
    private static String titleName, titleTemplate;
    private static String contentName;
    private static String srcImage;
    private static String staff;
    private static String typeName;
    private static String date;
    private static String time;
    private static final String MAX_TITLE_LENGTH = "150";
    private static final String MAX_BUTTON_LENGTH = "125";
    private static final String ERROR_TITLE_REQUIRED = "Tiêu đề không được để trống";
    private static final String ERROR_BUTTON_REQUIRED = "Tên nút không được để trống";
    private static final String ERROR_LINK_REQUIRED = "Link không được để trống";


    @BeforeMethod
    @Parameters({"username", "password"})
    public void setUplogin(@Optional("qc.kietht5") String username, @Optional("1") String password) {
        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());
        addNotificationPage = new AddNotificationPage(getDriver());
        notificationManagementPage = new NotificationManagementPage(getDriver());
        notificationDetailPage = new NotificationDetailPage(getDriver());
        loginPage.login(username, password);
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.urlContains("https://portal-sop-uat.fpt.vn/trang-chu"));
        homePage.clickMenuAdmin();
        homePage.clickSystemConfig();
        homePage.clickNotification();
        notiList = getDriver().getCurrentUrl();

    }

    @Test(description = "TC_01", dataProvider = "typeProvider", dataProviderClass = NotificationData.class)
    public void verifySelectNotificationType(String type) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        String notiType = addNotificationPage.getNotiType(type);
        String title = addNotificationPage.getTitle();
        Assert.assertTrue(addNotificationPage.isNotificationTypeValid(notiType, title));
        Assert.assertEquals(addNotificationPage.getTextNotiType(), notiType);
    }

    @Test(description = "TC_02", dataProvider = "pictureProvider", dataProviderClass = NotificationData.class)
    public void verifyInputTitle(Path path) {
        notificationManagementPage.clickAddNoti();
        Assert.assertEquals(addNotificationPage.getMaxLengthTitle(), MAX_TITLE_LENGTH, "Validate sai request");
        Assert.assertEquals(addNotificationPage.verifyTitleField(), ERROR_TITLE_REQUIRED);
        addNotificationPage.setTitle();
        String title = addNotificationPage.getTitle();
        String titlePreview = addNotificationPage.getTitlePreview();
        Assert.assertEquals(title, titlePreview);
        addNotificationPage.clickNotiType();
        addNotificationPage.getNotiType("Thông báo ảnh");
        addNotificationPage.addPicture(path.toString());
        Assert.assertTrue(addNotificationPage.verifyTitleInPreview());
    }

    @Test(description = "TC_05", dataProvider = "videoProvider", dataProviderClass = NotificationData.class)
    public void verifyUploadVideoSuccessfully(Path path) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.setContent("Day la noi dung");
        addNotificationPage.AddVideo(path.toString());
        Assert.assertTrue(addNotificationPage.checkVideoPreview());
    }

    @Test(description = "TC_06", dataProvider = "pictureProvider", dataProviderClass = NotificationData.class)
    public void verifyAddButtonForImageNotification(Path path) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        addNotificationPage.getNotiType("Thông báo ảnh");
        addNotificationPage.clickAddButton();
        Assert.assertEquals(addNotificationPage.verifyLinkField(), ERROR_LINK_REQUIRED);
        addNotificationPage.addPicture(path.toString());
        addNotificationPage.clickLink();
        addNotificationPage.randomLink();
        String link = addNotificationPage.getLink();
        Assert.assertFalse(addNotificationPage.checkBtnInPreview());
        Assert.assertEquals(link, addNotificationPage.checkRedirectAsPicture());
    }

    @Test(description = "TC_07", dataProvider = "typeProvider", dataProviderClass = NotificationData.class)
    public void verifyAddButtonForOtherNotification(String type) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        addNotificationPage.getNotiType(type);
        addNotificationPage.clickAddButton();
        addNotificationPage.setTitle();
        Assert.assertEquals(addNotificationPage.getMaxLengthNameButton(), MAX_BUTTON_LENGTH, "Validate sai request");
        Assert.assertEquals(addNotificationPage.verifyNameButtonField(), ERROR_BUTTON_REQUIRED);
        Assert.assertEquals(addNotificationPage.verifyLinkField(), ERROR_LINK_REQUIRED);
        addNotificationPage.clickLink();
        addNotificationPage.randomLink();
        String link = addNotificationPage.getLink();
        addNotificationPage.setNameButton("Check button Name");
        Assert.assertTrue(addNotificationPage.checkBtnInPreview());
        Assert.assertEquals(link, addNotificationPage.checkRedirectAsButton());

    }

    @Test(description = "TC_09", dataProvider = "recipientProvider", dataProviderClass = NotificationData.class)
    public void sendNotificationToEmployee(String recipient, String[] accounts) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        addNotificationPage.getRandomNotiType();
        addNotificationPage.setTitle();
        addNotificationPage.setContent("Check content");
        addNotificationPage.clickNotiRecipient(recipient);
        addNotificationPage.recipientChoice(Arrays.asList(accounts));
        addNotificationPage.clickSendNow();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Gửi thông báo thành công");

    }

    @Test(description = "12")
    public void saveDraftNotificationSuccessfully() {
        notificationManagementPage.clickAddNoti();
        draftTitle = addNotificationPage.createDraft();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Lưu nháp thành công");
        String createDate = notificationManagementPage.getCreateDate(draftTitle);
        String creator = notificationManagementPage.getCreator(draftTitle);
        notificationManagementPage.clickDetail(draftTitle);
        Assert.assertEquals(notificationDetailPage.getValueTitle(), draftTitle);
        Assert.assertEquals(notificationDetailPage.getValueStatus(), "Lưu nháp");
        Assert.assertEquals(notificationDetailPage.getValueCreateDate(), createDate);
        Assert.assertEquals(notificationDetailPage.getValueCreator(), creator);
    }

    @Test(description = "TC_13", dataProvider = "typeProvider", dataProviderClass = NotificationData.class)
    public void scheduleNotificationSuccessfully(String type) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.scheduleNotification(type, "kietht5@fpt.com");
        typeName = addNotificationPage.getTextNotiType();
        titleSchedule = addNotificationPage.getTitle();
        contentName = addNotificationPage.getContent();
        staff = addNotificationPage.getStaff();
        date = addNotificationPage.getDate();
        time = addNotificationPage.getTime();
        addNotificationPage.clickSendNow();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Lên lịch thành công");
        String createDate = notificationManagementPage.getCreateDate(titleSchedule);
        String creator = notificationManagementPage.getCreator(titleSchedule);
        String sendDate = notificationManagementPage.getSendDate(titleSchedule);
        notificationManagementPage.clickDetail(titleSchedule);
        Assert.assertEquals(notificationDetailPage.getValueStatus(), "Đặt lịch");
        Assert.assertEquals(notificationDetailPage.getValueTitle(), titleSchedule);
        Assert.assertEquals(notificationDetailPage.getValueNotiType(), type);
        Assert.assertEquals(notificationDetailPage.getValueCreateDate(), createDate);
        Assert.assertEquals(notificationDetailPage.getValueCreator(), creator);
        Assert.assertEquals(notificationDetailPage.getValueSendDate(), sendDate);
    }

    @Test(description = "TC_14", dataProvider = "typeProvider", dataProviderClass = NotificationData.class)
    public void sendNotificationImmediately(String type) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickCancel();
        String urlNotiList = getDriver().getCurrentUrl();
        Assert.assertEquals(notiList, urlNotiList);
        notificationManagementPage.clickAddNoti();
        addNotificationPage.sendNotification(type, "kietht5@fpt.com");
        typeName = addNotificationPage.getTextNotiType();
        titleName = addNotificationPage.getTitle();
        contentName = addNotificationPage.getContent();
        addNotificationPage.clickSendNow();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Gửi thông báo thành công");
        String createDate = notificationManagementPage.getCreateDate(titleName);
        String creator = notificationManagementPage.getCreator(titleName);
        String sendDate = notificationManagementPage.getSendDate(titleName);
        notificationManagementPage.clickDetail(titleName);
        Assert.assertEquals(notificationDetailPage.getValueStatus(), "Đã gửi");
        Assert.assertEquals(notificationDetailPage.getValueTitle(), titleName);
        Assert.assertEquals(notificationDetailPage.getValueNotiType(), type);
        Assert.assertEquals(notificationDetailPage.getValueCreateDate(), createDate);
        Assert.assertEquals(notificationDetailPage.getValueCreator(), creator);
        Assert.assertEquals(notificationDetailPage.getValueSendDate(), sendDate);
    }

    @Test(description = "TC_15", dataProvider = "typeProvider", dataProviderClass = NotificationData.class)
    public void previewNotification(String type) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.setTitle();
        String title = addNotificationPage.getTitle();
        String contentName = addNotificationPage.getContent();
        String srcImage = addNotificationPage.getImage();
        addNotificationPage.clickAddButton();
        addNotificationPage.clickLink();
        addNotificationPage.randomLink();
        addNotificationPage.clickNotiRecipient("Nhân viên");
        addNotificationPage.recipientChoice(Arrays.asList("kietht5@fpt.com"));
        addNotificationPage.clickFile();
        addNotificationPage.setNameButton("Check button Name");
        String valuaButtonInAdd = addNotificationPage.getNameButton();
        Assert.assertTrue(addNotificationPage.checkBtnInPreview());
        Assert.assertEquals(addNotificationPage.getTitlePreview(), title);
        Assert.assertEquals(addNotificationPage.getContentInPreview(), contentName);
        Assert.assertTrue(addNotificationPage.imageInPreview());
        addNotificationPage.clickSendNow();
        notificationManagementPage.clickDetail(title);
        Assert.assertEquals(notificationDetailPage.getValueButton(), valuaButtonInAdd);
        Assert.assertEquals(notificationDetailPage.getValueTitle(), title);
        Assert.assertEquals(notificationDetailPage.getValueContent(), contentName);
        Assert.assertTrue(notificationDetailPage.imageInPreview());
    }

    @Test(description = "TC_16", dataProvider = "searchProvider", dataProviderClass = NotificationData.class)
    public void searchNotificationList(String text) throws InterruptedException {
        notificationManagementPage.checkSearch(text);
        Assert.assertTrue(notificationManagementPage.verifySearchResultsAllPages(text));
    }

    @Test(description = "TC_17", dataProvider = "fillStatusProvider", dataProviderClass = NotificationData.class)
    public void filterNotificationListByStatus(String[] status) {
        notificationManagementPage.clickSelect();
        notificationManagementPage.clickStatus();
        Assert.assertTrue(notificationManagementPage.verifyStatusChose(Arrays.asList(status)));
        notificationManagementPage.clickStatus();
    }

    @Test(description = "TC_18")
    public void displayNotificationTable() {
        Assert.assertTrue(notificationManagementPage.verifyDefaultList());
        notificationManagementPage.clickOptionPage();
        Assert.assertTrue(notificationManagementPage.verifyPagination(100));
    }

    @Test(description = "TC_20", priority = 2, dependsOnMethods = "scheduleNotificationSuccessfully")
    public void editScheduledNotification() {
        notificationManagementPage.clickIconMore(titleSchedule);
        notificationManagementPage.clickEdit();
        addNotificationPage.setTitle();
        addNotificationPage.clickSendNow();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Đã cập nhật thành công");
    }

    @Test(description = "TC_22", dependsOnMethods = {"saveDraftNotificationSuccessfully"})
    public void deleteDraftNotification() {
        notificationManagementPage.clickIconMore(draftTitle);
        notificationManagementPage.clickDelete();
        Assert.assertEquals(notificationManagementPage.getTitlePopup(), "Bạn chắc chắn muốn xóa thông báo?");
        Assert.assertEquals(notificationManagementPage.getcontentPopup(), "Xóa thông báo đồng nghĩa người nhận sẽ không thể nhận được thông báo từ bạn. Hành động không thể hoàn tác.");
        notificationManagementPage.clickDeleteInPopup();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Xóa thông báo thành công");
        Assert.assertTrue(notificationManagementPage.checkHide(draftTitle));

    }

    @Test(description = "TC_24", dependsOnMethods = "sendNotificationImmediately")
    public void hideDeleteForSentNotification() {
        notificationManagementPage.clickIconMore(titleName);
        Assert.assertTrue(notificationManagementPage.checkHideBtnDelete());
    }


    @Test(description = "TC_26", dataProvider = "templateProvider", dataProviderClass = NotificationData.class)
    public void useNotificationTemplate(String type, String title, String content) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        addNotificationPage.clickNotiTemplate();
        typeName = addNotificationPage.getTextNotiType();
        titleTemplate = addNotificationPage.getTitle();
        Assert.assertEquals(titleTemplate, title);
        addNotificationPage.setTitle();
        titleTemplate = addNotificationPage.getTitle();
        contentName = addNotificationPage.getContent();
        Assert.assertEquals(typeName, type);
        Assert.assertEquals(contentName, content);
        addNotificationPage.clickFile();
        addNotificationPage.clickNotiRecipient("Nhân viên");
        addNotificationPage.recipientChoice(Arrays.asList("kietht5@fpt.com"));
        staff = addNotificationPage.getStaff();
        addNotificationPage.clickSendNow();
    }

    @Test(description = "TC_27", dataProvider = "templateProvider", dataProviderClass = NotificationData.class)
    public void changeNotificationTemplate(String type, String title, String content) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.setTitle();
        String titleName = addNotificationPage.getTitle();
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        Assert.assertEquals(addNotificationPage.getcontentPopup(), "Các thay đổi hiện tại sẽ không được lưu. Bạn có muốn tiếp tục sử dụng thông báo mẫu?");
        addNotificationPage.clickCancelPopup();
        Assert.assertEquals(addNotificationPage.getTitle(), titleName);
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        addNotificationPage.clickContinuePopup();
        String titleNameTemplate = addNotificationPage.getTitle();
        String contentTemplate = addNotificationPage.getContent();
        Assert.assertEquals(addNotificationPage.getTextNotiType(), type);
        Assert.assertEquals(titleNameTemplate, title);
        Assert.assertEquals(contentTemplate, content);
    }

    @Test(description = "TC_28")
    public void viewNotificationDetailsReceiver() {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        addNotificationPage.getRandomNotiType();
        addNotificationPage.setTitle();
        String title = addNotificationPage.getTitle();
        addNotificationPage.setContent("Check content");
        String content = addNotificationPage.getContent();
        addNotificationPage.clickNotiRecipient("Nhân viên");
        addNotificationPage.recipientChoice(Arrays.asList("kietht5@fpt.com"));
        addNotificationPage.openUrlInNewTab("https://portal-sop-uat.fpt.vn/trang-chu");
        homePage.clickBell();
        homePage.clickNoti(title);
        Assert.assertEquals(title, homePage.getTitlePopup());
        Assert.assertEquals(content, homePage.getcontentPopup());
        homePage.clickClose();
        Assert.assertTrue(homePage.checkHidePopup());
    }

    @Test(description = "TC_29", dependsOnMethods = {"useNotificationTemplate"})
    public void cancelCloneNotification() {
        notificationManagementPage.clickIconMore(titleTemplate);
        notificationManagementPage.clickCopy();
        Assert.assertEquals(notificationManagementPage.getTitlePopupCopy(), "Bản sao của " + titleTemplate);
        Assert.assertEquals(notificationManagementPage.getMaxLengthTitlePopupCopy(), MAX_TITLE_LENGTH, "Validate sai request");
        notificationManagementPage.clickCreateCopy();
        Assert.assertEquals(addNotificationPage.getNotiMessage(), "Sao chép thông báo thành công");
        Assert.assertEquals(addNotificationPage.getTextNotiType(), typeName);
        Assert.assertEquals(addNotificationPage.getTitle(), "Bản sao của " + titleTemplate);
        Assert.assertEquals(addNotificationPage.getContent(), contentName);
        Assert.assertTrue(addNotificationPage.imageInPreview());
        Assert.assertEquals(addNotificationPage.getStaff(), staff);
        addNotificationPage.clickCancel();
        Assert.assertTrue(notificationManagementPage.checkStatusByTitle("Bản sao của " + titleTemplate));
    }

    @Test(description = "TC_31", priority = 1, dependsOnMethods = {"scheduleNotificationSuccessfully"})
    public void clonePendingScheduledNotification() {
        notificationManagementPage.clickIconMore(titleSchedule);
        notificationManagementPage.clickCopy();
        notificationManagementPage.clickCreateCopy();
        Assert.assertEquals(addNotificationPage.getDate(), date);
        Assert.assertEquals(addNotificationPage.getTime(), time);
    }

}


