package Utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import ConstantsData.ConstantsData;

public class FetchDataFromExcel {
	
	public static String getDataFromExcel(int x,int y) throws IOException
	{
		FileInputStream fs=new FileInputStream(ConstantsData.Excel_Path);
		XSSFWorkbook workbook=new XSSFWorkbook(fs);
		XSSFSheet sheet=workbook.getSheetAt(0);
		XSSFCell val=sheet.getRow(x).getCell(y);
		String URL=val.toString();
		return URL;
		
}
	public static void writeCustomerIDToExcel(String customerID) throws IOException {
	 XSSFWorkbook workbook;
	 
	    FileInputStream fs = new FileInputStream(ConstantsData.Excel_ID1);
	    workbook = new XSSFWorkbook(fs);
	    fs.close();

	    XSSFSheet sheet = workbook.getSheetAt(0);
	    int lastRow = sheet.getLastRowNum() + 1; // Add to next row
	    sheet.createRow(lastRow).createCell(0).setCellValue(customerID);

	    FileOutputStream fos = new FileOutputStream(ConstantsData.Excel_ID1);
	    workbook.write(fos);
	    fos.close();
	    workbook.close();

	    System.out.println("Customer ID stored in Excel successfully!");
	}
	 
	 
	}
	 

