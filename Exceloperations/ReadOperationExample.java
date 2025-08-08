package com.Exceloperations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadOperationExample {

	public static void main(String[] args) throws IOException {

		//Identify the Excel in your System
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\src\\com\\Exceloperations\\TestData.xlsx");

		//Identify the workbook in the excel
		XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);

		//Identify the sheets in the workbook
		XSSFSheet workbookSheet=excelWorkbook.getSheet("Sheet2");

		//Identify the rows in the sheet
		XSSFRow sheetOfRow=workbookSheet.getRow(7);

		//Identify the cells in the row
		XSSFCell rowOfCell=sheetOfRow.getCell(5);

		String testData=rowOfCell.getStringCellValue();
		System.out.println(testData);

	}

}
