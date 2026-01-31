package com.virtusa.telecom.user.user_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.virtusa.telecom.user.user_service.dto.UserRegistrationRequest;
import com.virtusa.telecom.user.user_service.dto.UserRegistrationResponse;
import com.virtusa.telecom.user.user_service.service.UserService;
import com.virtusa.telecom.user.user_service.systemconstants.UserConstants;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/register")
public class UserController {
	
	private final UserService userService;

	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}
	
	@PostMapping
	public ResponseEntity<UserRegistrationResponse> register(@Valid @RequestBody UserRegistrationRequest request) 
	{
		userService.registerUser(request);
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new UserRegistrationResponse(UserConstants.STATUS_201,UserConstants.MESSAGE_201));
	}
	

}
