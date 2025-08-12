package listener;

import org.testng.ISuite;
import org.testng.ISuiteListener;

public class MySuiteListener implements ISuiteListener {
    @Override
    public void onStart(ISuite suite) {
        System.out.println("🚀 Suite bắt đầu: " + suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println("🏁 Suite kết thúc: " + suite.getName());
    }

}
