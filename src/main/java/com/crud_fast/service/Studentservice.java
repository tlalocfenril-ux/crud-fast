package com.crud_fast.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud_fast.entity.Student;
import com.crud_fast.repository.StudentRepository;

@Service

public class Studentservice {
	@Autowired
	StudentRepository studentRepository;


	public List<Student> getStudent(){
		return studentRepository.findAll();
	}

	public Optional<Student> getStudent(Long id) {
		return studentRepository.findById(id);
	}

	public void saveOrUpdate(Student student){
	studentRepository.save(student);
	}

	public void delete(Long id ){
		studentRepository.deleteById(id);
	}

}
