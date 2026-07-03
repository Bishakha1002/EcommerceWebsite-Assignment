package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	WebDriver driver;
	@FindBy(xpath="//span[@id='nav-link-accountList-nav-line-1']")
	WebElement accountList;
	
	@FindBy(xpath="//input[@id='ap_email_login']")
	WebElement email;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement ContinueButton;
	
	@FindBy(xpath="//input[@id='ap_password']")
	WebElement password;
	
	
	@FindBy(xpath="//input[@id='signInSubmit']")
	WebElement signInButton;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	public void clickAccountList() {
		accountList.click();
	}
	public void enterEmail(String mail) {
		email.sendKeys(mail);
	}
	public void clickContinue() {
		ContinueButton.click();
	}
	public void enterPassword(String pass) {
		password.sendKeys(pass);
	}
	public void clickSignIn() {
		signInButton.click();
	}
}
