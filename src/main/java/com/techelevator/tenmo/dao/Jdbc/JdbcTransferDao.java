package com.techelevator.tenmo.dao.Jdbc;

import com.techelevator.tenmo.dao.TransferDao;
import com.techelevator.tenmo.exception.DaoException;
import com.techelevator.tenmo.model.Transfer;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcTransferDao implements TransferDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcTransferDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Transfer transferTeBucks(String senderUsername, String receiverUsername, BigDecimal amount) {
        Transfer transfer = null;
        String updateSql =
                "UPDATE account_te " +
                        "SET balance = balance - ? " +
                        "WHERE user_id = (SELECT user_id FROM tenmo_user WHERE username = ?) " +
                        "AND balance >= ?; " +

                        "UPDATE account_te " +
                        "SET balance = balance + ? " +
                        "WHERE user_id = (SELECT user_id FROM tenmo_user WHERE username = ? );";

        String updateSql42 = "INSERT INTO transfer (" +
                "account_to_id, account_from_id, transfer_amount, date, status) " +
                "VALUES ((select account_id " +
                "from account_te " +
                "join tenmo_user ON account_te.user_id = tenmo_user.user_id " +
                "where username = ?), " +
                "(select account_id " +
                "from account_te " +
                "join tenmo_user ON account_te.user_id = tenmo_user.user_id " +
                "where username = ?), " +
                " ?, ?, ?) RETURNING transfer_id;";
        try {
             jdbcTemplate.update(updateSql, amount, senderUsername, amount, amount, receiverUsername);
            Integer transferId = jdbcTemplate.queryForObject(updateSql42, int.class, receiverUsername, senderUsername, amount, LocalDate.now(), "Approved");

        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return null;
    }

    @Override
    public List<Transfer> getTransfersByUsername(String username) {
        List<Transfer> transfers = new ArrayList<>();
        String sql = "SELECT " +
                     "t.transfer_id, " +
                     "t.transfer_amount, " +
                     "t.date, " +
                     "t.status, " +
                     "u_from.username AS sender_username, " +
                     "u_to.username AS receiver_username, " +
                     "u_from.user_id AS sender_user_id, " +
                     "u_to.user_id AS receiver_user_id " +
                     "FROM transfer t " +
                     "JOIN account_te a_from ON t.account_from_id = a_from.account_id " +
                     "JOIN account_te a_to ON t.account_to_id = a_to.account_id " +
                     "JOIN tenmo_user u_from ON a_from.user_id = u_from.user_id " +
                     "JOIN tenmo_user u_to ON a_to.user_id = u_to.user_id " +
                     "WHERE u_from.username = ? OR u_to.username = ? " +
                     "ORDER BY t.transfer_id DESC;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, username, username);
        while (results.next()) {
            Transfer transfer = new Transfer();
            transfer.setDate(results.getDate("date").toLocalDate());
            transfer.setStatus(results.getString("status"));
            transfer.setTransferId(results.getInt("transfer_id"));
            transfer.setAmount(results.getBigDecimal("transfer_amount"));
            transfer.setSenderUsername(results.getString("sender_username"));
            transfer.setReceiverUsername(results.getString("receiver_username"));
            transfer.setReceivedUserId(results.getInt("receiver_user_id"));
            transfer.setSenderUserId(results.getInt("sender_user_id"));
            transfers.add(transfer);
        }

        return transfers;
    }


    private Transfer mapRowToTransfer(SqlRowSet rs) {
        Transfer transfer = new Transfer();
        transfer.setTransferId(rs.getInt("transfer_id"));
        transfer.setReceivedUserId(rs.getInt("account_to_id"));
        transfer.setAmount(rs.getBigDecimal("transfer_amount"));
        transfer.setDate(rs.getDate("date").toLocalDate());
        transfer.setFromUserId(rs.getInt("account_from_id"));
        transfer.setStatus(rs.getString("status"));
        return transfer;
    }
}


/*
*
*
*
*
*
*
*
*
*
*
*
*   */










//    public Transfer transferTeBucks() {
//        String sql = "UPDATE account_te " +
//                "SET balance = balance - ? " +
//                "WHERE user_id = (SELECT user_id FROM tenmo_user WHERE username = ?) " +
//                "AND balance >= ?; " +
//
//                "UPDATE account_te " +
//                "SET balance = balance + ? " +
//                "WHERE user_id = (SELECT user_id FROM tenmo_user WHERE username = ? );";
//
//        String sql2 = "INSERT INTO transfer (account_from_id, account_to_id," +
//                " transfer_amount, 'date', status) " +
//                "VALUES (?, ?, ?, ?, ?);";
//    }
//
//

















//    String insertSql =
//            "INSERT INTO transfer (account_from_id, account_to_id, transfer_amount, \"date\", status) " +
//                    "VALUES (?, ?, ?, CURRENT_DATE, ?);";
//
//    try {
//        jdbcTemplate.getDataSource().getConnection().setAutoCommit(false); // start transaction
//
//        // Update sender and receiver balances
//        jdbcTemplate.update(updateSql, amount, senderUsername, amount, amount, receiverUsername);
//
//        //
//        // Get account IDs (assumes you have helper methods or queries to do this)
//        Integer senderAccountId = getAccountIdByUsername(senderUsername);
//        Integer receiverAccountId = getAccountIdByUsername(receiverUsername);
//
//        // Insert into transfer table
//        jdbcTemplate.update(insertSql, senderAccountId, receiverAccountId, amount, "SUCCESS");
//
//        jdbcTemplate.getDataSource().getConnection().commit(); // commit transaction
//
//        // Return a Transfer object (you'd build this properly based on your Transfer class)
//        return new Transfer(senderAccountId, receiverAccountId, amount, LocalDate.now(), "SUCCESS");
//
//    } catch (Exception e) {
//        try {
//            jdbcTemplate.getDataSource().getConnection().rollback(); // rollback on failure
//        } catch (SQLException rollbackEx) {
//            // handle rollback failure
//        }
//        throw new RuntimeException("Transfer failed", e);
//    }
//}


