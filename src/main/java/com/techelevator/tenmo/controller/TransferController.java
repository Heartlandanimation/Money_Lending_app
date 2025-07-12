package com.techelevator.tenmo.controller;


import com.techelevator.tenmo.dao.TransferDao;
import com.techelevator.tenmo.model.BigMoneySent;
import com.techelevator.tenmo.model.Transfer;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;
//@PreAuthorize("isAuthenticated()")
@RestController
public class TransferController {

    private TransferDao transferDao;


    public TransferController(TransferDao transferDao) {
        this.transferDao = transferDao;
    }

    @RequestMapping(path = "/transfer/send", method = RequestMethod.POST)
    public Transfer transferTeBucks(@RequestBody BigMoneySent bMoney, Principal principal) {
        String sender = principal.getName();
        String receiver = bMoney.getSenderUsername();
        BigDecimal amount = bMoney.getAmount();
        return transferDao.transferTeBucks(sender, receiver, amount);
    }

    @PreAuthorize("isAuthenticated()")
    @RequestMapping(path = "/transfer/user", method = RequestMethod.GET)
    public List<Transfer> getTransferHistory(Principal principal) {
        String currentUsername = principal.getName();
        return transferDao.getTransfersByUsername(currentUsername);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @RequestMapping(path = "/transfer/{id}", method = RequestMethod.GET)
    public List<Transfer> getTransferHistoryById(@PathVariable int id) {
        return transferDao.getTransferById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @RequestMapping(path = "/transfer/request", method = RequestMethod.POST)
    public Transfer requestTeBucks(@RequestBody BigMoneySent bMoney, Principal principal) {
        String requester = principal.getName();
        String sender = bMoney.getSenderUsername();
        BigDecimal amount = bMoney.getAmount();
        return transferDao.requestTeBucks(sender, requester, amount);
    }

    // Updated to call the correct method to approve the transfer
//    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")

    @PreAuthorize("isAuthenticated()")
    @RequestMapping(path = "/transfer/{id}/approve", method = RequestMethod.PUT)
    public boolean approveTransfer(@PathVariable int id) {
        return transferDao.updateTransferStatus(id, "Approved");
    }

    // Updated to call the correct method to deny the transfer
//    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PreAuthorize("isAuthenticated()")
    @RequestMapping(path = "/transfer/{id}/deny", method = RequestMethod.PUT)
    public boolean denyTransfer(@PathVariable int id) {
        return transferDao.updateTransferStatus(id, "Denied");

    }

    @PreAuthorize("isAuthenticated()")
    @RequestMapping(path = "/account/convert/usd", method = RequestMethod.PUT)
    public boolean convertToUsd(Principal principal) {
        String username = principal.getName();
        return transferDao.convertToUsd(username);
    }

    @PreAuthorize("isAuthenticated()")
    @RequestMapping(path = "/account/convert/tebucks", method = RequestMethod.PUT)
    public boolean convertToTeBucks(Principal principal) {
        String username = principal.getName();
        return transferDao.convertToTeBucks(username);
    }

}






//    @RequestMapping(path = "/transfer/users", method = RequestMethod.GET)
//    public Transfer userTransferReceipt() {
//        Transfer dummyTransfer = new Transfer();
//        return dummyTransfer;
//    }
//
//    @RequestMapping (path = "/transfer/{id}", method = RequestMethod.GET)
//    public Transfer STANDIN2(){
//        return STANDIN2();
//    }
//
//    @RequestMapping (path = "/transfer/user/approved", method = RequestMethod.GET)
//    public Transfer STANDIN3(){
//        return STANDIN3();
//    }
//
//    @RequestMapping (path = "/transfer/user/denied", method = RequestMethod.GET)
//    public Transfer STANDIN4(){
//        return STANDIN4();
//    }


