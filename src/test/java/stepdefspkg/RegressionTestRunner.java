package stepdefspkg;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
       
   features="C:\\Users\\usman\\OneDrive\\Desktop\\QA\\praticeproject\\src\\test\\resources\\featurefiles",
   glue={"stepdefspkg","hooks"},
   tags="smoke",
   plugin= {"preety","Html:target/cucumberreport.Html"}


)

public class RegressionTestRunner extends AbstractTestNGCucumberTests {

}
