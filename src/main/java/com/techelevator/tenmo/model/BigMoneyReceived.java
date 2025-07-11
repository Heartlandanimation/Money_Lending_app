package com.techelevator.tenmo.model;

import java.math.BigDecimal;

public class BigMoneyReceived {

    private String receiverUsername;
    private BigDecimal amount;

    public BigMoneyReceived(String receiverUsername, BigDecimal amount) {
        this.receiverUsername = receiverUsername;
        this.amount = amount;
    }

    public String getReceiverUsername() {
        return receiverUsername;
    }

    public void setReceiverUsername(String receiverUsername) {
        this.receiverUsername = receiverUsername;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
