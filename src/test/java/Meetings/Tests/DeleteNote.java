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

public class DeleteNote extends BaseTests {

    // ================= DATE METHOD =================

	@Test(priority=18)
	public void delete_note()
   
	{
		  String noteId= (String) TestContext.get("noteId");
	         given()
	         .spec(requestSpec)
	         .when()
	         .delete("https://durjaya.engagedly.com/calendar/v1/meetings/notes/"+noteId)
	         .then()
	         .statusCode(204).extract().response();
	
			 
    }


	@Test(priority=18)
	public void deleting_note_doesnt_exist()
   
	{
	          given()
	         .spec(requestSpec)
	         .when()
	         .delete("https://durjaya.engagedly.com/calendar/v1/meetings/notes/18324")
	         .then()
	         .statusCode(404).extract().response();
	
			 
    }

    // ================= TEST CASES =================


   
}
