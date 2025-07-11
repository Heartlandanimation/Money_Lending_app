package com.techelevator.tenmo.dao;

import com.techelevator.tenmo.model.Transfer;

import java.math.BigDecimal;

public interface TransferDao {

    Transfer transferTeBucks(String senderUsername, String receiverUsername, BigDecimal amount);

}
