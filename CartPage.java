package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	WebDriver driver;
	
	@FindBy(xpath="//span[@id='nav-cart-count']")
	WebElement addToCart;
	
	@FindBy(xpath="//span[@id='a-autoid-8']//input[@name='submit.move-to-cart.32265d3f-b077-4db3-8d21-d317858ceea1']")
	WebElement cart;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clickAddToCart() {
		addToCart.click();
	}
	public void openCart() {
		cart.click();
	}
	
}
