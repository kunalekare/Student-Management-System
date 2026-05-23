package com.RCOEM_B4.Nagpur.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.RCOEM_B4.Nagpur.entity.student;
import com.RCOEM_B4.Nagpur.service.StudentService;

@org.springframework.stereotype.Controller
public class Controller {
	@Autowired
	private StudentService service;
	@PostMapping("/students")
	public String savaStudent(@ModelAttribute("student") student student)
	{
		service.saveStudent(student);
		return "redirect:/students";
	}
	@GetMapping("/students/new")
	public String createStudentForm(Model model) {
		student student=new student();
		model.addAttribute("student",student);
		return "create-student";//HTML page
	}
	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable int id,
	                              Model model) {

	    model.addAttribute("student",
	            service.getStudentById(id));

	    return "edit-student";
	}
	@PostMapping("/students/{id}")
	public String updateStudent(@PathVariable int id,
	                            @ModelAttribute("student") student student,
	                            Model model) {

	    student existingStudent =
	            service.getStudentById(id);

	    existingStudent.setFirstName(student.getFirstName());
	    existingStudent.setLastName(student.getLastName());
	    existingStudent.setEmail(student.getEmail());

	    service.saveStudent(existingStudent);

	    return "redirect:/students";
	}
	@GetMapping("/students/{id}")
	public String deleteStudent(@PathVariable int id) {

	    service.deleteStudentById(id);

	    return "redirect:/students";
	}
	
	@GetMapping("/students")
	public String getAllStudents(Model model) {
		model.addAttribute("students",service.getAllStudents());
	    return "students";//HTML Page
	}
		
	@GetMapping("/home")
   public String home() {
	   //Home is not message....
	   //Home is VIEW ... 
	   //HTML page...home.html
	   return "Home";
   }
}
