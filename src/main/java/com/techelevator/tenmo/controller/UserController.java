package com.techelevator.tenmo.controller;

import com.techelevator.tenmo.dao.UserDao;
import com.techelevator.tenmo.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;


import java.security.Principal;
import java.util.ArrayList;
import java.util.List;


//@PreAuthorize("isAuthenticated()")
@RequestMapping("")
@RestController
public class UserController {

    private UserDao userDao;

    public UserController(UserDao userDao) {
        this.userDao = userDao;
    }

    //Mapping #1 GET
    //This is not complete - NEED TO FILL IN THE PATHWAY, and CREATE PROFILE CLASS
    //PROFILE will list out all the private variables, constructors, getters for our USERS
    @RequestMapping(path = "/usernames", method = RequestMethod.GET)
    public List<String> getAllUsernames() {
        return userDao.getAllUsernames();
    }

}
