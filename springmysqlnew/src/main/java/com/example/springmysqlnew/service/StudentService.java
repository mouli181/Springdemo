package com.example.springmysqlnew.service;

import com.example.springmysqlnew.model.Student;
import com.example.springmysqlnew.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository sturepo;

    public List<Student> getstudents() {
        return sturepo.findAll();
    }
}
