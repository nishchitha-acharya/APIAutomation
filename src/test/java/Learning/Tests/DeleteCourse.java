package Learning.Tests;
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

public class DeleteCourse extends BaseTests {
	@Test(priority = 7) 
	public void deleteCourse() {

		 given()
         .spec(requestSpec)
         .when()
         .delete("https://durjaya.engagedly.com/learning/v1/courses/"+CourseID)
         .then()
         .statusCode(204);

    
	} 
	/*@Test(priority = 8)
	public void deleteCourse1() {

		 given()
        .spec(requestSpec)
        .when()
        .delete("https://durjaya.engagedly.com/learning/v1/courses"+CourseID)
        .then()
        .statusCode(422);

   
	} */
	

}
