package com.crud_fast.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.crud_fast.entity.Student;
import com.crud_fast.repository.StudentRepository;

@Service
public class Studentservice {
	private final StudentRepository studentRepository;

	public Studentservice(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public List<Student> findAll() {
		return studentRepository.findAll();
	}

	public Optional<Student> findById(Long id) {
		return studentRepository.findById(id);
	}

	public Student save(Student student) {
		student.setStudentId(null);
		return studentRepository.save(student);
	}

	public Optional<Student> update(Long id, Student student) {
		return studentRepository.findById(id).map(existing -> {
			existing.setFirstname(student.getFirstname());
			existing.setLastname(student.getLastname());
			existing.setEmail(student.getEmail());
			return studentRepository.save(existing);
		});
	}

	public boolean delete(Long id) {
		if (!studentRepository.existsById(id)) {
			return false;
		}

		studentRepository.deleteById(id);
		return true;
	}
}
