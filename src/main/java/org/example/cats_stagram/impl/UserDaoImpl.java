package org.example.cats_stagram.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.cats_stagram.dao.UserDao;
import org.example.cats_stagram.models.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserDaoImpl implements UserDao {
    private final JdbcTemplate jdbcTemplate;
    @Override
    public Optional<User> findUserById(String id) {
        String sql = "select * from cat_user where id = ?";
        return Optional.ofNullable(jdbcTemplate.queryForObject(sql, UserDaoImpl::userRowMapper, id));
    }
    public List<User> findAll() {
        return jdbcTemplate.query("select * from cat_user", UserDaoImpl::userRowMapper);
    }
    private static User userRowMapper(ResultSet rs, int rowNum) throws SQLException {
        return new User(rs.getString("email"),
                rs.getString("username"),
                rs.getString("nickname"));
    }
}
