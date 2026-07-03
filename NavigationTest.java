package com.testcases;

import org.testng.annotations.Test;

import com.base.BaseClass;
import com.pages.CartPage;
import com.pages.SearchPage;
import com.utility.WindowUtility;

public class NavigationTest extends BaseClass {
	@Test
	public void searchAndAddProduct() {
		SearchPage search = new SearchPage(driver);
		CartPage cart = new CartPage(driver);
		
		search.enterProduct("iphone");
		search.clickSearch();
		search.openFirstProduct();
		WindowUtility.switchToNewWindow(driver);
		cart.clickAddToCart();
		cart.openCart();
	}
}
