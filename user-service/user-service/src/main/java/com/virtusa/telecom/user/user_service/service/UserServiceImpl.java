package com.virtusa.telecom.user.user_service.service;

import org.springframework.stereotype.Service;

import com.virtusa.telecom.user.user_service.dto.UserRegistrationRequest;
import com.virtusa.telecom.user.user_service.entity.User;
import com.virtusa.telecom.user.user_service.exception.DuplicateUserException;
import com.virtusa.telecom.user.user_service.repository.UserRepository;
import com.virtusa.telecom.utility.commonlib.AesEncryptor;

@Service
public class UserServiceImpl implements UserService {
	
	public final UserRepository userRepo;
	public final AesEncryptor aesUtil;
	
	

	public UserServiceImpl(UserRepository userRepo, AesEncryptor aesUtil) {
		super();
		this.userRepo = userRepo;
		this.aesUtil = aesUtil;
	}


	@Override
	public User registerUser(UserRegistrationRequest request) {

	    if (userRepo.existsByEmailOrPhoneNumber( 

	            aesUtil.encrypt(request.getEmail()),aesUtil.encrypt(request.getPhoneNumber()) )) { 

	        throw new DuplicateUserException(); 

	    } 

	    User user = new User(); 

	    user.setFirstName(aesUtil.encrypt(request.getFirstName())); 

	    user.setLastName(aesUtil.encrypt(request.getLastName())); 

	    user.setEmail(aesUtil.encrypt(request.getEmail())); 

	    user.setPhoneNumber(aesUtil.encrypt(request.getPhoneNumber())); 

	    user.setPasswordHash(request.getPassword()); 

	    user.setActive(request.isActive());

	    userRepo.save(user);   

	    //notificationProducer.publishUserRegisteredEvent(user);

	    return user; 
	}

}
