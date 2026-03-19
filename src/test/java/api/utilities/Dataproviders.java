package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class Dataproviders {

	@DataProvider
	public String[][] getAllData() throws IOException {
		
		String path = System.getProperty("user.dir")+"\\testData\\datas.xlsx";
		XLUtility xl = new XLUtility(path);
		
		int rowCount = xl.getRowCount("updateUser");
		int cellCount = xl.getCellCount("updateUser", 1);
		
		String [] [] data = new String [rowCount-1][cellCount];
		
		for(int i=1;i<rowCount;i++) {
			
			for(int j=0;j<cellCount;j++) {
				data[i-1][j]=xl.getCellData("updateUser", i, j);
			}
			
		}
		
		return data;
		
	}
}
