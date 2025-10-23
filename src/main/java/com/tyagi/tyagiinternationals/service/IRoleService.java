package com.tyagi.tyagiinternationals.service;

import java.util.List;

import com.tyagi.tyagiinternationals.model.Role;
import com.tyagi.tyagiinternationals.model.User;

public interface IRoleService {
    List<Role> getRoles();
    Role createRole(Role theRole);

    void deleteRole(Long id);
    Role findByName(String name);

    User removeUserFromRole(Long userId, Long roleId);
    User assignRoleToUser(Long userId, Long roleId);
    Role removeAllUsersFromRole(Long roleId);
}
