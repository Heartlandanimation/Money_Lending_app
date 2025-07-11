package com.techelevator.tenmo.Service;



public class UserChecks {

    //Step 3
    //If () my tenmo_user.user_id DOES NOT match account_te.user_id
        //DO not allow the user to view it

    //If () they do match, they are allow to view it


    //Step 4

    //I want to send money to another person

    //If account DOES not exist
        //return status code of error type

    //if I don't have enough money in my account
        //return status code of error type

    //If sending money to account_id that is owned by user_id
        //return status code of error type (you can't send money to yourself)

    //If sending zero or negative amount
        //return status code of error type

    // if no errors^
        //sending money is always set to = true, and it goes through
        //"a Sending transfer has an initial status of approved."

}
