package demo.services;

import demo.entity.Role;

import java.util.List;

public interface RoleService {

    List<Role> findAllRoles();
    Role findByRolename(String rolename);
    Role findRoleById(Long id);
}
