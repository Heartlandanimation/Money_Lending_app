package com.techelevator.tenmo.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transfer {
    private int accountFromId;
    private int accountToId;
    private BigDecimal amount;
    private LocalDate date;
    private int transferId;
    private String status;

    public Transfer(int fromUserId, int toUserId, BigDecimal amount, LocalDate date, int transferId, String status) {
        this.accountFromId = fromUserId;
        this.accountToId = toUserId;
        this.amount = amount;
        this.date = date;
        this.transferId = transferId;
        this.status = status;
    }

    public Transfer(Integer senderAccountId, Integer receiverAccountId, BigDecimal amount, LocalDate now, String success) {
    }

    public Transfer() {

    }

    public int getFromUserId() {
        return accountFromId;
    }

    public void setFromUserId(int fromUserId) {
        this.accountFromId = fromUserId;
    }

    public int getAccountToId() {
        return accountToId;
    }

    public void setAccountToId(int accountToId) {
        this.accountToId = accountToId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getTransferId() {
        return transferId;
    }

    public void setTransferId(int transferId) {
        this.transferId = transferId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
