package com.jthread.sbcrud.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jthread.sbcrud.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
	//native query , JPQL
	public List<Student> findByName(String name);
	public Student findByNameAndAge(String name ,int age);
	/*
	// Find the count of students
	@Query("SELECT COUNT(s) FROM Student s")
	int countStudents();

	@Query("SELECT s FROM Student s ORDER BY s.name ASC")
	List<Student> findAllStudentsWithCustomSorting();

	@Query("SELECT e FROM Student e WHERE e.name LIKE :startsWith%")
	List<Student> findStudentsWithNameStartingWith(@Param("startsWith") String startsWith);
*/
	@Query(value = "SELECT COUNT(*) FROM student", nativeQuery = true)
	int countStudents();
	@Query(value = "SELECT * FROM student ORDER BY name ASC", nativeQuery = true)
	List<Student> findAllStudentsWithCustomSorting();
	@Query(value = "SELECT * FROM student WHERE name LIKE CONCAT(:startsWith, '%')", nativeQuery = true)
	List<Student> findStudentsWithNameStartingWith(@Param("startsWith") String startsWith);


}
