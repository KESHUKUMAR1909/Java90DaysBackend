package com.cfs.BootP01.service;


import com.cfs.BootP01.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public String getStudentData(){
       return studentRepo.getStudentData();
    }
}
