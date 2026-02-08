package com.burakbaslik.spring_data_jpa.services;

import com.burakbaslik.spring_data_jpa.dto.DtoStudent;
import com.burakbaslik.spring_data_jpa.dto.DtoStudentIU;
import com.burakbaslik.spring_data_jpa.entity.Student;

import java.util.List;

public interface IStudentService {
    public DtoStudent saveStudent(DtoStudentIU student);
    public List<DtoStudent> getAllStudents();
    public DtoStudent getStudentById(Integer id);
    public void deleteStudentById(Integer id);
    public DtoStudent updateStudent(Integer id, DtoStudentIU student);
}
