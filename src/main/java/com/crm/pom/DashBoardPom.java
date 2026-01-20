package com.crm.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashBoardPom {

	@FindBy(xpath = "//p[text()='Assign Leave']")
    private WebElement Assign_leave;

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employename;
	@FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")
    private WebElement leaveType ;
	@FindBy(xpath = "//input[@class='oxd-input oxd-input--active']")
    private WebElement fromdate;
	@FindBy(xpath = "//input[@class='oxd-input oxd-input--active']")
    private WebElement todate;
	@FindBy(xpath = "//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']")
    private WebElement comment;
	@FindBy(xpath = "//button[@type='submit']")
    private WebElement Assign;

	
	

}
