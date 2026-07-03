package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {
	WebDriver driver;
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	WebElement searchBox;
	
	@FindBy(xpath="//input[@id='nav-search-submit-button']")
	WebElement seachButton;
	
	@FindBy(xpath="//div[@id='sc-saved-32265d3f-b077-4db3-8d21-d317858ceea1']//img[contains(@class,'sc-product-image')]")
	WebElement firstProduct;
	
	public SearchPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void enterProduct(String product) {
		searchBox.clear();
		searchBox.sendKeys(product);
	}
	public void clickSearch() {
		seachButton.click();
	}
	public void openFirstProduct() {
		firstProduct.click();
	}
}
