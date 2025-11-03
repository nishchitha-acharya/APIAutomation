package IDP.Tests;
import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.ExtentListeners;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class CreateIDP extends BaseTests{
	
	
	@Test(priority = 1) // Creating IDP with all the mandatory fields
	public void createIdp() {
		
		
		idpTitle = "Learn automation"  + System.currentTimeMillis();
	
		HashMap<String, String> data1 = new HashMap<String, String>();
		data1.put("title", idpTitle);
		data1.put("start_date", "Jul 30, 2025");
		data1.put("end_date", "Jul 30, 2025");
		
	 	Response response = 
	    given().spec(requestSpec)
	 			
		.body(data1)
		
		.when()
		.post("https://durjaya.engagedly.com/growth/v1/development-plans")
		
	
		
		.then()

		.body("title", equalTo(idpTitle))
		.statusCode(201).extract().response();

	 	idpId = response.path("id").toString();
	 	System.out.println(idpId);
	 	
	 	ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
	    ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
	} 
	
	@Test(priority = 2) // mandatory field validation
	public void mandatoryValidation() {

		HashMap<String, String> data1 = new HashMap<String, String>();
		data1.put("title", "");
		data1.put("start_date", "");
		data1.put("end_date", "");
	    Response response = requestSpec
        .body(data1)
        .when()
        .post("https://durjaya.engagedly.com/growth/v1/development-plans")
        .then()
        .statusCode(422)
        .body("error_code", equalTo("ValidationError"))
        .body("errors[0].messages.errors[0].message", equalTo("can't be blank"))
        .log().all().extract().response();
	
	ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
    ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
		
	
	}
	@Test(priority = 3) // with special character 
	public void withSpecialCharacters() {
		

		HashMap<String, String> data1 = new HashMap<String, String>();
		data1.put("title", "!@#$%^&*P_PLKkkf!@#$%*(OW:?<M??nw>;");
		data1.put("start_date", "Jul 30, 2025");
		data1.put("end_date", "Jul 30, 2025");

	 	Response response1= requestSpec.body(data1)

				.when().post("https://durjaya.engagedly.com/growth/v1/development-plans").then()
				.body("title", equalTo("!@#$%^&*P_PLKkkf!@#$%*(OW:?<M??nw>;"))
				.statusCode(201).extract().response();
	 	idpId1 = response1.path("id").toString();
				        
	} 
	

	
}
