package listener;

import org.testng.IExecutionListener;

public class MyExecutionListener implements IExecutionListener {
    @Override
    public void onExecutionStart() {
        System.out.println("🔥 TestNG suite bắt đầu chạy");
    }

    @Override
    public void onExecutionFinish() {
        System.out.println("✅ TestNG suite chạy xong");
    }
}
