package com.RCOEM_B4.Nagpur.service;

import java.util.List;
import com.RCOEM_B4.Nagpur.entity.student;

//Interface is the special type of class whose,
//methods are -> Public +abstract
//Variable are -> public+static+Final
public interface StudentService  //Model
{
    public List<student> getAllStudents();
    public student saveStudent(student student);
    student getStudentById(int id);
    void deleteStudentById(int id);
}



//now i want to make the service for insert new Student Give the code 