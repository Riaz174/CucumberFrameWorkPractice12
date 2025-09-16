package Capstone.CucumberFrameWorkPractice12;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProtrainingPages {
	public WebDriver driver;

	@FindBy(xpath = "(//a[@title='Contact'])[1]") WebElement contact;
	@FindBy(xpath = "//*[text()='Join us !']") WebElement text;
	@FindBy(id = "form-field-name") WebElement fname;
	@FindBy(id = "form-field-field_6c5f814") WebElement lname;
	@FindBy(id = "form-field-email") WebElement emailf;
	@FindBy(id = "form-field-field_694d8a5") WebElement pnumber;
	@FindBy(xpath = "//*[text()='REGISTER']") WebElement register;
	@FindBy(xpath = "//*[text()='The form was sent successfully.']")WebElement confirmation;
	
	public ProtrainingPages(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void link() {
		contact.click();
	}
	public WebElement text() {
		return text;
	}
	public void fnameF(String id) {
		fname.sendKeys(id);
	}
	public void lnameF(String id) {
		lname.sendKeys(id);
	}
	public void emailF(String id) {
		emailf.sendKeys(id);
	}
	public void pnumberF(String id) {
		pnumber.sendKeys(id);
	}
	public void rbutton() {
		register.click();
	}
	public WebElement confirmt() {
		return confirmation;
		
	}
	}


