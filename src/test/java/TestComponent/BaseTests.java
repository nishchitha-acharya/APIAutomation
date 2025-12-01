package TestComponent;

import java.io.FileInputStream;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseTests {
	protected String cookieValue;
	protected RequestSpecification requestSpec;
<<<<<<< HEAD
=======
	
>>>>>>> 69b88c8cffebecf4f42ca89582a6500e31c9cbdd
	public static String CourseID;
	public static String idpId;
	public static String idpId1;
	public static String idpTitle;  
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
