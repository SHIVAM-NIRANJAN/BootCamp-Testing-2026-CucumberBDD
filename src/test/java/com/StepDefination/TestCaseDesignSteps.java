package com.StepDefination;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class TestCaseDesignSteps {

	public WebDriver driver;

	@Given("User should open Chrome Browser")
	public void user_should_open_chrome_browser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@When("User should enter URL in Chrome")
	public void user_should_enter_url_in_chrome() {
		driver.get("https://www.saucedemo.com/");
	}

	@When("User should navigate to Home Page")
	public void user_should_navigate_to_home_page() {

		driver.navigate().refresh();
		String title = driver.getTitle();
		System.out.println("Home Page Title : "+title);
		Assert.assertEquals("Swag Labs", title);

	}

	@When("Enter Username and Password in Edit Box")
	public void enter_username_and_password_in_edit_box() {
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
	}

	@When("Click On Login PushButton")
	public void click_on_login_push_button() {
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
	}

	@Then("Message displayed Swag Labs Successfully")
	public void message_displayed_swag_labs_successfully() {
		System.out.println("User Opened Swag Labs Successfylly..");
	}

	@Then("Place hand over on Sauce Labs Backpack item and Click")
	public void place_hand_over_on_sauce_labs_backpack_item_and_click() {

		WebElement backpackItem = driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']"));
		Actions actions = new Actions(driver);
		actions.moveToElement(backpackItem).click().perform();

	}

	@Then("Click on Add to Cart PushButton")
	public void click_on_add_to_cart_push_button() {

		WebElement cartButton = driver.findElement(By.xpath("//a[@class='shopping_cart_link']"));
		Actions action = new Actions(driver);
		action.moveToElement(cartButton).click().perform();
		
	}

	@Then("Click on Continue Shopping PushButton")
	public void click_on_continue_shopping_push_button() {

		driver.findElement(By.xpath("//button[@id='continue-shopping']")).click();

	}

	@Then("User Should Place hand over on Sauce Labs Bike Light item")
	public void user_should_place_hand_over_on_sauce_labs_bike_light_item() {

		WebElement bikeLight = driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light']"));
		Actions action = new Actions(driver);
		action.moveToElement(bikeLight).click().perform();

	}

	@Then("Click on Checkout")
	public void click_on_checkout() {

		driver.findElement(By.xpath("//button[@id='checkout']")).click();

	}

	@Then("User Should Quite Swag Labs Application")
	public void user_should_quite_swag_labs_application() {

		driver.quit();

	}

}