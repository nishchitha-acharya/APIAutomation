package TestComponent;

import java.io.FileInputStream;

import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseTests {
	protected String cookieValue;
	protected RequestSpecification requestSpec;

	

	public static String idpId;
	public static String idpId1;
	public static String idpTitle; 
	public static String milestoneID;
	public static String CourseID;
	//-------------------------Meetings Variable----------------------//
	
	public static String meetingId;
	public static String sectionId;
	public static String  discussionPointID;
	public static String  noteId;
	public static String ratingId;
	public static Properties prop;
	
	//public static String baseUrl ;
	
	@BeforeClass
	public void TestBase() throws IOException
	{
		
		prop = new Properties();
		FileInputStream fl = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\java\\Test\\data\\IDP.properties");
		
		prop.load(fl);
		String url = prop.getProperty("url");
	//	String baseUrl = prop.getProperty("BaseUrl");
		
		
		String email = prop.getProperty("email");
		String password = prop.getProperty("password");
		
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("user[user_name]", email);
		data.put("user[password]", password);
		
	    Response loginResponse = RestAssured.
	    		given().contentType(ContentType.JSON).body(data)
				.post(url);
		 cookieValue = loginResponse.getCookie("advaya");
		
		 requestSpec = RestAssured.given()
	                .header("Cookie", "advaya=" + cookieValue)
	                .contentType(ContentType.JSON);
		 
		
		
	}
	
}
