package com.tekPyramid.BookMyDoctor;

import com.tekPyramid.BookMyDoctor.constant.GeneralConstants;
import com.tekPyramid.BookMyDoctor.entity.Admin;
import com.tekPyramid.BookMyDoctor.entity.Role;
import com.tekPyramid.BookMyDoctor.repository.AdminRepository;
import com.tekPyramid.BookMyDoctor.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder; // ✅ ensures encoded passwords

    @Override
    public void run(String... args) throws Exception {

        createDefaultRoles();
        createDefaultAdmin();
    }

    // 🧩 1️⃣ Create default roles if not present
    private void createDefaultRoles() {
        if (roleRepository.count() == 0) {
            Role adminRole  = Role.builder().roleName(GeneralConstants.ROLE_ADMIN).build();
            Role doctorRole = Role.builder().roleName(GeneralConstants.ROLE_DOCTOR).build();
            Role userRole   = Role.builder().roleName(GeneralConstants.ROLE_USER).build();

            roleRepository.saveAll(List.of(adminRole, doctorRole, userRole));
            System.out.println("✅ Default roles created successfully!");
        } else {
            System.out.println("ℹ️ Roles already exist, skipping role creation.");
        }
    }

    // 🧩 2️⃣ Create default SuperAdmin if not present
    private void createDefaultAdmin() {
        if (adminRepository.count() == 0) {
            Role adminRole = roleRepository.findByRoleName(GeneralConstants.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("❌ ADMIN role not found!"));

            Admin admin = Admin.builder()
                    .username("SuperAdmin")
                    .email("admin@bookmydoctor.com")
                    .password(passwordEncoder.encode("Admin@123")) // ✅ encoded
                    .phone(9876543210L)
                    .role(adminRole)
                    .status(GeneralConstants.STATUS_APPROVED)
                    .build();

            adminRepository.save(admin);
            System.out.println("✅ Default SuperAdmin created successfully!");
        } else {
            System.out.println("ℹ️ Admin already exists, skipping admin creation.");
        }
    }
}
