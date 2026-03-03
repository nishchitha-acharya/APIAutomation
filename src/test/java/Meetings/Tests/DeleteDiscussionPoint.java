package Meetings.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.ExtentListeners;
import TestComponent.TestContext;
import io.restassured.response.Response;

public class DeleteDiscussionPoint extends BaseTests {

    // ================= DATE METHOD =================

	@Test(priority=21)
	public void delete_discussion_point()
   
	{
		String sectionId = (String) TestContext.get("sectionId");
		String discussionPointID = (String) TestContext.get("discussionPointID");
		 String meetingId = (String) TestContext.get("meetingId");
	    Response response= given()
	         .spec(requestSpec)
	         .when()
	         .delete("https://durjaya.engagedly.com/calendar/v1/meetings/"+meetingId+"/sections/"+sectionId+"/discussion_points/"+discussionPointID)
	         .then()
	         .statusCode(204).extract().response();
	
			 
    }


	@Test(priority=22)
	public void deleting_discussion_point_doesnt_exist()
   
	{
	Response response= given()
	         .spec(requestSpec)
	         .when()
	         .delete("https://durjaya.engagedly.com/calendar/v1/meetings/92348/sections/20654/discussion_points/63081")
	         .then()
	         .statusCode(404).extract().response();
	
			 
    }

    // ================= TEST CASES =================


   
}
