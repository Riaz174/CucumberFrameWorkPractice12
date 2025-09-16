package StepDefinition12;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import Capstone.CucumberFrameWorkPractice12.ProtrainingPages;
import cucumber.api.java.Before;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;


public class ContactFunction {
	public WebDriver driver;
	
	@Before
	public void setUp() {
		String Path =System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", Path +"\\Driver\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("https://protrainingtech.com/");
		driver.manage().window().maximize();
		
}
	@Given("^I navigate to protrainingtech\\.com$")
	public void i_navigate_to_protrainingtech_com() throws Throwable {
		String curl = driver.getCurrentUrl();
		System.out.println(curl);
		org.junit.Assert.assertEquals(curl, "https://protrainingtech.com/");
			    }

	@When("^User clicks the contact button$")
	public void user_clicks_the_contact_button() throws Throwable {
		ProtrainingPages ob = new ProtrainingPages(driver);
		ob.link();
	    }

	@Then("^User see that Join Us form displayed$")
	public void user_see_that_Join_Us_form_displayed() throws Throwable {
		ProtrainingPages ob = new ProtrainingPages(driver);
		WebElement js = ob.text();
		String tx = js.getText();
		System.out.println(tx);
	    }

	@When("^User enters the value of \"([^\"]*)\"$")
	public void user_enters_the_value_of(String arg1) throws Throwable {
		ProtrainingPages ob = new ProtrainingPages(driver);
		ob.fnameF(arg1);
	    }

	@When("^User put in the value of \"([^\"]*)\"$")
	public void user_put_in_the_value_of(String arg1) throws Throwable {
		ProtrainingPages ob = new ProtrainingPages(driver);
		Thread.sleep(6000);
		ob.lnameF(arg1);
	    }

	@When("^User enter the value of \"([^\"]*)\"$")
	public void user_enter_the_value_of(String arg1) throws Throwable {
		ProtrainingPages ob = new ProtrainingPages(driver);
		Thread.sleep(6000);
		ob.emailF(arg1);
	   }

	@When("^User writes the \"([^\"]*)\"$")
	public void user_writes_the(String arg1) throws Throwable {
		ProtrainingPages ob = new ProtrainingPages(driver);
		Thread.sleep(6000);
		ob.pnumberF(arg1);
	    }

	@When("^user click the register button$")
	public void user_click_the_register_button() throws Throwable {
		ProtrainingPages ob = new ProtrainingPages(driver);
		Thread.sleep(6000);
		ob.rbutton();
	    }

	@Then("^User able to see cofirmation message displayed\\.$")
	public void user_able_to_see_cofirmation_message_displayed() throws Throwable {
		ProtrainingPages ob = new ProtrainingPages(driver);
		Thread.sleep(6000);
		WebElement cfirm = ob.confirmt();
		String tx = cfirm.getText();
		System.out.println(tx);
	    }


}
