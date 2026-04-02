package RestGitLibrary;
import com.ExcelUtility.RestAssured.ReadExcelData;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RestGitLib_POST {
	String filePath = "C://Users//madhusudhan.s1//Desktop//TestData_RA.xlsx";
	Response response;
    public RestGitLib_POST(){
		RestAssured.baseURI="https://api.github.com";
		String token="";
		String body= ReadExcelData.getCellData(filePath,"Sheet1",1,3);
		String ep_Createrepos= ReadExcelData.getCellData(filePath,"Sheet1",1,2);
	       response= given().relaxedHTTPSValidation().header("Authorization","Bearer "+ token)
				.when()
			.header("Accept","application/vnd.github+json")
				.body(body)
				.post(ep_Createrepos);
}
    public int Post_Status() {
    	return response.getStatusCode();
    }
    public String Status_Line() {
    	return response.getStatusLine();
    }
    
public String Response_Body() {
	 return response.getBody().asString();
}
}
