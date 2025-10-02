package com.parquesoftti.tess.services;

import com.parquesoftti.tess.model.Role;

import java.util.List;
import java.util.Optional;

public interface RolesService {
    List<Role> getAllRoles();
    Optional<Role> getRole (Long id);
    Role saveRole(Role role);
    void deleteRole(Long id);
    Role updateRole(Role role, Long id);
    Role findByName(String name);
    Role findByDescription(String description);
}
