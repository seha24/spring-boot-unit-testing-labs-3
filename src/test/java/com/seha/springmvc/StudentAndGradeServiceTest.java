package com.seha.springmvc;

import com.seha.springmvc.models.CollegeStudent;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@TestPropertySource("/application.properties")
public class StudentAndGradeServiceTest {

    @Test
    public void createStudentService(){

        studentService.createStudent("Edward","Teach","teach@seha.com");
        CollegeStudent student = studentDao.findEmailAddress("teach@seha.com");

        assertEquals("teach@seha.com", student.getEmailAddress(), "find by email");
    }

}
