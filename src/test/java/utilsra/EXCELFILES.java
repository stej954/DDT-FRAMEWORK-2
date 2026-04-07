package utilsra;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class EXCELFILES {
    XSSFWorkbook wb;

    // Constructor: Needs to match the class name OR rename class to ExcelFileUtil
    public EXCELFILES(String ExcelPath) throws Throwable {
        FileInputStream fi = new FileInputStream(ExcelPath);
        wb = new XSSFWorkbook(fi);
    }

    public int rowCount(String Sheetname) {
        return wb.getSheet(Sheetname).getLastRowNum();
    }

    public String getCellData(String sheetname, int row, int column) {
        String data = "";
        Cell cell = wb.getSheet(sheetname).getRow(row).getCell(column);
        
        if (cell.getCellType() == CellType.NUMERIC) {
            int celldata = (int) cell.getNumericCellValue();
            data = String.valueOf(celldata);
        } else {
            data = cell.getStringCellValue();
        }
        return data;
    }

    public void setCelldata(String sheetname, int row, int column, String status, String writePath) throws Throwable {
        XSSFSheet ws = wb.getSheet(sheetname);
        XSSFRow rowNum = ws.getRow(row);
        XSSFCell cell = rowNum.createCell(column);
        cell.setCellValue(status);

        XSSFCellStyle style = wb.createCellStyle();
        XSSFFont font = wb.createFont();
        font.setBold(true);
        style.setFont(font);

        if (status.equalsIgnoreCase("Pass")) {
            style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
            style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        } else if (status.equalsIgnoreCase("Fail")) {
            style.setFillForegroundColor(IndexedColors.RED.getIndex());
            style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        }
        
        cell.setCellStyle(style);
        
        FileOutputStream fo = new FileOutputStream(writePath);
        wb.write(fo);
        // fo.close(); // Good practice to close the stream
    }

    
    }

