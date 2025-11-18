package com.tekpyramid.spring_security;


import com.google.common.collect.Lists;

import com.tekpyramid.spring_security.entity.Admin;
import com.tekpyramid.spring_security.entity.AppUser;
import com.tekpyramid.spring_security.entity.Role;
import com.tekpyramid.spring_security.repository.AdminRepository;
import com.tekpyramid.spring_security.repository.AppUserRepository;
import com.tekpyramid.spring_security.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@RequiredArgsConstructor
public class SpringSecurityApplication {
    private final AdminRepository adminRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    private final AppUserRepository appUserRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityApplication.class, args);
	}
    @Bean
    public CommandLineRunner commandLineRunner() {

        return args->{

            Role student = Role.builder().roleName("ROLE_STUDENT").build();
            Role employee = Role.builder().roleName("ROLE_EMPLOYEE").build();
            Role trainer = Role.builder().roleName("ROLE_TRAINER").build();
            Role admin = Role.builder().roleName("ROLE_ADMIN").appUsers(Lists.newArrayList()).build();


            Admin admin01 = Admin.builder().adminId("ADMIN01").adminName("admin01").build();

            AppUser adminCredentials = AppUser.builder().username(admin01.getAdminId())
                    .password(passwordEncoder.encode("qwerty")).roles(Lists.newArrayList()).build();


            roleRepository.save(student);
            roleRepository.save(employee);
            roleRepository.save(trainer);

            adminRepository.save(admin01);

            adminCredentials.getRoles().add(admin);
            admin.getAppUsers().add(adminCredentials);

            roleRepository.save(admin);
            appUserRepository.save(adminCredentials);

        };


    }

}



