package TestComponent;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListeners extends BaseTests implements ITestListener {

	private static ExtentReports extent;
    // Thread-safe test instance
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

   // private static final String REPORT_PATH =
  //          System.getProperty("user.dir") + "/test-output/ExtentReport.html";
    @Override
    public synchronized void onStart(ITestContext context) {
    	 if (extent == null) {

        String moduleName = context.getSuite().getParameter("moduleName");

        if (moduleName == null || moduleName.isEmpty()) {
            moduleName = "Report";
        }

        String reportPath = System.getProperty("user.dir")
                + "/test-output/" 
                + moduleName + ".html";

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setDocumentTitle("Automation Report");
        spark.config().setReportName("Test Execution Results - " + moduleName);
        spark.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Project","Engagedly API Automation report");
      
        extent.setSystemInfo("Environment", "Production");

        System.out.println("===== Extent Report Started for " + moduleName + " =====");
    }
    }

	

	@Override
	public synchronized void onTestStart(ITestResult result) {
		 ExtentTest extentTest = extent.createTest(
	                result.getMethod().getMethodName(),
	                result.getMethod().getDescription()
	        );
	        test.set(extentTest);
	        test.get().log(Status.INFO, "Test Started: " + result.getMethod().getMethodName());
	}
	@Override
    public synchronized void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed");
        //ConsoleCapture.startCaptureForCurrentThread();
       
        
    }
	@Override
	public synchronized void onTestFailure(ITestResult result) {
		test.get().log(Status.FAIL, "Test Failed");
		test.get().log(Status.FAIL, result.getThrowable());
	}
	 public static void logToReport(String message) {
	        test.get().log(Status.INFO, message);
	    }

	@Override
	public synchronized void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		 if (extent != null) {
		extent.flush();
		 }

	}

}
