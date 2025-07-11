package com.techelevator.tenmo.dao;

import com.techelevator.tenmo.model.Transfer;

import java.math.BigDecimal;
import java.util.List;

public interface TransferDao {

    Transfer transferTeBucks(String senderUsername, String receiverUsername, BigDecimal amount);

    List<Transfer> getTransfersByUsername(String username);

    List<Transfer> getTransferById(int id);

//    Boolean getTransferStatus(int id);
}
