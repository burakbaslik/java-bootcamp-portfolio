package com.burakbaslik.spring_data_jpa.services.impl;

import com.burakbaslik.spring_data_jpa.dto.DtoCourse;
import com.burakbaslik.spring_data_jpa.dto.DtoStudent;
import com.burakbaslik.spring_data_jpa.dto.DtoStudentIU;
import com.burakbaslik.spring_data_jpa.entity.Course;
import com.burakbaslik.spring_data_jpa.entity.Student;
import com.burakbaslik.spring_data_jpa.repository.StudentRepository;
import com.burakbaslik.spring_data_jpa.services.IStudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements IStudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public DtoStudent saveStudent(DtoStudentIU student) {
        DtoStudent dtoStudent = new DtoStudent();
        Student student1 = new Student();
        BeanUtils.copyProperties(student, student1);
        Student dbStudent = studentRepository.save(student1);
        BeanUtils.copyProperties(dbStudent,dtoStudent);
        return dtoStudent;

    }

    @Override
    public List<DtoStudent> getAllStudents() {
        List<DtoStudent> dtoStudents = new ArrayList<>();
        List<Student> students = studentRepository.findAllStudent();
        for (Student student : students) {
            DtoStudent dtoStudent = new DtoStudent();
            BeanUtils.copyProperties(student,dtoStudent);
            dtoStudents.add(dtoStudent);
        }
        return dtoStudents;
    }

    @Override
    public DtoStudent getStudentById(Integer id) {

        DtoStudent dtoStudent = new DtoStudent();
        Optional<Student> optional = studentRepository.findById(id);
        if(!optional.isPresent()){
            return null;
        }

        Student dbstudent = optional.get();
        BeanUtils.copyProperties(dbstudent,dtoStudent);

        if(dbstudent.getCourses() != null && !dbstudent.getCourses().isEmpty()){
            for (Course course : dbstudent.getCourses()) {
                DtoCourse dtoCourse = new DtoCourse();
                BeanUtils.copyProperties(course,dtoCourse);
                dtoStudent.getCourses().add(dtoCourse);
            }
        }
        return dtoStudent;

        /*DtoStudent dtoStudent = new DtoStudent();
        Optional<Student> studentOptional = studentRepository.findStudentById(id);
        if(studentOptional.isPresent()){
            Student student = studentOptional.get();
            BeanUtils.copyProperties(student,dtoStudent);
        }

        return dtoStudent;*/
    }

    @Override
    public void deleteStudentById(Integer id) {
        studentRepository.deleteById(id);
    }

    @Override
    public DtoStudent updateStudent(Integer id, DtoStudentIU student) {
        DtoStudent dtoStudent = new DtoStudent();
        Optional<Student> optional = studentRepository.findById(id);
        if(optional.isPresent()){
            Student student1 = optional.get();
            student1.setFirstName(student.getFirstName());
            student1.setLastName(student.getLastName());
            student1.setDateOfBirth(student.getDateOfBirth());

            Student updated = studentRepository.save(student1);
            BeanUtils.copyProperties(updated,dtoStudent);
            return dtoStudent;
        }
        return null;
    }


}
