package com.techelevator.tenmo.model;

import java.math.BigDecimal;

public class BigMoneySent {
    private String senderUsername;
    private BigDecimal amount;

    public BigMoneySent(String senderUsername, BigDecimal amount) {
        this.senderUsername = senderUsername;
        this.amount = amount;
    }

    public String getSenderUsername() {
        return senderUsername;
    }

    public void setSenderUsername(String senderUsername) {
        this.senderUsername = senderUsername;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
