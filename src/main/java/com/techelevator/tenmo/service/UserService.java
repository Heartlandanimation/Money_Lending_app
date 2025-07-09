package com.techelevator.service;

import com.techelevator.dao.UserDao;
import com.techelevator.exception.UserNotFoundException;
import com.techelevator.model.User;
import com.techelevator.model.Profile;
import com.techelevator.model.dto.UserProfileDto;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User updateUser(String username, UserDto userProfile){

        // 1.  Call getUserByUsername() from userDao to get a User object
        User user = userDao.getUserByUsername(username);

        if(user == null){
            throw new UserNotFoundException("ERROR: user not found: " + username);
        }

        // 2. Get the userId from the User object
        int userId = user.getId();

        // 3. Call the updateUserProfile() from the userDao with the userId
        User updatedUser = userDao.updateUser(userId, userProfile);

        return updatedProfile;
    }

}
