package com.techelevator.tenmo.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transfer {
    @JsonProperty("account_from_id")
    private int accountFromId;
    @JsonProperty("account_to_id")
    private int accountToId;
    private BigDecimal amount;

    private LocalDate date;
    @JsonProperty("transfer_id")
    private int transferId;

    @JsonProperty("status")
    private String status;


    //ADDED two new variables
    private String senderUsername;
    private String receiverUsername;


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


    //NEW SETTERS AND GETTERS
    public String getSenderUsername() {
        return senderUsername;
    }

    public void setSenderUsername(String senderUsername) {
        this.senderUsername = senderUsername;
    }

    public String getReceiverUsername() {
        return receiverUsername;
    }

    public void setReceiverUsername(String receiverUsername) {
        this.receiverUsername = receiverUsername;
    }

}
