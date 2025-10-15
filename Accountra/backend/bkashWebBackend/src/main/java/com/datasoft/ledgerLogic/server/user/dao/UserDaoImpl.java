package com.datasoft.ledgerLogic.server.user.dao;

import com.datasoft.ledgerLogic.server.user.UserRowMapper;
import com.datasoft.ledgerLogic.server.user.model.User;
import com.datasoft.ledgerLogic.server.user.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class UserDaoImpl implements UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;
//    private final JdbcTemplate jdbcTemplate;
//
//    public UserDaoImpl(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }

    @Override
    public List<Users> findAll() {
       final String FIND_ALL_USERS = "SELECT * FROM `user`";
        return jdbcTemplate.query(FIND_ALL_USERS,new UserRowMapper());
    }

    @Override
    public Optional<Users> findById(Integer id) {
        final String FIND_USER_BY_ID = "SELECT * FROM `user` u WHERE u.`id`=?";
        return Optional.ofNullable(jdbcTemplate.queryForObject(FIND_USER_BY_ID
                ,new Object[]{id},new BeanPropertyRowMapper<>(Users.class)));
    }

    @Override
    public int changeStatus(Integer id) {
        final String sql = "UPDATE `user` SET `status` = IF(`status` = b'1', b'0', b'1') WHERE `id`=?";
        return jdbcTemplate.update(sql, id);
    }

    @Override
    public List<Map<String, Object>> findAllByStatus(boolean status) {
        final String query = "SELECT * FROM `user` u WHERE u.`status`=?";
        return jdbcTemplate.queryForList(query, new Object[]{status}, new BeanPropertyRowMapper<>(User.class));
    }

    @Override
    public Integer deleteById(Integer id) {
        final String DELETE_USER = "DELETE FROM `user` u WHERE u.id=?";
        return jdbcTemplate.update(DELETE_USER, id);
    }

    @Override
    public Integer save(Users user) {
        final String INSERT_USER = "INSERT INTO `user`(`updated_at`,`active`,`designation`,`email`,`emp_id`,`image_url`,`ip_number`,`iscao`,`login_id`,`menu_item`,`password`,`phone_number`,`role_param`,`status`,`user_name`,`user_type`,`create_by_id`,`image_id`,`update_by_id`) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        return jdbcTemplate.update(INSERT_USER, user.getUpdatedAt(),user.getActive(),user.getDesignation(),user.getEmail(),user.getEmpId(),user.getImageUrl(),user.getIpNumber(),user.getIscao(),user.getLoginId(),user.getMenuItem(),user.getPassword(),user.getPhoneNumber(),user.getRoleParam(),user.getStatus(),user.getUserName(),user.getUserType(),user.getCreatedByUserId(),user.getImageId(),user.getUpdatedByUserId());
    }

    @Override
    public Integer update(Users user) {
        // update: active, designation, iscao, menuItem, roleParam, status, userType
        final  String UPDATE_USER = "UPDATE `user` u SET u.`active`=?, u.`designation`=?, u.`iscao`= ?,u.`menu_item`=?,u.`role_param`=?,u.`status`=?,u.`user_type`=? WHERE u.`id`=?";
        return jdbcTemplate.update(UPDATE_USER, user.getActive(),user.getDesignation(),user.getIscao(),user.getMenuItem(),user.getRoleParam(),user.getStatus(),user.getUserType());
    }

    @Override
    public Integer updateImagePath(String loginId, Integer imageId) {
        final  String UPDATE_USER = "UPDATE `user` u SET u.`image_id`=? WHERE u.`login_id`=?";
        return jdbcTemplate.update(UPDATE_USER, imageId, loginId);
    }
}
