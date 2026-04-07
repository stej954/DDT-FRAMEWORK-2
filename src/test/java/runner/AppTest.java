package runner;

import org.testng.Reporter;
import org.testng.annotations.Test;

import pagesra.CUSTOMERRA;
import utilsra.CONFIG;
import utilsra.EXCELFILES;

public class AppTest extends CONFIG{
	String input= "/Users/saitarunsagar/eclipse-workspace/DDT/DATAFILE/Book1.xlsx";
	String supp="/Users/saitarunsagar/eclipse-workspace/DDT/DATAFILE/supp.xlsx";
	String cus="/Users/saitarunsagar/eclipse-workspace/DDT/DATAFILE/cus.xlsx";
	@Test
	public void cust() throws Throwable {
		CUSTOMERRA cuss=new CUSTOMERRA(c);
		EXCELFILES xl=new EXCELFILES(input);
		int row_count=xl.rowCount("Sheet1")
;
	Reporter.log("number of roes:"+row_count,true);	
	for(int g=1;g<=row_count;g++) {
		String cname=xl.getCellData("Sheet1", g, 0);
		String add=xl.getCellData("Sheet1", g, 1);
		String city=xl.getCellData("Sheet1", g, 2);
		String country=xl.getCellData("Sheet1", g, 3);
		String cperson=xl.getCellData("Sheet1", g, 4);
		String cphone=xl.getCellData("Sheet1", g, 5);
		String mail=xl.getCellData("Sheet1", g, 6);
		String mobile=xl.getCellData("Sheet1", g, 7);
		String notes=xl.getCellData("Sheet1", g, 8);
		
		boolean resul=cuss.customer(cname, add, city, country, cperson, cphone, mail, mobile, notes);
		if(resul) {
			xl.setCelldata("Sheet1", g, 9, "pass", cus);
		}
		else {
			xl.setCelldata("Sheet1", g, 9, "fail", cus);
		}
	}
	
	}
}
