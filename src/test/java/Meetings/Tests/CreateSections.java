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
import TestComponent.TestContext;
import io.restassured.response.Response;

public class CreateSections extends BaseTests {

    // ================= DATE METHOD =================

    // ================= PAYLOAD BUILDER =================

    public Map<String, Object> buildMeetingPayload(String title) {

       

        Map<String, Object> body = new HashMap<>();

        body.put("title", title);
        return body;
    }

    // ================= COMMON API METHOD =================

    public Response createSection(Map<String, Object> body) {
    	
    	 String meetingId = (String) TestContext.get("meetingId");
        return  given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post( "https://durjaya.engagedly.com/calendar/v1/meetings/"+meetingId+"/sections")
                .then()
                .extract().response();
    }

    // ================= TEST CASES =================

    @Test(priority = 4)
    public void create_Section_with_MandatoryFields() {

        String sectionTitle =
                "product update meeting " + System.currentTimeMillis();

        Response response =
        		createSection(buildMeetingPayload(sectionTitle));

         response.then()
                .statusCode(201)
                .body("title", equalTo( sectionTitle));
       String sectionId =  response.path("id").toString();
       System.out.println(sectionId);
       TestContext.set("sectionId", sectionId);
       
    }
}

   