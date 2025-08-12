package listener;

import org.testng.IHookCallBack;
import org.testng.IHookable;
import org.testng.ITestResult;

public class MyHookable implements IHookable {
    @Override
    public void run(IHookCallBack callBack, ITestResult testResult) {
        System.out.println("🚨 Hook được gọi cho: " + testResult.getMethod().getMethodName());

        if (testResult.getMethod().getMethodName().contains("skip")) {
            System.out.println("⛔ Chặn test: " + testResult.getMethod().getMethodName());
            return;  // không chạy test
        }

        callBack.runTestMethod(testResult);  // cho chạy
    }
}