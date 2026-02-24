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
import io.restassured.response.Response;

public class DeleteSection extends BaseTests {

    // ================= DATE METHOD =================

	@Test(priority=22)
	public void delete_section()
   
	{
	         given()
	         .spec(requestSpec)
	         .when()
	         .delete("https://durjaya.engagedly.com/calendar/v1/meetings/"+meetingId+"/sections/"+sectionId)
	         .then()
	         .statusCode(204).extract().response();
	
			 
    }


	   
}
