package com.techelevator.tenmo.controller;

import org.springframework.security.access.prepost.PreAuthorize;

@PreAuthorize("isAuthenticated()")
public class UserController {
}
