package com.example.demo.integration;

import io.restassured.module.mockmvc.RestAssuredMockMvc;
import io.restassured.http.ContentType;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static io.restassured.module.mockmvc.RestAssuredMockMvc.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TaskControllerRestAssuredIT {

    @Autowired
    MockMvc mockMvc;

    @BeforeEach
    void setup() {
        RestAssuredMockMvc.mockMvc(mockMvc);
    }

    @Test
    void createTask_restAssured() {
        given()
                .contentType(ContentType.JSON)
                .body("""
                    {
                         "title":"Task title",
                         "description":"Task description",
                         "status":"OPEN",
                         "dueDate":"2026-03-01T12:00:00Z"
                     }
                """)
                .when()
                .post("/api/tasks")
                .then()
                .statusCode(200)
                .body("taskId", notNullValue())
                .body("title", equalTo("Task title"));
    }

    @Test
    void validationFailure_restAssured() {
        given()
                .contentType(ContentType.JSON)
                .body("{}")
                .when()
                .post("/api/tasks")
                .then()
                .statusCode(400);
    }
}

