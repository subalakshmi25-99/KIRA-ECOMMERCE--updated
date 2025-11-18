package com.tekPyramid.BookMyDoctor.serviceimpl;

import com.tekPyramid.BookMyDoctor.dto.RoleDTO;
import com.tekPyramid.BookMyDoctor.entity.Role;
import com.tekPyramid.BookMyDoctor.exception.ResourceNotFoundException;
import com.tekPyramid.BookMyDoctor.mapper.RoleMapper;
import com.tekPyramid.BookMyDoctor.repository.RoleRepository;
import com.tekPyramid.BookMyDoctor.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public RoleDTO createRole(Role role) {
        return RoleMapper.toDTO(roleRepository.save(role));
    }

    @Override
    public List<RoleDTO> getAllRoles() {
        return roleRepository.findAll()
                .stream()
                .map(RoleMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RoleDTO getRoleById(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + id));
        return RoleMapper.toDTO(role);
    }

    @Override
    public RoleDTO updateRole(Long id, Role roleDetails) {
        Role existing = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + id));

        existing.setRoleName(roleDetails.getRoleName());
        return RoleMapper.toDTO(roleRepository.save(existing));
    }

    @Override
    public void deleteRole(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Role not found with ID: " + id);
        }
        roleRepository.deleteById(id);
    }
}
