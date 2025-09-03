package provider;

import org.testng.annotations.DataProvider;

public class CustomerData {

    @DataProvider(name = "customerData")
    public Object[][] customerData() {
        return new Object[][]{
                {2003, 4, 13, "Khác", "Nhóm VIP", "Ghi chú test 3"}
        };
    }

    @DataProvider(name = "phoneData")
    public Object[][] phoneData() {
        return new Object[][]{
                {"0976"}
        };
    }

}
