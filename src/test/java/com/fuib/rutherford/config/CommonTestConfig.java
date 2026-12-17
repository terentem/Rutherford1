package com.fuib.rutherford.config;

import com.fuib.rutherford.mapper.DepartmentMapper;
import com.fuib.rutherford.mapper.ProfessorMapper;
import com.fuib.rutherford.repository.DepartmentRepository;
import com.fuib.rutherford.repository.ProfessorRepository;
import com.fuib.rutherford.service.DepartmentService;
import com.fuib.rutherford.service.ProfessorService;
import org.mapstruct.factory.Mappers;
import org.mockito.Mockito;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.MockMvcBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.ObjectMapper;

@TestConfiguration
public abstract class CommonTestConfig {

    @Bean
    public MockMvcBuilderCustomizer mockMvcCustomizer() {
        return builder -> builder.alwaysDo(MockMvcResultHandlers.print());
    }

    @Bean
    public JsonMapperBuilderCustomizer jacksonCustomizer() {
        return builder -> builder.enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
    }

    @Bean
    public ProfessorRepository professorRepository() {
        return Mockito.mock(ProfessorRepository.class);
    }

    @Bean
    public DepartmentRepository departmentRepository() {
        return Mockito.mock(DepartmentRepository.class);
    }

    @Bean
    public ProfessorMapper professorMapper() {
        return Mappers.getMapper(ProfessorMapper.class);
    }

    @Bean
    public DepartmentMapper departmentMapper() {
        return Mappers.getMapper(DepartmentMapper.class);
    }

    @Bean
    public DepartmentService departmentService(DepartmentRepository departmentRepository,
                                               DepartmentMapper departmentMapper) {
        return new DepartmentService(departmentRepository, departmentMapper);
    }

    @Bean
    public ProfessorService professorService(ProfessorRepository professorRepository,
                                             ProfessorMapper professorMapper,
                                             DepartmentService departmentService,
                                             DepartmentMapper departmentMapper) {
        return new ProfessorService(professorRepository, professorMapper, departmentService, departmentMapper);
    }
}
