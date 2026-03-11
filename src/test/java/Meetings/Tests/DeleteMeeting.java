package Meetings.Tests;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.TestContext;

public class DeleteMeeting extends BaseTests {
	
	
	@Test(priority=32)
	public void delete_note()
   
	{
		  
		  String meetingId = (String) TestContext.get("meetingId");

	         given()
	         .spec(requestSpec)
	         .when()
	         .delete("https://durjaya.engagedly.com/calendar/v1/meetings/"+meetingId)
	         .then()
	         .statusCode(204).extract().response();
	
			 
    }

}
