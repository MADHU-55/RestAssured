package RestGit_Test;
import com.ExcelUtility.RestAssured.ReadExcelData;
import org.testng.annotations.Test;
import RestGitLibrary.RestGitLib_POST;
import junit.framework.Assert;
public class Git_API_Test {
	RestGitLib_POST crud=new RestGitLib_POST();
	String filePath = "C://Users//madhusudhan.s1//Desktop//TestData_RA.xlsx";
  @Test
  public void Git_test() {
	  double status=Double.parseDouble(ReadExcelData.getCellData(filePath,"Sheet1",1,4));
	  int expected_status=(int) status;
	  int actual_status=crud.Post_Status();
	  Assert.assertEquals(expected_status,actual_status);
	  String  actual_stline=crud.Status_Line();
	  System.out.println(actual_stline);
	  String  actual_body=crud.Status_Line();
	  System.out.println(actual_body);
  }
}
