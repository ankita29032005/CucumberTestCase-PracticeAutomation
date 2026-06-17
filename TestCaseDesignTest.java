package stepDefination;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class TestCaseDesignTest {

    WebDriver driver;

    // ---------- Test Case 1 (Valid Login)

    @Given("User should open Chrome Browser")
    public void user_should_open_chrome_browser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @When("User should Enter url in Browser")
    public void user_should_enter_url_in_browser() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @When("User should Navigate Home Page")
    public void user_should_navigate_home_page() {
        System.out.println("Navigated to login page");
    }

    @When("Enter UserName and Password in Edit Box")
    public void enter_user_name_and_password_in_edit_box() {
        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
    }

    @When("Click On Login PushButton")
    public void click_on_login_push_button() {
        driver.findElement(By.id("submit")).click();
    }

    @Then("Message displayed Login Successfully")
    public void message_displayed_login_successfully() {
        String title = driver.getCurrentUrl();
        System.out.println("Login Success URL: " + title);
        driver.quit();
    }

    // ---------- Test Case 2 (Invalid Username)

    @When("User should Navigate to Home Page")
    public void user_should_navigate_to_home_page() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @When("Enter Invalid UserName and Valid Password in Edit Box")
    public void enter_invalid_user_name_and_valid_password_in_edit_box() {
        driver.findElement(By.id("username")).sendKeys("student123");
        driver.findElement(By.id("password")).sendKeys("Password123");
    }

    @Then("Error Message should be displayed")
    public void error_message_should_be_displayed() {
        String error = driver.findElement(By.id("error")).getText();
        System.out.println("Error: " + error);
    }

    @Then("Verify Error Message Text")
    public void verify_error_message_text() {
        String errorMessage = driver.findElement(By.id("error")).getText();
        Assert.assertEquals("Your username is invalid!", errorMessage);
        driver.quit();
    }

    // ---------- Test Case 3 (Invalid Password)

    @Given("User should Open Chrome Browser")
    public void user_should_open_chrome_browser_tc3() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @When("User should Enter Url in Browser")
    public void user_should_enter_url_in_browser_tc3() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }


    @Then("Verify Password Error Message Text")
    public void verify_password_error_message_text() {
        String errorMessage = driver.findElement(By.xpath("//div[@id='error']")).getText();
        Assert.assertEquals("Your password is invalid!", errorMessage);
        driver.quit();
    }
    
    

@When("Enter Valid Username and InValid Password in edit box")
public void enter_valid_username_and_in_valid_password_in_edit_box() {
	
	
	driver.findElement(By.id("username")).sendKeys("student");
    driver.findElement(By.id("password")).sendKeys("wrongPassword");
    driver.findElement(By.id("submit")).click();
	
	
	
}
}
