package provider;

import org.testng.annotations.DataProvider;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class NotificationData {

    @DataProvider(name = "templateProvider")
    public Object[][] notiTemplates() {
        return new Object[][]{
                {"Bản cập nhật mới", "SOP có bản cập nhật mới!", "Ứng dụng SOP đã có phiên bản mới. Để trải nghiệm vui lòng cập nhật.\nBản cập nhật này bao gồm:  \nBổ sung thư mục câu trả lời mẫu\nTối ưu & bổ sung một số chỉ số trên báo cáo chat, báo cáo KHTN\nCải thiện tốc độ load trang"}
        };
    }

    @DataProvider(name = "typeProvider")
    public Object[][] notiTypes() {
        return new Object[][]{
                {"Bản cập nhật mới"}
        };
    }

    @DataProvider(name = "videoProvider")
    public Object[][] videoProvider() {
        Path fileVideo = Paths.get("src", "test", "resources", "abc.mp4").toAbsolutePath();
        return new Object[][]{
                {fileVideo}

        };
    }

    @DataProvider(name = "pictureProvider")
    public Object[][] pictureProvider() {
        Path filePicture = Paths.get("src", "test", "resources", "image.png").toAbsolutePath();
        return new Object[][]{
                {filePicture}

        };
    }

    @DataProvider(name = "recipientProvider")
    public Object[][] recipientProvider() {
        return new Object[][]{
                {"Nhân viên", new String[]{"kietht5@fpt.com", "nguyenttt17@fpt.com"}}
        };
    }

    @DataProvider(name = "searchProvider")
    public Object[][] searchProvider() {
        return new Object[][]{
                {"Nguy"}
        };
    }

    @DataProvider(name = "fillStatusProvider")
    public Object[][] fillStatusProvider() {
        return new Object[][]{
                {"Đặt lịch"},
                {new String[]{"Đặt lịch", "Lưu nháp"}}
        };
    }
}
