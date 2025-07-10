package com.techelevator.tenmo.controller;

import com.techelevator.tenmo.dao.UserDao;
import com.techelevator.tenmo.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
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
    @RequestMapping(path = "/usernames", method = RequestMethod.GET)
    @PreAuthorize("isAuthenticated()")
    public List<String> getAllUsernamesExcluding(@RequestParam(required = true) String excludeUsername) {
        if (excludeUsername == null || excludeUsername.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "excludeUsername query parameter is required");
        }
        return userDao.getAllUsernamesExcluding(excludeUsername);
    }
}