package com.fuib.rutherford.controller;

import com.fuib.rutherford.RutherfordApplication;
import com.fuib.rutherford.config.CommonTestConfig;
import com.fuib.rutherford.repository.DepartmentRepository;
import com.fuib.rutherford.repository.ProfessorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@AutoConfigureJsonTesters
@WebMvcTest({ProfessorController.class, DepartmentController.class})
@ContextConfiguration(classes = {RutherfordApplication.class, CommonTestConfig.class})
@Import(CommonTestConfig.class)
public abstract class BaseWebMvcTest {

    public static final String JSON_PATH = "/json/repository/%s.json";

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    @Autowired
    private JacksonTester<Object> jacksonTester;

    @Autowired
    protected ProfessorRepository professorRepository;

    @Autowired
    protected DepartmentRepository departmentRepository;

    @BeforeEach
    void resetMocks() {
        Mockito.reset(professorRepository, departmentRepository);
    }

    protected <T> T fromJsonToEntity(String fileName, Class<T> clazz) throws IOException {
        Object parsed = jacksonTester.readObject(JSON_PATH.formatted(fileName));
        return objectMapper.convertValue(parsed, clazz);
    }

    protected String fromEntityToJson(String fileName) throws IOException {
        Object parsedString = jacksonTester.readObject(JSON_PATH.formatted(fileName));
        return jacksonTester.write(parsedString).getJson();
    }
}