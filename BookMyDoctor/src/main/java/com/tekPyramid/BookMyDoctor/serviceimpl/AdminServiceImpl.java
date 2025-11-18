package com.tekPyramid.BookMyDoctor.serviceimpl;

import com.tekPyramid.BookMyDoctor.dto.AdminDTO;
import com.tekPyramid.BookMyDoctor.entity.Admin;
import com.tekPyramid.BookMyDoctor.mapper.AdminMapper;
import com.tekPyramid.BookMyDoctor.repository.AdminRepository;
import com.tekPyramid.BookMyDoctor.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AdminDTO createAdmin(Admin admin) {
        admin.setPassword(passwordEncoder.encode(admin.getPassword())); // 🔒 encode password
        return AdminMapper.toDTO(adminRepository.save(admin));
    }

    @Override
    public List<AdminDTO> getAllAdmins() {
        return adminRepository.findAll().stream()
                .map(AdminMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AdminDTO getAdminById(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        return AdminMapper.toDTO(admin);
    }

    @Override
    public AdminDTO updateAdmin(Long id, Admin admin) {
        Admin existing = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        existing.setUsername(admin.getUsername());
        existing.setEmail(admin.getEmail());
        existing.setPhone(admin.getPhone());
        existing.setStatus(admin.getStatus());

        if (admin.getPassword() != null && !admin.getPassword().isEmpty()) {
            existing.setPassword(passwordEncoder.encode(admin.getPassword()));
        }

        return AdminMapper.toDTO(adminRepository.save(existing));
    }

    @Override
    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }
}
