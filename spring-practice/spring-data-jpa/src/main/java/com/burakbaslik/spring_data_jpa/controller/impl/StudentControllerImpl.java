package com.burakbaslik.spring_data_jpa.controller.impl;

import com.burakbaslik.spring_data_jpa.controller.IStudentController;
import com.burakbaslik.spring_data_jpa.dto.DtoStudent;
import com.burakbaslik.spring_data_jpa.dto.DtoStudentIU;
import com.burakbaslik.spring_data_jpa.entity.Student;
import com.burakbaslik.spring_data_jpa.services.IStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/student")
public class StudentControllerImpl implements IStudentController {

    @Autowired
    private IStudentService studentService;

    @PostMapping(path = "/save")
    @Override
    public DtoStudent saveStudent(@RequestBody DtoStudentIU student) {
        return studentService.saveStudent(student);
    }

    @GetMapping(path = "/list")
    @Override
    public List<DtoStudent> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping(path = "/list/{id}")
    @Override
    public DtoStudent getStudentById(@PathVariable(name = "id") int id) {
        return studentService.getStudentById(id);
    }

    @DeleteMapping("/delete/{id}")
    @Override
    public void deleteStudentById(@PathVariable(name = "id") int id) {
        studentService.deleteStudentById(id);
    }

    @PutMapping("/put/{id}")
    @Override
    public DtoStudent updateStudent(@PathVariable(name = "id") Integer id, @RequestBody DtoStudentIU student) {
        return studentService.updateStudent(id,student);
    }


}
