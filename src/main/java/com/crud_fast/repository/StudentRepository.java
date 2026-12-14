package com.crud_fast.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.crud_fast.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long>{

}
