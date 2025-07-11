package com.techelevator.tenmo.controller;

import com.techelevator.tenmo.Service.UserChecks;
import com.techelevator.tenmo.dao.AccountDao;
import com.techelevator.tenmo.model.Account;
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
   private UserChecks userChecks;

    public AccountController(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    //GET.Balance method ONLY
    @RequestMapping(path = "/balance", method = RequestMethod.GET)
    public Account getAccountBalanceById(Principal principal){
        int userId = Integer.parseInt(principal.getName());
        Account account = accountDao.getBalanceByUserId(userId);
        return account;
    }

//    @RequestMapping(path = "/balance", method = RequestMethod.GET)
//    public Account getUserBalanceById( );
//

}
