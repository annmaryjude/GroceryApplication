package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportUtility {
	public static final ExtentReports extentReports = new ExtentReports();// static instance of extentreports that can
	// be shared accross the application

	public synchronized static ExtentReports createExtentReports() {//method createExtendReports returns ExtendReports class

	ExtentSparkReporter reporter = new ExtentSparkReporter("./extent-reports/extent-report.html");//./-local path folder name, file name
	reporter.config().setReportName("7RMartSupermarketProject");//setting report name using setReportName()
	extentReports.attachReporter(reporter);//ExtentSparkReporter is attached to extentReports

	extentReports.setSystemInfo("Organization", "Obsqura");//setting system info like organization
	extentReports.setSystemInfo("Name", " Ann"); // provides context of the report
	return extentReports;//returns ExtentReports in the method
	}

}
