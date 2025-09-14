package com.retail.auth.controller;

import java.net.http.HttpHeaders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.retail.auth.AuthServiceApplication;
import com.retail.auth.pojo.User;
import com.retail.auth.service.CustomUserDetailService;
import com.retail.auth.utility.JWTUtils;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JWTUtils jwtUtils;
	
	@Autowired
	CustomUserDetailService userservice;
	
	/**
	 * method for registering new user
	 * @param user,  details that needs to be stored
	 * @return
	 */
	@PostMapping("/register")
	public ResponseEntity<?> registeruser(@RequestBody User user){
		return userservice.registerUser(user);
	}
	
	/**
	 * method handles login requests
	 * @param authRequest, login details of user
	 * @return
	 */
	@PostMapping("/login")
	public ResponseEntity<?> loginUser( @RequestBody @Valid User authRequest){

		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUserName(), authRequest.getPassword()));
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String token = jwtUtils.generateToken(userDetails);
		return new ResponseEntity<>(token,HttpStatus.OK);
		
	}
	
	/**
	 * To validate the user
	 * @return
	 */
	@PostMapping("/validUser")
	public ResponseEntity<?> validateUser(){
		return ResponseEntity.status(HttpStatus.OK).body("Valid User");
		
	}

}
