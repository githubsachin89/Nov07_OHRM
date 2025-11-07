package pageLayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.BaseClass;


public class PIM_Page extends BaseClass{
	
	@FindBy(xpath="//span[text()='PIM']")
	WebElement pim_btn;
	
	@FindBy(xpath="//a[text()='Add Employee']")
	WebElement add_emp_btn;
	
	@FindBy(name="firstName")
	WebElement fname;
	
	@FindBy(name="Middle Name")
	WebElement mname;
	
	@FindBy(name="Last Name")
	WebElement lname;
	
	@FindBy(xpath="//button[text()=' Save ']")
	WebElement save_btn;
	
	public PIM_Page()
	{
		PageFactory.initElements(driver, this);
	}
	
	public void user_click_on_pim_button() throws InterruptedException {
		Thread.sleep(5000);
		element.click(this.pim_btn);
	}

	public void user_click_on_add_emp_button() {
		element.click(add_emp_btn);
	}

	public void user_enter_as_first_name_and_as_mid_name_and_as_last_name(String firstName, String midnName, String lastName) {
		element.sendKeys(fname,firstName);
		element.sendKeys(mname, midnName);
		element.sendKeys(lname,lastName);
	}

	public void click_on_save_button() {
		element.click(save_btn);
	}

}
