package cucumber;

import io.cucumber.datatable.internal.difflib.DiffRow.Tag;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/main/java/cucumber", glue = "cucumberframeWork.stepDefination", monochrome = true, plugin = {
		"html:target/cucmber.html "}, tags = "@Regression")  //for tags it just run one test name with regression
public class TestNGTestRunner  extends AbstractTestNGCucumberTests{

}
