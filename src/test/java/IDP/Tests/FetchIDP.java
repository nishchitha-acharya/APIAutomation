package IDP.Tests;

import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.ExtentListeners;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class FetchIDP extends BaseTests {

	@Test(priority = 13) // Fetch all IDP's
	public void fetchAllIdp() {

		// RestAssured.given()
		// .header("cookie", "advaya="+cookieValue) // Correct cookie format
		Response response = requestSpec.queryParam("owner_key", "4d1e01a6-306f-4577-b523-91a68e6830db")
				.queryParam("scope", "employee").queryParam("stats", "true").queryParam("page", 1).when()
				.get("https://durjaya.engagedly.com/growth/v1/development-plans").then()

				.statusCode(200).log().all().extract().response();
		ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
		ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());

	}

	@Test(priority = 14) // Fetch single IDP
	public void fetchSingleIdp() {

		// RestAssured.given()
		// .header("cookie", "advaya="+cookieValue) // Correct cookie format
		System.out.println(idpId);
		Response response=given().spec(requestSpec).queryParam("owner_key", "4d1e01a6-306f-4577-b523-91a68e6830db")
				.queryParam("scope", "employee").queryParam("stats", "true").when()
				.get("https://durjaya.engagedly.com/growth/v1/development-plans/" + idpId).then().statusCode(200)
				.body("id", equalTo(Integer.parseInt(idpId))).body("title", equalTo(idpTitle)).extract().response();
		ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
		ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());

	}

	@Test(priority = 10)
	public void searchAndSortDevelopmentPlans() {

		// String baseUrl = "https://durjaya.engagedly.com/growth/v1/development-plans";
		String idpTitle = "Team Building and Empowerment";
		Response response = given().spec(requestSpec).queryParam("owner_key", "4d1e01a6-306f-4577-b523-91a68e6830db")
				.queryParam("stats", true).queryParam("scope", "employee").queryParam("page", 1)
				.queryParam("search", idpTitle) // 🔍 Search
				.when().get("https://durjaya.engagedly.com/growth/v1/development-plans").then().log().all()
				.statusCode(200).extract().response();

		System.out.println("============================");
		List<String> expected = Arrays.asList(idpTitle);
		response.then().body("data.development_plans.title", equalTo(expected));
		ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
		ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());

		
	}

}