package com.fuib.rutherford.controller;

import com.fuib.rutherford.config.JsonReader;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
class ProfessorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final JsonReader jsonReader = new JsonReader();

    @Test
    void shouldReturnProfessorById() throws Exception {
        String expectedJson = jsonReader.fromFile("professor");
        mockMvc.perform(get("/professors/{id}", 1))
                .andExpect(status().isOk())
                .andExpect(content().json(expectedJson));
    }

    @Test
    @Transactional
    void shouldCreateProfessor() throws Exception {
        String requestJson = jsonReader.fromFile("post-professor");
        MvcResult result =mockMvc.perform(post("/professors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$[0].name").value("Jack Black"))
                .andExpect(jsonPath("$[0].email").value("jbc@oxford.edu"))
                .andExpect(jsonPath("$[0].departmentId").value(1))
                .andExpect(jsonPath("$[0].department").value("IT"))
                .andExpect(jsonPath("$[0].id").isNumber())
                .andReturn();

        String responseJson=result.getResponse().getContentAsString();
        Integer professorId = JsonPath.read(responseJson, "$[0].id");

        mockMvc.perform(get("/professors/{id}", professorId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(professorId));

        mockMvc.perform(delete("/professors/{id}", professorId))
                .andExpect(status().isOk());

        mockMvc.perform(get("/professors/{id}", professorId))//ще раз перевіряємо, що професора видалили
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

    }

    @Test
    @Transactional
    void shouldReturnUpdatedProfessor() throws Exception {

        String createProfessorJson = """
            {
                "name": "John Before Update",
                "email": "john.before@oxford.edu",
                "departmentId": 3
            }
            """;

        MvcResult createResult = mockMvc.perform(post("/professors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createProfessorJson))
                .andExpect(status().isCreated())
                .andReturn();

        Integer professorId = JsonPath.read(
                createResult.getResponse().getContentAsString(),
                "$[0].id"
        );

        String requestJson = jsonReader.fromFile("put-professor");
        MvcResult responseJson = mockMvc.perform(put("/professors/{professorId}", professorId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("John After Update"))
                .andExpect(jsonPath("$[0].email").value("john.after@oxford.edu"))
                .andExpect(jsonPath("$[0].departmentId").value(1))
                .andExpect(jsonPath("$[0].department").value("IT"))
                .andExpect(jsonPath("$[0].id").value(professorId))
                .andReturn();

    }
}

