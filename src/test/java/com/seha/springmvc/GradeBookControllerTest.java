package com.seha.springmvc;

import com.seha.springmvc.models.CollegeStudent;
import com.seha.springmvc.models.GradebookCollegeStudent;
import com.seha.springmvc.service.StudentAndGradeService;
import org.junit.jupiter.api.*;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.ModelAndViewAssert;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.web.servlet.ModelAndView;

import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;


@TestPropertySource("/application.properties")
@AutoConfigureMockMvc
@SpringBootTest
public class GradeBookControllerTest {

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private StudentAndGradeService studentAndGradeServiceMock;

    @BeforeEach
    public void beforeEach(){
        jdbc.execute(
                "insert into student(firstname,lastname,email_address) " +
                        "values ('Edward','Teach','teach@seha.com')"
        );
    }

    @DisplayName("Cleanup after Transaction")
    @AfterEach
    public void afterEach(){
        jdbc.execute("DELETE FROM student");
        jdbc.execute("ALTER TABLE student ALTER COLUMN ID RESTART WITH 1");
    }

    @Test
    public void getStudentsHttpRequest() throws Exception{
        CollegeStudent student1 = new GradebookCollegeStudent("Walter",
                "White",
                "white@seha.com");

        CollegeStudent student2 = new GradebookCollegeStudent("Hank",
                "Schrader",
                "schrader@seha.com");

        List<CollegeStudent> collegeStudents = Arrays.asList(student1,student2);

        when(studentAndGradeServiceMock.getGradeBook()).thenReturn(collegeStudents);

        assertIterableEquals(collegeStudents, studentAndGradeServiceMock.getGradeBook());

        MvcResult mvcResult = mockMvc.perform(
                MockMvcRequestBuilders.get("/"))
                .andReturn();

        ModelAndView mav = mvcResult.getModelAndView();

        Assertions.assertNotNull(mav);
        ModelAndViewAssert.assertViewName(mav, "index");
    }


}
