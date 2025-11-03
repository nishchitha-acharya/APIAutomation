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
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateMilestone extends BaseTests{

	
	@Test(priority=4)
	public void createMilestone()
	{
		HashMap<String , String> map = new HashMap<String, String>();
		map.put("description", "milestone!");
	
		
		given().spec(requestSpec)
		.body(map)
		.when()
		.post("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId+"/milestones")
		.then()
		.statusCode(201)
		.body("description", equalTo("milestone!"))
		.log().all();
		
	}
	public void createMilestoneWithSpecialCharacter()
	{
		HashMap<String , String> map = new HashMap<String, String>();
		map.put("description", "@#$%^&*()_+_");
	
		
		given().spec(requestSpec)
		.body(map)
		.when()
		.post("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId+"/milestones")
		.then()
		.statusCode(201)
		.body("description", equalTo("milestone!"));
		
	}
	
}
