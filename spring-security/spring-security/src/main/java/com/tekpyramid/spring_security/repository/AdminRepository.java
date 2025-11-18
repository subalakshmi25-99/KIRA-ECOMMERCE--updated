package com.tekpyramid.spring_security.repository;


import com.tekpyramid.spring_security.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, String> {

}

