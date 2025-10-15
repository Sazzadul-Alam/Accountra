package com.datasoft.ledgerLogic.server.user.dao;

import com.datasoft.ledgerLogic.server.user.model.Users;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface UserDao {
    List<Users> findAll();

    Optional<Users> findById(Integer id);

    int changeStatus(Integer id);

    List<Map<String, Object>> findAllByStatus(boolean status);

    Integer deleteById(Integer id);

    Integer save(Users user);

    Integer update(Users user);

    Integer updateImagePath(String loginId, Integer id);
}
