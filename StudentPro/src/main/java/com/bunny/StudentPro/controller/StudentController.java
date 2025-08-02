package com.bunny.StudentPro.controller;

import com.bunny.StudentPro.model.StudentInfo;
import com.bunny.StudentPro.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService sservice;

    @GetMapping("/getStudents")
    public List<StudentInfo> getAllStudents() {
        return sservice.getAllStudents();
    }
    @GetMapping("/getStudent/{studId}")
    public StudentInfo getStudent(@PathVariable int studId){
        return sservice.getStudent(studId);
        }

    @GetMapping("/StudentInfo/keyword/{keyword}")
    public List<StudentInfo> searchByKeyword(@PathVariable("keyword") String keyword){
        return sservice.search(keyword);

    }

    @PostMapping("/addstudent")
    public StudentInfo addStudent(@RequestBody StudentInfo studentInfo){
        sservice.addStudent(studentInfo);
        return sservice.getStudent(studentInfo.getStudId());
    }

    @PutMapping("/updatestudent")
    public StudentInfo updateStudent(@RequestBody StudentInfo studentInfo){
        sservice.updateStudent(studentInfo);
        return sservice.getStudent(studentInfo.getStudId());

    }

    @DeleteMapping("/deletestudent/{studId}")
    public String deleteStudent(@PathVariable int studId){
        sservice.deleteStudent(studId);
        return "Deleted record"+studId;
    }




}
