package Rewards.Tests;
import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.Arrays;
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

public class AwardPoints extends BaseTests{
	
	@Test(priority = 1)  // Awarding points with all the mandatory fields
	public void awardPoints1() {

	    Map<String, Object> discretionaryPoint = new HashMap<>();
	    
	    discretionaryPoint.put("giver_id", "4d1e01a6-306f-4577-b523-91a68e6830db");
	    discretionaryPoint.put("awarded_to", "e9a9ef11-5afc-41dd-a9dc-9176a7f1a1e7");
	    discretionaryPoint.put("shared_with", "ad1d0884-a798-480a-a993-a8f659702869");
	    discretionaryPoint.put("message", "sdv");
	    discretionaryPoint.put("notify_shared_with", false);

	    // points must be array → wrap it
	    discretionaryPoint.put("points", Arrays.asList(10));

	    Map<String, Object> body = new HashMap<>();
	    body.put("discretionary_point", discretionaryPoint);

	    requestSpec
	            .body(body)
	            .when()
	            .post("https://durjaya.engagedly.com/gamifications/v1/award_points")
	            .then()
	            .statusCode(200)
	            .log().all();
	

}
	@Test(priority = 2)  // Awarding points with all the mandatory fields
	public void awardPoints() {

	    Map<String, Object> discretionaryPoint = new HashMap<>();
	    
	    discretionaryPoint.put("giver_id", "4d1e01a6-306f-4577-b523-91a68e6830db");
	    discretionaryPoint.put("awarded_to", "e9a9ef11-5afc-41dd-a9dc-9176a7f1a1e7");
	    discretionaryPoint.put("shared_with", "ad1d0884-a798-480a-a993-a8f659702869");
	    discretionaryPoint.put("message", "sdv");
	    discretionaryPoint.put("notify_shared_with", false);

	    // points must be array → wrap it
	    discretionaryPoint.put("points", Arrays.asList(10));

	    Map<String, Object> body = new HashMap<>();
	    body.put("discretionary_point", discretionaryPoint);

	    requestSpec
	            .body(body)
	            .when()
	            .post("https://durjaya.engagedly.com/gamifications/v1/award_points")
	            .then()
	            .statusCode(200)
	            .log().all();
}}