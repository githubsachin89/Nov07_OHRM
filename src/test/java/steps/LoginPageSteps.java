package steps;

import BaseLayer.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageLayer.OrangeLogin;
import pageLayer.PIM_Page;
import utilsLayer.PropertyReader;

public class LoginPageSteps {

	private static OrangeLogin loginPage;
	private static PIM_Page pimpage;

	@Given("user open a Ohrm url")
	public void user_open_a_ohrm_url() {
		BaseTest.setup("Chrome");
	}

	@When("user enter valid username and password")
	public void user_enter_valid_username_and_password() {
		loginPage= new OrangeLogin();
		loginPage.user_enter_valid_as_uname_and_as_pass(PropertyReader.getProperty("USERNAME"),
				PropertyReader.getProperty("PASSWORD"));
	}

	@Then("user click on login button")
	public void user_click_on_login_button() {
		loginPage.user_click_on_login_button();
	}
	
	
	@Given("User click on PIM button")
	public void user_click_on_pim_button() throws InterruptedException   {
		pimpage.user_click_on_pim_button();
	}
	@Then("User click on Add_Emp button")
	public void user_click_on_add_emp_button() {
	    pimpage.user_click_on_add_emp_button();
	}
	@Then("User enter {string} as firstName and {string} as MidName and {string} as lastName")
	public void user_enter_as_first_name_and_as_mid_name_and_as_last_name(String fname, String mname, String lname) {
	   pimpage.user_enter_as_first_name_and_as_mid_name_and_as_last_name(fname,mname ,lname );
	}
	@Then("Click on Save button")
	public void click_on_save_button() {
	    pimpage.click_on_save_button();
	}


}
