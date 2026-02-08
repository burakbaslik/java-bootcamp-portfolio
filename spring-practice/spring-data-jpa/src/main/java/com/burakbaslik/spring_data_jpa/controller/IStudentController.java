package com.burakbaslik.spring_data_jpa.controller;

import com.burakbaslik.spring_data_jpa.dto.DtoStudent;
import com.burakbaslik.spring_data_jpa.dto.DtoStudentIU;
import com.burakbaslik.spring_data_jpa.entity.Student;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface IStudentController {
    public DtoStudent saveStudent(DtoStudentIU student);
    public List<DtoStudent> getAllStudents();
    public DtoStudent getStudentById(@PathVariable int id);
    public void deleteStudentById(@PathVariable int id);
    public DtoStudent updateStudent(Integer id, @RequestBody DtoStudentIU student);
}
