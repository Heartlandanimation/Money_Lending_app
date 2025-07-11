package com.techelevator.tenmo.controller;


import com.techelevator.tenmo.dao.TransferDao;
import com.techelevator.tenmo.model.BigMoneySent;
import com.techelevator.tenmo.model.Transfer;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.security.Principal;

@RestController
public class TransferController {

    private TransferDao transferDao;


    public TransferController(TransferDao transferDao) {
        this.transferDao = transferDao;
    }

    @RequestMapping(path = "/transfer/send", method = RequestMethod.POST)
    public Transfer transferTeBucks(@RequestBody BigMoneySent bMoney, Principal principal){
        String sender = principal.getName();
        String receiver = bMoney.getSenderUsername();
        BigDecimal amount = bMoney.getAmount();
        return transferDao.transferTeBucks(sender, receiver, amount);
    }


    @RequestMapping (path = "/transfer/users", method = RequestMethod.GET)
    public Transfer transferTeBucks(@RequestBody Principal principal){
        String sender = principal.getName();
        String receiver = bMoney.getSenderUsername();
        BigDecimal amount = bMoney.getAmount();
        return transferDao.transferTeBucks(sender, receiver, amount);
    }




}
