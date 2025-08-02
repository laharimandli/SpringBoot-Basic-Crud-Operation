package com.bunny.StudentPro.service;

import com.bunny.StudentPro.model.StudentInfo;
import com.bunny.StudentPro.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService{

    @Autowired
    private StudentRepo srepo;

    public List<StudentInfo> getAllStudents() {
        return srepo.findAll();
    }

    public StudentInfo getStudent(int studId) {
        return srepo.findById(studId).orElse(new StudentInfo());
    }

    public List<StudentInfo> search(String keyword) {
        return srepo.findByStudNameContainingOrAddressContaining(keyword,keyword);
    }

    public void addStudent(StudentInfo studentInfo) {
        srepo.save(studentInfo);
    }

    public void updateStudent(StudentInfo studentInfo) {
        srepo.save(studentInfo);

    }

    public void deleteStudent(int studId) {
        srepo.deleteById(studId);
    }
}
