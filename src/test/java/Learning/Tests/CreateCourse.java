package Learning.Tests;

import TestComponent.BaseTests;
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


public class CreateCourse extends BaseTests

{
	@Test(priority = 1)
	public void createCourse() {
		
		HashMap<String, String> course = new HashMap<String, String>();
		course.put("title", "Time Management Course");
<<<<<<< HEAD
		Response response = requestSpec
		        .body(course)
		        .when()
		        .post("https://durjaya.engagedly.com/learning/v1/courses")
		        .then()
		        .statusCode(201).extract().response();

		  CourseID = response.path("data.id").toString();
		    System.out.println(CourseID);
=======
		 
	Response response =requestSpec
           .body(course)
       .when()
           .post("https://durjaya.engagedly.com/learning/v1/courses")
       .then()
           .statusCode(201).extract().response();
   CourseID = response.path("data.id").toString();
	System.out.println(CourseID);
	
	
>>>>>>> 69b88c8cffebecf4f42ca89582a6500e31c9cbdd

}
	@Test(priority = 2)
	public void createCourseWithoutTitle() {
		
		HashMap<String, String> course = new HashMap<String, String>();
		course.put("title", "");
		   requestSpec
           .body(course)
       .when()
           .post("https://durjaya.engagedly.com/learning/v1/courses")
       .then()
           .statusCode(422);
}
	@Test(priority = 3)
	public void createCourseWithDescription() {
		
		HashMap<String, String> course = new HashMap<String, String>();
		course.put("title", "Time Management Course");
		course.put("description", "Time Management Course description");
		course.put("tags", "Learning");
		   requestSpec
           .body(course)
       .when()
           .post("https://durjaya.engagedly.com/learning/v1/courses")
       .then()
           .statusCode(201);

}
	
/*	@Test(priority = 4)
	public void createCourseWithAllFields() {
		
		HashMap<String, String> course = new HashMap<String, String>();
		course.put("title", "Time Management Course");
		course.put("description", "Time Management Course description");
		   requestSpec
           .body(course)
       .when()
           .post("https://durjaya.engagedly.com/learning/v1/courses")
       .then()
           .statusCode(201); 
}*/
}
