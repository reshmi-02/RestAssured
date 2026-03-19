package api.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {
	String path;

	public FileInputStream fi;

	public FileOutputStream fo;

	public Workbook wb;

	public Sheet sheet;

	public Row row;

	public Cell cell;

	DataFormatter format = new DataFormatter();

	public XLUtility(String path) {
		this.path = path;
	}

	public int getRowCount(String sheetname) throws IOException {

		fi = new FileInputStream(path);

		wb = new XSSFWorkbook(fi);

		sheet = wb.getSheet(sheetname);

		int rowcount = sheet.getPhysicalNumberOfRows();

		wb.close();
		fi.close();

		return rowcount;
	}

	public int getCellCount(String sheetname, int rownum) throws IOException {

		fi = new FileInputStream(path);

		wb = new XSSFWorkbook(fi);

		sheet = wb.getSheet(sheetname);

		row = sheet.getRow(rownum);

		int cellcount = row.getPhysicalNumberOfCells();

		wb.close();
		fi.close();
		return cellcount;
	}

	public String getCellData(String sheetname, int rownum, int cellnum) throws IOException {

		fi = new FileInputStream(path);

		wb = new XSSFWorkbook(fi);

		sheet = wb.getSheet(sheetname);

		row = sheet.getRow(rownum);

		cell = row.getCell(cellnum);

		String data = format.formatCellValue(cell);

		wb.close();
		fi.close();

		return data;
	}
	
	public void setCellData(String sheetname , int rownum , int cellnum , String data) throws IOException {
		
		File f = new File(path);
		
		if(f.exists()) { //if file not exist then create a new file 
			wb= new XSSFWorkbook();
			fo = new FileOutputStream(path);
			wb.write(fo);
		}
		
		fi = new FileInputStream(path);

		wb = new XSSFWorkbook(fi);

		if(wb.getSheetIndex(sheetname)==-1) {//if sheet not exist then create a new sheet 
			
			wb.createSheet(sheetname);
			sheet = wb.getSheet(sheetname);
		}
		
		if(sheet.getRow(rownum)==null) {
			sheet.createRow(rownum);
			row =sheet.getRow(rownum);
		}
		
		cell=row.createCell(cellnum);
		cell.setCellValue(data);
		wb= new XSSFWorkbook();
		fo = new FileOutputStream(path);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
		
		
	}

}
