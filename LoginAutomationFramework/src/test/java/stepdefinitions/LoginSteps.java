package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import utils.BaseClass;

public class LoginSteps extends BaseClass {

@Given("user opens browser")
public void open(){
launchBrowser();
}

@When("user enters valid username and password")
public void valid(){
driver.findElement(By.id("username")).sendKeys("admin");
driver.findElement(By.id("password")).sendKeys("admin123");
driver.findElement(By.id("login")).click();
}

@When("user enters invalid username and password")
public void invalid(){
driver.findElement(By.id("username")).sendKeys("wrong");
driver.findElement(By.id("password")).sendKeys("wrong");
driver.findElement(By.id("login")).click();
}

@When("user leaves username empty")
public void emptyUser(){
driver.findElement(By.id("login")).click();
}

@When("user leaves password empty")
public void emptyPass(){
driver.findElement(By.id("username")).sendKeys("admin");
driver.findElement(By.id("login")).click();
}

@Then("user should login successfully")
public void success(){
System.out.println("Login success");
}

@Then("error message should display")
public void error(){
System.out.println("Error shown");
closeBrowser();
}

@Then("validation message should display")
public void validation(){
System.out.println("Validation shown");
closeBrowser();
}

@Given("user logged in")
public void logged(){
launchBrowser();
}

@When("user clicks logout")
public void logout(){
System.out.println("Logout clicked");
}

@Then("user should logout successfully")
public void logoutSuccess(){
System.out.println("Logout success");
closeBrowser();
}
}
