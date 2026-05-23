package com.RCOEM_B4.Nagpur.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.RCOEM_B4.Nagpur.entity.student;
import com.RCOEM_B4.Nagpur.repository.StudentRepository;
import com.RCOEM_B4.Nagpur.service.StudentService;
@Service //we have Business logic .. mean model
public class ServiceImpl implements StudentService{
	@Autowired //Dependency ko inject karta hai
	StudentRepository studentRepository;
   @Override
   public List<student> getAllStudents(){
	   //TODO Auto-generated method stub
	   List<student> list=studentRepository.findAll();
	   return list;
   }
   @Override
   public student saveStudent(student student) {

       return studentRepository.save(student);
   }
   @Override
   public student getStudentById(int id) {

       return studentRepository.findById(id).get();
   }

   @Override
   public void deleteStudentById(int id) {

       studentRepository.deleteById(id);
   }
   
   
}
