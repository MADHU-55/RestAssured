package Github_api_Testing;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
public class CreateRepos_Post {
	public static void main(String args[]) {
		RestAssured.baseURI="https://api.github.com";
		String token=" ";
		String body="{\"name\": \"RestAssured\",\"description\": \"Created using GitHub REST API\" ,\"public\": \"false\"}";
		String ep_Createrepos="/user/repos";
		Response response=(Response) given().relaxedHTTPSValidation().header("Authorization","Bearer "+ token)
				.when()
			.header("Accept","application/vnd.github+json")
				.body(body)
				.post(ep_Createrepos);
		int StatusCode=response.getStatusCode();
		System.out.println(StatusCode);
		String StatusLine=response.getStatusLine();
		System.out.println(StatusLine);
		String JsonResponseData=response.getBody().asString();
		String JsonResponseData1=response.getBody().asPrettyString();
		System.out.println(JsonResponseData);
		System.out.println(JsonResponseData1);
	}
}
