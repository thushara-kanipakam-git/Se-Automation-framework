package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest			//Inheritance Concept
{
	@Test
	public void testvalidation()
	{
		LoginPage loginPage = new LoginPage(driver);
		loginPage.Username("admin@yourstore.com");
		loginPage.pwd("admin");
		loginPage.login();
		//String s = driver.getTitle();
		System.out.println("Title is" +driver.getTitle());
		//Assert.assertEquals(driver.getTitle(), "Just a moment...");
		//Assert.assertEquals(driver.getTitle(), "Just a moment...");
	}
		
	/*@Test
		public void check()
		{
		Assert.assertEquals(driver.getTitle(), "Just a moment...");
		}*/
		
}

