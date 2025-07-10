package com.techelevator.tenmo.dao;

import com.techelevator.tenmo.exception.DaoException;
import com.techelevator.tenmo.model.Account;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;




@Component
public class JdbcAccountDao implements AccountDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcAccountDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public Account getBalanceByUserId(int userId) {

        Account account = null;
        String sql = "SELECT balance " +
                "FROM account_te " +
                "JOIN tenmo_user ON tenmo_user.user_id = account_te.user_id " +
                "WHERE username = '?'; ";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
            if (results.next()) {
                account = mapRowToAccount(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);

        }
        return account;
    }
    private Account mapRowToAccount(SqlRowSet rs){
        return new Account(
                rs.getInt("account_id"),
                rs.getInt("user_id"),
                rs.getBigDecimal("balance"),
                rs.getInt("account_type_id")
        );
    }
}