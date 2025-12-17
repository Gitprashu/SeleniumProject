package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {
	public static void main(String []args) throws   IOException{
		 FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Properties.xlsx");
		 Workbook wb =  WorkbookFactory.create(fis);
		 Sheet sh = wb.getSheet("sheet1");
		 int row = sh.getPhysicalNumberOfRows();
		 int colom = sh.getRow(0).getPhysicalNumberOfCells();
		 System.out.println("Row : "+row);
		 System.out.println("colom : "+colom);
}
}
