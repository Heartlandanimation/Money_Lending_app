package com.techelevator.tenmo.controller;

import com.techelevator.tenmo.dao.AccountDao;
import com.techelevator.tenmo.dao.UserDao;
import com.techelevator.tenmo.model.User;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.security.Principal;

@RestController
@RequestMapping
public class AccountController {

    private AccountDao accountDao;

    public AccountController(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    //GET.Balance method ONLY
    @RequestMapping(path = "/balance", method = RequestMethod.GET)
    public User getUserBalance(Principal principal){

        User user = accountDao.getUserByUsername(username);
        String username = principal.getName();
        BigDecimal balance = accountDao.getBalanceByUserName(username);
        user.getBalance(balance);

        return user;
    }





}
