package pagesra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LOGINRA {
	WebDriver a;
public LOGINRA(WebDriver b) {
	this.a=b;
	PageFactory.initElements(b,this);
}
@FindBy(xpath = "//input[@name='username']") WebElement username;
@FindBy(xpath="//input[@name='password']") WebElement password;
@FindBy(id="btnsubmit")WebElement submit;
public void login(String user,String pass) throws Throwable {
	Thread.sleep(2000);
	this.username.clear();
	Thread.sleep(2000);
	this.username.sendKeys(user);
	Thread.sleep(2000);
	this.password.clear();
	Thread.sleep(2000);
	this.password.sendKeys(pass);
	Thread.sleep(2000);
	this.submit.click();
}
}
