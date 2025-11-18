package com.tekpyramid.spring_security.service;

import com.google.common.collect.Lists;

import com.tekpyramid.spring_security.dto.TrainerDTO;
import com.tekpyramid.spring_security.entity.AppUser;
import com.tekpyramid.spring_security.entity.Role;
import com.tekpyramid.spring_security.entity.Trainer;
import com.tekpyramid.spring_security.repository.RoleRepository;
import com.tekpyramid.spring_security.repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class TrainerServiceImpl implements TrainerService {

    private final TrainerRepository trainerRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public String registerTrainer(TrainerDTO trainerDto) {

        log.info("service logic for registering trainer started");

        Trainer trainer = Trainer.builder()
                .trainerId(trainerDto.getTrainerId())
                .trainerName(trainerDto.getTrainerName())
                .trainerTechnology(trainerDto.getTrainerTechnology())
                .build();

        AppUser appUser = AppUser.builder()
                .username(trainerDto.getTrainerId())
                .password(passwordEncoder.encode(trainerDto.getPassword()))
                .roles(Lists.newArrayList())
                .build();

        Role roleTrainer = roleRepository.findByRoleName("ROLE_TRAINER").orElseThrow(()->new RuntimeException("Data not found in the database"));

        roleTrainer.getAppUsers().add(appUser);
        appUser.getRoles().add(roleTrainer);

        return trainerRepository.save(trainer).getTrainerId();
    }



}
