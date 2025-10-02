package com.parquesoftti.tess.controller;

import com.parquesoftti.tess.model.Role;
import com.parquesoftti.tess.services.RolesService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Role", description = "Role Controller")
@RestController
@RequestMapping("/api/role")
public class RoleController {
    private final RolesService roleService;

    public RoleController(RolesService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    List<Role> getAllRoles(){
        return roleService.getAllRoles();
    }

    @GetMapping("/get-role/{id}")
    Optional<Role> getRole(@PathVariable Long id){
        return roleService.getRole(id);
    }

    @PostMapping()
    Role saveRole(@RequestBody Role role){
        return roleService.saveRole(role);
    }

    @PutMapping("/update-role/{id}")
    Role updateRole(@RequestBody Role role, @PathVariable Long id) {
        return roleService.updateRole(role, id);
    }

    @DeleteMapping("/delete-role/{id}")
    void deleteRole(@PathVariable Long id){
        roleService.deleteRole(id);
    }

    @GetMapping("/find-by-name")
    Role findByName(@RequestParam String name) {
        return roleService.findByName(name);
    }

    @GetMapping("/find-by-description")
    Role findByDescription(@RequestParam String description){
        return roleService.findByDescription(description);
    }
}
