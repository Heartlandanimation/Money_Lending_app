package com.techelevator.tenmo.dao;

import com.techelevator.tenmo.model.Transfer;

import java.math.BigDecimal;
import java.util.List;

public interface TransferDao {

    Transfer transferTeBucks(String senderUsername, String receiverUsername, BigDecimal amount);

    List<Transfer> getTransfersByUsername(String username);

    List<Transfer> getTransferById(int id);

    Transfer requestTeBucks(String sender, String requester, BigDecimal amount);

    boolean updateTransferStatus(int transferId, String decision);

    boolean convertToUsd(String username);

    boolean convertToTeBucks(String username);

}
