package com.techelevator.tenmo.dao.Jdbc;

import com.techelevator.tenmo.dao.TransferDao;
import com.techelevator.tenmo.exception.DaoException;
import com.techelevator.tenmo.model.Transfer;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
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

        // purpose of this if statement is to make sure we cannot a negative amount.
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DaoException("Transfer amount must be a positive number.");
        }


        Transfer transfer = null;

        // SQL to check sender's balance
        String getBalanceSql = "SELECT balance FROM account_te " +
                               "JOIN tenmo_user ON account_te.user_id = tenmo_user.user_id " +
                               "WHERE username = ?;";

        // SQL to get account IDs
        String getAccountIdSql = "SELECT account_id FROM account_te " +
                                 "JOIN tenmo_user ON account_te.user_id = tenmo_user.user_id " +
                                 "WHERE username = ?;";

        // SQL to insert transfer record
        String insertTransferSql = "INSERT INTO transfer (account_to_id, account_from_id, transfer_amount, date, status) " +
                                   "VALUES (?, ?, ?, ?, ?) RETURNING transfer_id;";

        // SQL to update balances
        String updateBalancesSql = "UPDATE account_te SET balance = balance - ? WHERE account_id = ?; " +
                                   "UPDATE account_te SET balance = balance + ? WHERE account_id = ?;";

        try {
            // Step 1: Check sender's balance
            BigDecimal senderBalance = jdbcTemplate.queryForObject(getBalanceSql, BigDecimal.class, senderUsername);

            // Step 2: Get account IDs
            Integer senderAccountId = jdbcTemplate.queryForObject(getAccountIdSql, Integer.class, senderUsername);
            Integer receiverAccountId = jdbcTemplate.queryForObject(getAccountIdSql, Integer.class, receiverUsername);

            // Step 3: Determine transfer status based on sender balance
            String status;
            if (senderBalance.compareTo(amount) >= 0) {
                // Step 4: Sufficient funds → perform balance update
                jdbcTemplate.update(updateBalancesSql, amount, senderAccountId, amount, receiverAccountId);
                status = "Approved";
            } else {
                // Step 5: Insufficient funds → deny transfer
                status = "Denied";
            }

            // Step 6: Insert the transfer record (with status)
            Integer transferId = jdbcTemplate.queryForObject(
                    insertTransferSql, Integer.class,
                    receiverAccountId, senderAccountId, amount, LocalDate.now(), status
            );

            // Step 7: Build and return the transfer object
            transfer = new Transfer();
            transfer.setTransferId(transferId);
            transfer.setAccountToId(receiverAccountId);
            transfer.setFromUserId(senderAccountId);
            transfer.setAmount(amount);
            transfer.setDate(LocalDate.now());
            transfer.setStatus(status);

        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }

        return transfer;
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
                     "u_to.user_id AS receiver_user_id, " +
                     "t.account_to_id, " +
                     "t.account_from_id " + // Include these if you're using them in the model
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
            transfer.setTransferId(results.getInt("transfer_id"));
            transfer.setAmount(results.getBigDecimal("transfer_amount"));
            transfer.setDate(results.getDate("date") != null ? results.getDate("date").toLocalDate() : null);
            transfer.setStatus(results.getString("status"));
            transfer.setSenderUsername(results.getString("sender_username"));
            transfer.setReceiverUsername(results.getString("receiver_username"));
            transfer.setSenderUserId(results.getInt("sender_user_id"));
            transfer.setReceivedUserId(results.getInt("receiver_user_id"));
            transfer.setAccountToId(results.getInt("account_to_id"));
            transfer.setFromUserId(results.getInt("account_from_id"));
            transfers.add(transfer);
        }

        return transfers;
    }

    @Override
    public List<Transfer> getTransferById(int id) {
        List<Transfer> transfersById = new ArrayList<>();
        String sql3 = "SELECT " +
                      "t.transfer_id, " +
                      "t.transfer_amount, " +
                      "t.date, " +
                      "t.status, " +
                      "u_from.username AS sender_username, " +
                      "u_to.username AS receiver_username, " +
                      "u_from.user_id AS sender_user_id, " +
                      "u_to.user_id AS receiver_user_id, " +
                      "t.account_to_id, " +
                      "t.account_from_id " +
                      "FROM transfer t " +
                      "JOIN account_te a_from ON t.account_from_id = a_from.account_id " +
                      "JOIN account_te a_to ON t.account_to_id = a_to.account_id " +
                      "JOIN tenmo_user u_from ON a_from.user_id = u_from.user_id " +
                      "JOIN tenmo_user u_to ON a_to.user_id = u_to.user_id " +
                      "WHERE t.transfer_id = ?;";


        SqlRowSet results = jdbcTemplate.queryForRowSet(sql3, id);

        while (results.next()) {
            Transfer transfer = new Transfer();
            transfer.setTransferId(results.getInt("transfer_id"));
            transfer.setAmount(results.getBigDecimal("transfer_amount"));
            transfer.setDate(results.getDate("date") != null ? results.getDate("date").toLocalDate() : null);
            transfer.setStatus(results.getString("status"));
            transfer.setSenderUsername(results.getString("sender_username"));
            transfer.setReceiverUsername(results.getString("receiver_username"));
            transfer.setSenderUserId(results.getInt("sender_user_id"));
            transfer.setReceivedUserId(results.getInt("receiver_user_id"));
            transfer.setAccountToId(results.getInt("account_to_id"));
            transfer.setFromUserId(results.getInt("account_from_id"));
            transfersById.add(transfer);
        }

        return transfersById;
    }

    @Override
    public Transfer requestTeBucks(String sender, String requester, BigDecimal amount) {

        // purpose of this if statement is to make sure we cannot a negative amount.
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DaoException("Requested amount must be a positive number.");
        }

        Transfer transfer = null;

        String getAccountIdSql = "SELECT account_id FROM account_te " +
                                 "JOIN tenmo_user ON account_te.user_id = tenmo_user.user_id " +
                                 "WHERE username = ?;";

        String insertTransferSql = "INSERT INTO transfer (account_to_id, account_from_id, transfer_amount, date, status) " +
                                   "VALUES (?, ?, ?, ?, ?) RETURNING transfer_id;";

        try {
            Integer senderAccountId = jdbcTemplate.queryForObject(getAccountIdSql, Integer.class, sender);
            Integer receiverAccountId = jdbcTemplate.queryForObject(getAccountIdSql, Integer.class, requester);

            String status = "Pending";

            Integer transferId = jdbcTemplate.queryForObject(
                    insertTransferSql, Integer.class, receiverAccountId, senderAccountId, amount, LocalDate.now(), status
            );
            transfer = new Transfer();
            transfer.setTransferId(transferId);
            transfer.setAccountToId(receiverAccountId);
            transfer.setFromUserId(senderAccountId);
            transfer.setAmount(amount);
            transfer.setDate(LocalDate.now());
            transfer.setStatus(status);

        } catch (Exception e) {
            throw new DaoException("Unable to create transfer request", e);
        }

        return transfer;
    }


    @Override
    public boolean updateTransferStatus(int transferId, String decision) {
        String getTransferSql = "SELECT account_from_id, account_to_id, transfer_amount, status " +
                                "FROM transfer WHERE transfer_id = ?;";

        String updateStatusSql = "UPDATE transfer SET status = ? WHERE transfer_id = ?;";

        String updateBalancesSql = "UPDATE account_te SET balance = balance - ? WHERE account_id = ?; " +
                                   "UPDATE account_te SET balance = balance + ? WHERE account_id = ?;";

        try {
            SqlRowSet result = jdbcTemplate.queryForRowSet(getTransferSql, transferId);

            if (result.next()) {
                String currentStatus = result.getString("status");

                if (!"Pending".equalsIgnoreCase(currentStatus)) {
                    return false; // Only allow changes to Pending transfers
                }

                int fromAccountId = result.getInt("account_from_id");
                int toAccountId = result.getInt("account_to_id");
                BigDecimal amount = result.getBigDecimal("transfer_amount");

                if ("Approved".equalsIgnoreCase(decision)) {
                    // Check sender balance
                    BigDecimal senderBalance = jdbcTemplate.queryForObject(
                            "SELECT balance FROM account_te WHERE account_id = ?;", BigDecimal.class, fromAccountId);

                    if (senderBalance.compareTo(amount) >= 0) {
                        jdbcTemplate.update(updateBalancesSql, amount, fromAccountId, amount, toAccountId);
                    } else {
                        // Insufficient funds = auto-deny
                        jdbcTemplate.update(updateStatusSql, "Denied", transferId);
                        return false;
                    }
                }

                // Update transfer status regardless (Approved or Denied)
                jdbcTemplate.update(updateStatusSql, decision, transferId);
                return true;
            }
        } catch (Exception e) {
            throw new DaoException("Failed to update transfer status", e);
        }

        return false;
    }

    @Override
    public boolean convertToUsd(String username) {
        String getAccountSql = "SELECT account_id, balance, account_type_id FROM account_te " +
                "JOIN tenmo_user ON account_te.user_id = tenmo_user.user_id " +
                "WHERE username = ?;";

        String updateAccountSql = "UPDATE account_te SET balance = ?, account_type_id = 2 WHERE account_id = ?;";

        final BigDecimal conversionRate = new BigDecimal("1.1767");

        try {
            SqlRowSet rs = jdbcTemplate.queryForRowSet(getAccountSql, username);

            if (rs.next()) {
                int accountId = rs.getInt("account_id");
                int currentType = rs.getInt("account_type_id");

                if (currentType == 2) {
                    throw new DaoException("User already has a USD account.");
                }

                BigDecimal balance = rs.getBigDecimal("balance");
                BigDecimal newBalance = balance.multiply(conversionRate);

                jdbcTemplate.update(updateAccountSql, newBalance, accountId);
                return true;
            }

        } catch (Exception e) {
            throw new DaoException("Failed to convert TE Bucks to USD", e);
        }

        return false;
    }


    @Override
    public boolean convertToTeBucks(String username) {
        String getAccountSql = "SELECT account_id, balance, account_type_id FROM account_te " +
                "JOIN tenmo_user ON account_te.user_id = tenmo_user.user_id " +
                "WHERE username = ?;";

        String updateAccountSql = "UPDATE account_te SET balance = ?, account_type_id = 1 WHERE account_id = ?;";

        final BigDecimal usdToTeBucksRate = new BigDecimal("0.84983");

        try {
            SqlRowSet rs = jdbcTemplate.queryForRowSet(getAccountSql, username);

            if (rs.next()) {
                int accountId = rs.getInt("account_id");
                int currentType = rs.getInt("account_type_id");

                if (currentType == 1) {
                    throw new DaoException("User already has a TE Bucks account.");
                }

                BigDecimal balance = rs.getBigDecimal("balance");

                // Convert to TE Bucks and round to whole number
                BigDecimal newBalance = balance.multiply(usdToTeBucksRate).setScale(0, RoundingMode.HALF_UP);

                jdbcTemplate.update(updateAccountSql, newBalance, accountId);
                return true;
            }

        } catch (Exception e) {
            throw new DaoException("Failed to convert USD to TE Bucks", e);
        }

        return false;
    }















}

/*    private Transfer mapRowToTransfer(SqlRowSet rs) {
        Transfer transfer = new Transfer();
        transfer.setTransferId(rs.getInt("transfer_id"));
        transfer.setReceivedUserId(rs.getInt("account_to_id"));
        transfer.setAmount(rs.getBigDecimal("transfer_amount"));
        transfer.setDate(rs.getDate("date").toLocalDate());
        transfer.setFromUserId(rs.getInt("account_from_id"));
        transfer.setStatus(rs.getString("status"));
        return transfer;
    }*/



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


