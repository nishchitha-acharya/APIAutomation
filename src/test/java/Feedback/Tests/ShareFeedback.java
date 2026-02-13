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

public class ShareFeedback extends BaseTests{
	
	@Test()
	
	public void share_Feedback_With_MandatoryFields() {
		
		HashMap<Object, Object> map = new HashMap<Object, Object>();
		
		HashMap<String, Object> map1 = new HashMap<>();
		map1.put("about_users", Arrays.asList("05b23b4b-ab37-4b4a-b4ac-34cb7201aff0"));
		map1.put("feedback_type_id", 3851); // As integer
		map1.put("feedback", "hello my name is nishanth");
		map1.put("categories", "98c220b2e13ea5d22b66");
		map1.put("manager_anonymity", false); // As boolean
		//map1.put("other_users", "nish acharya"); // if required, not empty
		map1.put("other_users_anonymity", false);
		map1.put("about_user_anonymity", false);
		map1.put("manager_visibility", true);
		map1.put("about_user_visibility", false);
		
			requestSpec
		.body(map1)
		.when().post("https://durjaya.engagedly.com/feedback/v1/feedback")

		.then().statusCode(201).log().all();
	}

}
