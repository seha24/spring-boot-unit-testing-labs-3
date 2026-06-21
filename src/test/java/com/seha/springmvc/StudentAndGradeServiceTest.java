package com.seha.springmvc;

import com.seha.springmvc.models.CollegeStudent;
import com.seha.springmvc.repository.StudentDao;
import com.seha.springmvc.service.StudentAndGradeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@TestPropertySource("/application.properties")
public class StudentAndGradeServiceTest {

    @Autowired
    private StudentAndGradeService studentService;

    @Autowired
    private StudentDao studentDao;

    @Test
    public void createStudentService(){

        studentService.createStudent("Edward","Teach", "teach@seha.com");

        CollegeStudent student = studentDao.findByEmailAddress("teach@seha.com");

        assertEquals("teach@seha.com", student.getEmailAddress(), "find by email");
    }

}
