package Learning.Tests;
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

public class CreateCourse extends BaseTests {
	
	@Test
	public void createCourse()
	{
		HashMap<Object, Object> map = new HashMap<Object, Object>();
		map.put("title", "course");
		requestSpec.body(map).when().post("https://durjaya.engagedly.com/learning/v1/courses").then().statusCode(201);
	
		
	}

}
