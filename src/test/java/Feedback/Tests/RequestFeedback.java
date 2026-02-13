package Feedback.Tests;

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
	import groovyjarjarantlr.collections.List;
	import io.restassured.RestAssured;
	import io.restassured.http.ContentType;
	import io.restassured.response.Response;

	public class RequestFeedback extends BaseTests{
		
		@Test()
		
		public void Request_Feedback_WithMandatoryFields() {
			
			HashMap<Object, Object> map = new HashMap<Object, Object>();
			
			HashMap<String, Object> map1 = new HashMap<>();
			map1.put("about", Arrays.asList("4d1e01a6-306f-4577-b523-91a68e6830db"));
			map1.put("to", Arrays.asList("05b23b4b-ab37-4b4a-b4ac-34cb7201aff0"));
			map1.put("request", "requesting feedback about self");
			map1.put("categories", "fe91c759b7b0828ef44f");
			
			
				requestSpec
			.body(map1)
			.when().post("https://durjaya.engagedly.com/feedback/v1/feedback_requests")

			.then().statusCode(201).log().all();
		}

	}

