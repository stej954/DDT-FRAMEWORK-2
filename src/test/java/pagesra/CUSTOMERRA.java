package pagesra;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class CUSTOMERRA {
	WebDriver a;

public CUSTOMERRA(WebDriver b) {
	this.a=b;
	PageFactory.initElements(b, this);
}
@FindBy(linkText ="Customers")WebElement click_cus;
@FindBy(xpath="(//*[@data-phrase='AddLink'])[1]")WebElement click_plus;
@FindBy(id = "x_Customer_Number")WebElement cap_cnumb;
@FindBy(id="x_Customer_Name")WebElement enter_cname;
@FindBy(id="x_Address")WebElement enter_suppadd;
@FindBy(id ="x_City")WebElement enter_suppcity;
@FindBy(id="x_Country")WebElement enter_country;
@FindBy(id = "x_Contact_Person")WebElement enter_suppcontact;
@FindBy(id="x_Phone_Number")WebElement enter_phone;
@FindBy(id="x__Email")WebElement enter_mai;
@FindBy(id = "x_Mobile_Number")WebElement enter_mobilenumb;
@FindBy(id="x_Notes")WebElement enter_note;
@FindBy(id="btnAction")WebElement send_keysok;
@FindBy(xpath = "//button[normalize-space()='OK!']")WebElement click_ok1;
@FindBy(xpath="(//button[starts-with(text(),'OK')])[6]")WebElement click_alerok;
//@FindBy(xpath="//input[@id='psearch']")WebElement enter_search;
@FindBy(xpath = "//span[@data-caption='Search']")WebElement seach_pan;
@FindBy(xpath="//input[@id='psearch']")WebElement enter_search;
@FindBy(xpath="//button[@id='btnsubmit']")WebElement button_smt;
@FindBy(id="tbl_a_customerslist") 
WebElement tablee;

public boolean customer(String cname, String add, String city, String country, String contact, String phone,
		String mail,String mobile, String notes) throws InterruptedException {
	WebDriverWait mywait=new WebDriverWait(a, Duration.ofSeconds(10));
	mywait.until(ExpectedConditions.visibilityOf(click_cus));
	this.click_cus.click();
	mywait.until(ExpectedConditions.visibilityOf(click_plus));
	this.click_plus.click();
	mywait.until(ExpectedConditions.visibilityOf(cap_cnumb));
	String expected_name=this.cap_cnumb.getAttribute("value");
	this.enter_cname.sendKeys(cname);
	this.enter_suppadd.sendKeys(add);
this.enter_suppcity.sendKeys(city);
this.enter_country.sendKeys(country);
this.enter_suppcontact.sendKeys(contact);
this.enter_phone.sendKeys(phone);
this.enter_mai.sendKeys(mail);
this.enter_mobilenumb.sendKeys(mobile);
this.enter_note.sendKeys(notes);
Thread.sleep(2000);
this.send_keysok.sendKeys(Keys.ENTER);
Thread.sleep(2000);
this.click_ok1.click();
Thread.sleep(2000);
this.click_alerok.click();
Thread.sleep(2000);
if(!this.enter_search.isDisplayed()) 
	this.seach_pan.click();
	this.enter_search.clear();
	this.enter_search.sendKeys(expected_name);
	this.enter_search.click();
	Thread.sleep(2000);
	String actual=a.findElement(By.xpath("//table[@id='tbl_a_customerslist']/tbody/tr[1]/td[5]/div/span/span")).getText();
	Reporter.log(expected_name+"  "+actual);
if(expected_name.equals(actual)) {
	return true;
}
else {
	return false;
}
}
}