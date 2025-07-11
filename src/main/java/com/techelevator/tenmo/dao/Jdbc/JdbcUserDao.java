package com.techelevator.tenmo.dao.Jdbc;

import com.techelevator.tenmo.dao.UserDao;
import com.techelevator.tenmo.exception.DaoException;
import com.techelevator.tenmo.model.User;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.annotation.Id;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcUserDao implements UserDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcUserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public User getUserById(Integer userId) {

        User user = null;
        String sql = "SELECT tenmo_user.user_id, username, password_hash, role " +
                     "FROM tenmo_user " +
                     "JOIN account_te ON tenmo_user.user_id = account_te.user_id " +
                     "WHERE tenmo_user.user_id = ?;";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
            if (results.next()) {
                user = mapRowToUser(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return user;
    }

    @Override
    public User getUserByUsername(String username) {

        if (username == null) {
            username = "";
        }
        User user = null;
        String sql = "SELECT user_id, username, password_hash, role " +
                     "FROM tenmo_user " +
                     "WHERE username = ?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, username);
            if (results.next()) {
                user = mapRowToUser(results);
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return user;
    }

    @Override
    public User createUser(User user) {

        if (user.getHashedPassword() == null) {
            throw new DaoException("User cannot be created with null password");
        }

        User newUser = null;
        String sql = "INSERT INTO tenmo_user " +
            "(username, password_hash, role) " +
            "VALUES (?, ?, ?) RETURNING user_id;";

        String passwordhash = new BCryptPasswordEncoder().encode(user.getHashedPassword());
        try {
            Integer newUserId = jdbcTemplate.queryForObject(sql, int.class,
                    user.getUsername(), passwordhash, user.getRole());
            newUser = getUserById(newUserId);

            String sql2 = "INSERT INTO account_te " +
                    "(user_id, balance, account_type_id) " +
                    "VALUES (?, ?, ?);";
            jdbcTemplate.update(sql2, newUserId, 1000, 1);

        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return newUser;
    }



    public List<String> getAllUsernames(){
        List<String> usernames = new ArrayList<>();

        String sql = "SELECT username FROM tenmo_user;";


            try{
                SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
                while (results.next()) {
                    String username = results.getString("username");
                    usernames.add(username);
                }

            }catch(CannotGetJdbcConnectionException e){
                throw new DaoException("Unable to connect to server or database", e);
       }
             return usernames;
}

    public List<String> getAllUsernamesExcluding(String currentUsername){
        List<String> usernames = new ArrayList<>();

        String sql = "SELECT username FROM tenmo_user WHERE username = '?';";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, currentUsername);
            while (results.next()) {
                usernames.add(results.getString("username"));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return usernames;
    }

    private User mapRowToUser(SqlRowSet rs) {
        User user = new User();
        user.setId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setHashedPassword(rs.getString("password_hash"));
        user.setRole(rs.getString("role"));
        return user;
    }
}
