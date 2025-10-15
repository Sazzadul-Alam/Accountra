package com.datasoft.ledgerLogic.server.role;

import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Set;

public interface RoleRepository extends CrudRepository<Role, Integer> {

    List<Role> findByStatusOrderByRoleNameAsc(short status);
    Boolean existsByRoleName(String roleName);
    Set<Role> findByTasksInAndStatus(Set<Task> tasks, short status);

}
