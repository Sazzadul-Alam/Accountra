package com.datasoft.ledgerLogic.server.user.repository;

import com.datasoft.ledgerLogic.server.role.Role;
import com.datasoft.ledgerLogic.server.user.model.User;
import com.datasoft.ledgerLogic.server.commons.model.enums.UserStatus;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface UsersRepository extends CrudRepository<User, Integer> {

    Optional<User> findByLoginId(String loginId);

    List<User> findByActiveAndStatusOrderByUserNameAsc(boolean active, UserStatus status);


    Set<User> findByRolesInAndActive(Set<Role> roles, Boolean active);

    Boolean existsByLoginId(String loginId);

    Boolean existsByEmpId(String id);


    //FOR searching USER WITH CASE SENSITIVE loginid and email
    @Query(value = "SELECT * FROM `user` WHERE BINARY login_id = :loginId " +
            "AND BINARY email = :email", nativeQuery = true)
    User findByCaseSensitiveLoginIdAndEmail(@Param("loginId") String loginId,
                                            @Param("email") String email);

    String FIND_USERS = "SELECT * FROM `user` u WHERE FIND_IN_SET(u.`id`,:userIds)";
    @Query(value = FIND_USERS,nativeQuery = true)
    List<User> findAllByIds(@Param("userIds") String userIds);

    @Query(value = "SELECT user_name FROM `user` WHERE id = :id ", nativeQuery = true)
    String findRealUserName(@Param("id") Integer id);
}
