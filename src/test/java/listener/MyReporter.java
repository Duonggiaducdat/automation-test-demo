package listener;

import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.xml.XmlSuite;

import java.util.List;

public class MyReporter implements IReporter {
    @Override
    public void generateReport(List<XmlSuite> xmlSuites, List<ISuite> suites, String outputDirectory) {
        System.out.println("📊 Tổng số suite: " + suites.size());

        for (ISuite suite : suites) {
            System.out.println("📘 Suite: " + suite.getName());
            System.out.println("✅ Passed: " + suite.getResults().values().stream()
                    .mapToInt(r -> r.getTestContext().getPassedTests().size()).sum());
            System.out.println("❌ Failed: " + suite.getResults().values().stream()
                    .mapToInt(r -> r.getTestContext().getFailedTests().size()).sum());
        }
    }
}