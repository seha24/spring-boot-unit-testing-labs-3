package com.seha.springmvc.service;


import com.seha.springmvc.models.CollegeStudent;
import com.seha.springmvc.repository.StudentDao;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
public class StudentAndGradeService {

    @Autowired
    private StudentDao studentDao;

    public void createStudent(String firstName, String lastName, String emailAddress){

        CollegeStudent student = new CollegeStudent(firstName,lastName,emailAddress);
        student.setId(0);

        studentDao.save(student);
    }


    public boolean checkIfStudentIsNull(int id) {

        Optional<CollegeStudent> student = studentDao.findById(id);

        if (student.isPresent())
        {
            return true;
        }

        return false;
    }

    public void deleteStudent(int id) {
        if (checkIfStudentIsNull(id))
        {
            studentDao.deleteById(id);
        }
    }

    public Iterable<CollegeStudent> getGradeBook() {
        return studentDao.findAll();
    }
}
