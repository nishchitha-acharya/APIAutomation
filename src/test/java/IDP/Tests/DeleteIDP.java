package IDP.Tests;
import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.ExtentListeners;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteIDP extends BaseTests{
	
	@Test(priority = 15) // Creating IDP with all the mandatory fields
	public void deleteIdp() {

		Response response= given()
         .spec(requestSpec)
         .when()
         .delete("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId)
         .then()
         .statusCode(204).extract().response();
		  ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
		    ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());

    
	} 
	@Test(priority =16)
	public void deleteIdp1() {

		Response response =	 given()
        .spec(requestSpec)
        .when()
        .delete("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId1)
        .then()
        .statusCode(204).extract().response();
		ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
	    ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());

   
	} 
	

}
