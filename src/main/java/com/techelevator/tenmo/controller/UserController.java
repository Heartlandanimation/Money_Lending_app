package com.techelevator.tenmo.controller;

import com.techelevator.tenmo.dao.UserDao;
import com.techelevator.tenmo.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;

@PreAuthorize("isAuthenticated()")
public class UserController {

    private UserDao userDao;

    //Might need more Variables
    private Profile profile;

    //NEED CONSTRUCTOR WITH ALL THE PARAMS (for this specific class)


    public UserController(UserDao userDao, Profile profile) {
        this.userDao = userDao;
        this.profile = profile;
    }

    //Mapping #1 GET
    //This is not complete - NEED TO FILL IN THE PATHWAY, and CREATE PROFILE CLASS
    //PROFILE will list out all the private variables, constructors, getters for our USERS
    @RequestMapping(path = "/user", method = RequestMethod.GET)
    public User getUserProfile(Principal principal){

        String username = principal.getName(); //This will be a method that is called from the Principle Class
        User profile = userDao.getUserByUsername(username);

        return profile;
    }


    //ANDY said we don't need the following V

//    //THIS is the Put method to UPDATE our USER PROFILE
//    @RequestMapping(path = "/user", method = RequestMethod.PUT)
//    public Profile updateUserProfile(Principal principal,
//                                     @RequestBody UserProfileDto profile)
//    {
//        /*
//         * TODO: Call service class because extra business logic checks
//         *  or DB calls are needed
//         */
//        Profile updatedProfile = new Profile(userId, userName, passwordHash, role)
//        try {
//
//            updatedProfile = rofile.updateProfile(userId, userName, passwordHash, role);
//
//            // TODO: Service layer/class exceptions
//        } catch (UserNotFoundException e) {
//
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
//
//            // TODO: DAO exceptions
//        } catch (DaoException e) {
//
//            throw new ResponseStatusException(HttpStatus.CONFLICT, "ERROR: YOUR DATA IS CONFLICTED :/");
//
//        }
//
//        return updatedProfile;
//    }


}
