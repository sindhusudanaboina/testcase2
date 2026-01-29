package com.test.ViewAllEmployees;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class ViewAllEmployeesTest {

    @Test
    public void TC_EMP_GET_01_ViewAllEmployees() {

        baseURI = "http://localhost:8080";

        given()
            .when()
                .get("/employees")
            .then()
                .statusCode(200)
                .body("$", not(empty()));

        System.out.println("Employees fetched successfully");
    }
}
