package utilsra;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pagesra.LOGINRA;
import pagesra.LOGOUTRA;

public class CONFIG {
public static Properties con;
public static WebDriver c;
@BeforeMethod
public void setup() throws Throwable, IOException {
	con=new Properties();
	con.load(new FileInputStream("./PROPERTY/ENVIRONMEN.PROPERTIES"));
	if(con.getProperty("browser").equalsIgnoreCase("chrome")) {
		c=new ChromeDriver();
		LOGINRA log =new LOGINRA(c);
		c.get(con.getProperty("url"));
		c.manage().window().maximize();
		c.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		c.manage().deleteAllCookies();
		log.login("admin", "master")
	;}
}
@AfterMethod
public void tearra() {
	LOGOUTRA logout=new LOGOUTRA(c);
	logout.logout();
	c.quit();
}
}

