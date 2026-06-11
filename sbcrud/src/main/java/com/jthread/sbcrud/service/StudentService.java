package com.jthread.sbcrud.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.jthread.sbcrud.model.Student;

public interface StudentService {
	
	public Student saveStudent(Student student);
	public Student getStudentById(int id);
	public Student updateStudent(int id,Student student);
	public void deleteStudent(int id);
	
	public List<Student> getStudentsByName(String name);
	public Student getStudentByNameAndAge(String name,int age);
	
	public List<Student>  listStudent();
	public Page<Student> listStudentPage(int page, int size);
	public Page<Student> listStudentPageSorted(int page,int size,String sortBy, String sortDir);
	
}
