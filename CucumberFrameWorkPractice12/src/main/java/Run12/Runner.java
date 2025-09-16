package Run12;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith((Cucumber.class))
@CucumberOptions(features = {"src/main/java/Feature12/Contact.Feature"},glue = {"StepDefinition12"},monochrome = true, tags = {"@Adhoc"})
public class Runner {

}
