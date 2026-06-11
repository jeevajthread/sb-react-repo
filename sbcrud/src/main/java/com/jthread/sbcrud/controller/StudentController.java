package com.jthread.sbcrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.jthread.sbcrud.model.Student;
import com.jthread.sbcrud.service.StudentService;

@RestController
@RequestMapping("/sc")
@CrossOrigin(origins = "http://localhost:5173/")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	//get post put delete
	
	@PostMapping("/save")
	public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
		
		return new ResponseEntity<Student>( studentService.saveStudent(student),HttpStatus.CREATED);
	}
	@GetMapping("/list")
	public List<Student> listStudent(){
		return studentService.listStudent();
	}
    

	@GetMapping("/get/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable("id") int id) {
		System.out.println("Update........");
		//return studentService.getStudentById(id);
		return new ResponseEntity<Student>(studentService.getStudentById(id),HttpStatus.OK);
	}
	@PutMapping("/update/{id}")
		public Student updateStudent(@PathVariable("id") int id,@RequestBody Student student) {
		return  studentService.updateStudent(id, student);
	}
	@DeleteMapping("/delete/{id}")
	public String deleteStudent(@PathVariable("id") int id) {
		studentService.deleteStudent(id);
		return "Deleted Successfully";
	}
	
	@GetMapping("/getStudentsByName")
	public List<Student> getStudentsByName(@RequestParam("name") String name){
		return studentService.getStudentsByName(name);
	}

	
	@GetMapping("/getStudentByNameAndAge")
	public Student getStudentByNameAndAge(@RequestParam("name") String name,
			@RequestParam("age")	int age) {
		return studentService.getStudentByNameAndAge(name, age);
	}
	@GetMapping("/lpage")
	public Page<Student> listStudentPage(@RequestParam(name="page",defaultValue ="0" ) int page,
			@RequestParam(name="size",defaultValue ="10" ) int size) {
		return studentService.listStudentPage(page, size);
		
	}
	@GetMapping("/lpageSorted")
	public Page<Student> listStudentPageSorted(@RequestParam(name="page",defaultValue ="0" ) int page,
			@RequestParam(name="size",defaultValue ="10" ) int size,
			@RequestParam(name="sortBy",defaultValue ="name" ) String sortBy,
			@RequestParam(name="sortDir",defaultValue ="asc" ) String sortDir) {
		return studentService.listStudentPageSorted(page, size, sortBy, sortDir);
	}
   
}
