package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseTest;

public class LoginPage //extends BaseTest
{
	private WebDriver driver;
	//WebDriver driver = new ChromeDriver();
	
	private By un = By.id("Email");
	private By pwd = By.className("password");
	private By login = By.xpath("//button[contains(text(),'Log in')]");
	
	
	public LoginPage(WebDriver driver)				//Constructor
	{
		this.driver = driver;
	}
	
	public void Username(String username)
	{
		driver.findElement(un).sendKeys(username);
	}
	
	public void pwd(String password)
	{
		driver.findElement(pwd).sendKeys(password);
	}
	
	public void login()
	{
		driver.findElement(login).click();
	}
}
