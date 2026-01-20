package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")

	private WebElement add_plus;

	@FindBy(xpath = "//div[@class='oxd-select-wrapper']")

	private WebElement userRole;

	@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")

	private WebElement status;

	@FindBy(xpath = "//input[@type='password']")

	private WebElement password;

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")

	private WebElement employee_name;

	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")

	private WebElement username;

	@FindBy(xpath = "(//input[@type='password'])[2]")

	private WebElement confirm_password;

	@FindBy(xpath = "//button[@type='submit' and text()=' Save ']")

	private WebElement save;

    

	public AdminPom(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}



	public WebElement Add_plus() {

		return add_plus;

	}



	public WebElement UserRole() {

		return userRole;

	}



	public WebElement Status() {

		return status;

	}



	public WebElement Password() {

		return password;

	}



	public WebElement Employee_name() {

		return employee_name;

	}



	public WebElement Username() {

		return username;

	}





	public WebElement Confirm_password() {

		return confirm_password;

	}



	public WebElement Save() {

		return save;

	}



}
