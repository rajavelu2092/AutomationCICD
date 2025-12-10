package rahulshettyacademy.Resources;

import org.slf4j.helpers.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports getReportObject() {
		String Path = System.getProperty("user.dir") + "//Reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(Path);
		reporter.config().setReportName("My Automation Report");
		reporter.config().setDocumentTitle("Automation Result");

		 ExtentReports er = new ExtentReports();
		er.attachReporter(reporter);
		er.setSystemInfo("Tester Name", "Rajavelu S");
		return er;

	}

}
