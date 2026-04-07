package pagesra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LOGOUTRA {
	WebDriver a;
public LOGOUTRA(WebDriver b) {
	this.a=b;
PageFactory.initElements(b, this);	
}
@FindBy(id="logout")WebElement logoutbutton;
public void logout() {
	this.logoutbutton.click();
}
}
