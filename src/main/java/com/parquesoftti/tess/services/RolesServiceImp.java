package com.parquesoftti.tess.services;

import com.parquesoftti.tess.model.Role;
import com.parquesoftti.tess.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolesServiceImp implements  RolesService{
    private final RoleRepository roleRepository;

    public RolesServiceImp(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Optional<Role> getRole(Long id) {
        if (id == null || id ==0){
            return Optional.empty();
        }
        return roleRepository.findById(id);
    }

    @Override
    public Role saveRole(Role role) {
        if (role == null || role.getName() == null || role.getName().isEmpty()){
            return null;
        }
        return roleRepository.save(role);
    }

    @Override
    public void deleteRole(Long id) {
        if (id != null && id != 0){
            roleRepository.deleteById(id);
        }

    }

    @Override
    public Role updateRole(Role role, Long id) {
        if (role == null || id == null){
            return null;
        }
        Role existingRole = getRole(id).orElse(null);
        if (existingRole != null){
            existingRole.setName(role.getName());
            existingRole.setDescription(role.getDescription());
            return saveRole(existingRole);
        }
        return null;
    }

    @Override
    public Role findByName(String name) {
        return roleRepository.findByName(name);
    }

    @Override
    public Role findByDescription(String description) {
        return roleRepository.findByDescription(description);
    }
}
