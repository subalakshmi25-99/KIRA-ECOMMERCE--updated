package com.tekpyramid.spring_security.repository;


import com.tekpyramid.spring_security.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {

}
