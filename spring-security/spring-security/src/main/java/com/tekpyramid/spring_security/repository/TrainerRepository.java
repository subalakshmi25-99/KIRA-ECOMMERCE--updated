package com.tekpyramid.spring_security.repository;


import com.tekpyramid.spring_security.entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainerRepository extends JpaRepository<Trainer, String> {

}
