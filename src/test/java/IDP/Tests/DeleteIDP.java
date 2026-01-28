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
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteIDP extends BaseTests{
	
	@Test(priority = 10) // Creating IDP with all the mandatory fields
	public void deleteIdp() {

		 given()
         .spec(requestSpec)
         .when()
         .delete("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId)
         .then()
         .statusCode(204);

    
	} 
	@Test(priority =11)
	public void deleteIdp1() {

		 given()
        .spec(requestSpec)
        .when()
        .delete("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId1)
        .then()
        .statusCode(204);

   
	} 
	

}
