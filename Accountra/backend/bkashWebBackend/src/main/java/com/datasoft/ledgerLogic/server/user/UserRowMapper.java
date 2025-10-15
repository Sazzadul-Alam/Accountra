package com.datasoft.ledgerLogic.server.user;

import com.datasoft.ledgerLogic.server.user.model.Users;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRowMapper implements RowMapper<Users> {
    @Override
    public Users mapRow(ResultSet resultSet, int i) throws SQLException {
        Users user = new Users();
        user.setId(resultSet.getInt("id"));
        user.setCreatedAt(resultSet.getDate("created_at"));
        user.setUpdatedAt(resultSet.getDate("updated_at"));
        user.setActive(resultSet.getBoolean("active"));
        user.setDesignation(resultSet.getString("designation"));
        user.setEmail(resultSet.getString("email"));
        user.setEmpId(resultSet.getString("emp_id"));
        user.setImageUrl(resultSet.getString("image_url"));
        user.setIpNumber(resultSet.getString("ip_number"));
        user.setIscao(resultSet.getBoolean("iscao"));
        user.setLoginId(resultSet.getString("login_id"));
        user.setMenuItem(resultSet.getString("menu_item"));
        user.setPassword(resultSet.getString("password"));
        user.setPhoneNumber(resultSet.getString("phone_number"));
        user.setRoleParam(resultSet.getString("role_param"));
        user.setRoleParam(resultSet.getString("role_param"));
        user.setStatus(resultSet.getString("status"));
        user.setUserName(resultSet.getString("user_name"));
        user.setUserType(resultSet.getString("user_type"));
        user.setCreatedByUserId(resultSet.getInt("create_by_id"));
        user.setUpdatedByUserId(resultSet.getInt("update_by_id"));
        user.setImageId(resultSet.getInt("image_id"));
        return user;
    }
}
