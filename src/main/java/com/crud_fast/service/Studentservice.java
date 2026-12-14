package com.crud_fast.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud_fast.entity.Student;
import com.crud_fast.repository.StudentRepository;

@Service

public class Studentservice {
	@Autowired
	StudentRepository studentRepository;

	public List<Student> findAll() {
		return studentRepository.findAll();
	}
}
