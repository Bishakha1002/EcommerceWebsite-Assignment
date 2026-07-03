package com.testcases;

import org.testng.annotations.Test;

import com.base.BaseClass;
import com.pages.LoginPage;
import com.utility.ReadConfig;

public class LoginTest extends BaseClass {
	@Test
	public void LoginTest() {
		ReadConfig config=new ReadConfig();
		LoginPage login=new LoginPage(driver);
		login.clickAccountList();
		login.enterEmail(config.getUsername());
		login.clickAccountList();
		login.enterPassword(config.getPassword());
		login.clickSignIn();
	}
}
