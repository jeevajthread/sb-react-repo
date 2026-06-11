package com.jthread.sbcrud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.jthread.sbcrud.exception.StudentNotFoundException;
import com.jthread.sbcrud.model.Student;
import com.jthread.sbcrud.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student saveStudent(Student student) {

		return studentRepository.save(student);
	}

	

	@Override
	public Student getStudentById(int id) {
		/*
		 * Optional<Student> optContainer = studentRepository.findById(id); if
		 * (optContainer.isPresent()) { return optContainer.get(); } else { throw new
		 * StudentNotFoundException("Student Not Found"); }
		 */

		return studentRepository.findById(id).
				orElseThrow(()->new StudentNotFoundException("Student Not Found with id "+id));
	}

	@Override
	public Student updateStudent(int id, Student student) {
		Student dbStudent= studentRepository.findById(id)
				.orElseThrow(()->new StudentNotFoundException("Student Not Found with id "+id));
		dbStudent.setName(student.getName());
		dbStudent.setAge(student.getAge());
		return studentRepository.save(dbStudent);
		
	}

	@Override
	public void deleteStudent(int id) {
		Student student= studentRepository.findById(id).
		orElseThrow(()->new StudentNotFoundException("Student Not Found with id "+id));
		studentRepository.delete(student);

	}

	@Override
	public List<Student> getStudentsByName(String name) {
		// TODO Auto-generated method stub
		return studentRepository.findByName(name);
	}

	@Override
	public Student getStudentByNameAndAge(String name, int age) {
		// TODO Auto-generated method stub
		return studentRepository.findByNameAndAge(name, age);
	}
	@Override
	public List<Student> listStudent() {

		return studentRepository.findAll();
	}

	@Override
	public Page<Student> listStudentPage(int page, int size) {
		
		return studentRepository.findAll(PageRequest.of(page, size));
	}



	@Override
	public Page<Student> listStudentPageSorted(int page, int size, String sortBy, String sortDir) {
		Sort sort = sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending() :
			Sort.by(sortBy).descending();
		return studentRepository.findAll(PageRequest.of(page, size,sort));
	}

	

}
