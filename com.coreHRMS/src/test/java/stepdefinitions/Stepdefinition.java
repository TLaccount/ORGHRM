package stepdefinitions;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdefinition {
	Page page;
	Playwright playwright;
	Browser browser;
	
	
	//tags(smoke,regression)
	@Before
	public void setup()
	{
		playwright = Playwright.create();
	    browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
     }
	
	@After
	public void teardown()
	{
		browser.close();
	}
	
	@Given("navigate the app url")
	public void navigate_the_app_url() {
	 page.navigate("http://127.0.0.1/orangehrm-2.5.0.2/index.php");
	}
	
	@When("enter the username" )
	public void enter_the_username() {
	 page.locator("[name='txtUserName']").fill("admin");
	}

	@When("enter the password")
	public void enter_the_password() {
		page.locator("[name='txtPassword']").fill("admin123");
	}


	
	@When("click on login")
	public void click_on_login() {
		page.locator("[name='Submit']").click();
	}

	@Then("verify welcomePage")
	public void verify_welcomePage() {
		String text = page.locator("xpath=/html/body/div[3]/ul/li[1]").textContent();
		System.out.println(text);
		if(text.equals("Welcome admin"))
		{
			System.out.println("welcomepage verified");
		}else {
			System.out.println(" welcomepage not verified");
		}
	}

	@When("click on logout")
	public void click_on_logout() {
		 page.locator("xpath=/html/body/div[3]/ul/li[3]/a").click();
	}
	
	@When("enter the username {string}" )
	public void enter_the_username(String username) {
	 page.locator("[name='txtUserName']").fill(username);
	}

	@When("enter the password {string}")
	public void enter_the_password(String password) {
		page.locator("[name='txtPassword']").fill(password);
	}

	
	
	
	/*
	//@before&@after  and  @beforeStep&@afterStep
	@Before
	public void setup()
	{
		playwright = Playwright.create();
	    browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
     }
	
	@After
	public void teardown()
	{
		browser.close();
	}
	
	@BeforeStep
	public void beforeStep(){
		System.out.println("beforestep");
	}
	
	@AfterStep
	public void afterStep(){
		System.out.println("Afterstep");
	}

@Given("navigate the app url")
public void navigate_the_app_url() {
 page.navigate("http://127.0.0.1/orangehrm-2.5.0.2/index.php");
}

@When("enter the username {string}" )
public void enter_the_username(String username) {
 page.locator("[name='txtUserName']").fill(username);
}

@When("enter the password {string}")
public void enter_the_password(String password) {
	page.locator("[name='txtPassword']").fill(password);
}

@When("click on login")
public void click_on_login() {
	page.locator("[name='Submit']").click();
}

@Then("verify welcomePage")
public void verify_welcomePage() {
	String text = page.locator("xpath=/html/body/div[3]/ul/li[1]").textContent();
	System.out.println(text);
	if(text.equals("Welcome admin"))
	{
		System.out.println("welcomepage verified");
	}else {
		System.out.println(" welcomepage not verified");
	}
}

@When("click on logout")
public void click_on_logout() {
	 page.locator("xpath=/html/body/div[3]/ul/li[3]/a").click();
}
*/
	
	
	
	
	
	/*
	//and n but keyword code
	
	@Given("open the firefox browser")
	public void open_the_firefox_browser() {
		Playwright	playwright = Playwright.create();
		Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
	     page = browser.newPage();
	}
		
	
	    

	@Given("navigate the app url")
	public void navigate_the_app_url() {
		page.navigate("http://127.0.0.1/orangehrm-2.5.0.2/index.php");
	}
	    
	

	@When("enter the username")
	public void enter_the_username() {
		page.locator("[name='txtUserName']").fill("admin");
		
	}
	   
	

	@When("enter the password")
	public void enter_the_password() {
		
		 page.locator("[name='txtPassword']").fill("admin123");
		
	}

	@When("click on login")
	public void click_on_login() {
		
		 page.locator("[name='Submit']").click();
	}
	
	   

	@Then("verify welcomePage")
	public void verify_welcome_page() {
		String text = page.locator("xpath=/html/body/div[3]/ul/li[1]").textContent();
		System.out.println(text);
		if(text.equals("Welcome admin"))
		{
			System.out.println("welcomepage verified");
		}else {
			System.out.println(" welcomepage not verified");
		}
	}
	
	@When("enter the invalid password")
	public void enter_the_invalid_password() {
		page.locator("[name='txtPassword']").fill("admin12");
		page.locator("[name='Submit']").click();
	}

	@When("login failed")
	public void login_failed() {
	   
		boolean loginvisible = page.locator("[name='txtUserName']").isVisible();
		Assert.assertTrue(loginvisible);
	}

	@When("user should see error messege")
	public void user_should_see_error_messege() {
		boolean invalidMsg = page.locator("xpath=//font[@color='Red']").isVisible();
		Assert.assertTrue(invalidMsg,"'invalid login' msg  not displayed");
		 System.out.println("'invalid login' msg is displayed");
		 
	}
*/


	
	
/*
 //using Background keyword
 
@Given("open the firefox browser")
public void open_the_firefox_browser() {
	Playwright	playwright = Playwright.create();
	Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
     page = browser.newPage();
   
}

@Given("navigate the app url")
public void navigate_the_app_url() {
	page.navigate("http://127.0.0.1/orangehrm-2.5.0.2/index.php");
}

@When("enter valid username and password")
public void enter_valid_username_and_password() {
	
	 page.locator("[name='txtUserName']").fill("admin");
	 page.locator("[name='txtPassword']").fill("admin123");
	 page.locator("[name='Submit']").click();
}

@Then("verified login successful")
public void verified_login_successful() {
	String text = page.locator("xpath=/html/body/div[3]/ul/li[1]").textContent();
	System.out.println(text);
	if(text.equals("Welcome admin"))
	{
		System.out.println("welcomepage verified");
	}else {
		System.out.println(" welcomepage not verified");
	}

   
}

@When("enter invalid username and password")
public void enter_invalid_username_and_password() {
	 page.locator("[name='txtUserName']").fill("admin");
	 page.locator("[name='txtPassword']").fill("admin");
	 page.locator("[name='Submit']").click();
	page.waitForTimeout(5000);
}

@Then("verified login failure")
public void verified_login_failure() {
	
	boolean invalidMsg = page.locator("xpath=//font[@color='Red']").isVisible();
   Assert.assertTrue(invalidMsg,"invalid login msg  not displayed");
}
*/

	
	
	
	/*
	 //login with datatable(asmap)
	 
	@Given("open the browser")
    public void open_the_browser() {
		Playwright	playwright = Playwright.create();
		Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
         page = browser.newPage();
	}

	@Given("navigate the app url")
    public void navigate_the_app_url() {
     page.navigate("http://127.0.0.1/orangehrm-2.5.0.2/index.php");
	}

	@When("enter the username" )
    public void enter_the_username(DataTable dataTable) {
		List<Map<String,String>> data = dataTable.asMaps();
		String username = data.get(0).get("username");
     page.locator("[name='txtUserName']").fill(username);
	}
	
	@When("enter the password")
    public void enter_the_password(DataTable dataTable) {
		List<Map<String,String>> data = dataTable.asMaps();
		String password = data.get(0).get("password");
		page.locator("[name='txtPassword']").fill(password);
	}
	
	@When("click on login")
    public void click_on_login() {
		page.locator("[name='Submit']").click();
	}
	
	@Then("verify welcomePage")
    public void verify_welcomePage() {
		String text = page.locator("xpath=/html/body/div[3]/ul/li[1]").textContent();
		System.out.println(text);
		if(text.equals("Welcome admin"))
		{
			System.out.println("welcomepage verified");
		}else {
			System.out.println(" welcomepage not verified");
		}
	}
	
	@When("click on logout")
    public void click_on_logout() {
		 page.locator("xpath=/html/body/div[3]/ul/li[3]/a").click();
	}
	*/
	
	
	
	/*
	 // login with datatable(aslist)
	 
	@Given("open the browser")
    public void open_the_browser() {
		Playwright	playwright = Playwright.create();
		Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
         page = browser.newPage();
	}

	@Given("navigate the app url")
    public void navigate_the_app_url() {
     page.navigate("http://127.0.0.1/orangehrm-2.5.0.2/index.php");
	}

	@When("enter the username" )
    public void enter_the_username(DataTable dataTable) {
		List<List<String>> data = dataTable.asLists();
		String username = data.get(0).get(0);
     page.locator("[name='txtUserName']").fill(username);
	}
	
	@When("enter the password")
    public void enter_the_password(DataTable dataTable) {
		List<List<String>> data = dataTable.asLists();
		String password = data.get(0).get(0);
		page.locator("[name='txtPassword']").fill(password);
	}
	
	@When("click on login")
    public void click_on_login() {
		page.locator("[name='Submit']").click();
	}
	
	@Then("verify welcomePage")
    public void verify_welcomePage() {
		String text = page.locator("xpath=/html/body/div[3]/ul/li[1]").textContent();
		System.out.println(text);
		if(text.equals("Welcome admin"))
		{
			System.out.println("welcomepage verified");
		}else {
			System.out.println(" welcomepage not verified");
		}
	}
	
	@When("click on logout")
    public void click_on_logout() {
		 page.locator("xpath=/html/body/div[3]/ul/li[3]/a").click();
	}
	*/

}
