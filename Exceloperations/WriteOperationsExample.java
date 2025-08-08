package com.Exceloperations;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteOperationsExample {
public static void main(String[] args) throws IOException {
	
	//Identify the Excel in your System
			FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\src\\com\\Exceloperations\\TestData.xlsx");

			//Identify the workbook in the excel
			XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
	
			XSSFSheet workbookSheet=excelWorkbook.createSheet("java");
			
			XSSFRow sheetOfRow=workbookSheet.createRow(9);
			
			XSSFCell rowOfCell=sheetOfRow.createCell(9);
			
			rowOfCell.setCellValue("Testing");
			
			FileOutputStream saveExcelFile=new FileOutputStream("C:\\\\Users\\\\M RAMA CHENNAREDDY\\\\Desktop\\\\10 AM Batch\\\\CoreJavaPrograms\\\\src\\\\com\\\\Exceloperations\\\\TestData.xlsx");
			excelWorkbook.write(saveExcelFile);

}
}
