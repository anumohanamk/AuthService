package com.retail.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.retail.auth.repo.UserRepository;

@Service
public class CustomUserDetailService implements UserDetailsService{
	
	
	@Autowired
	UserRepository userRepo;
	
	@Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); 
    }

	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
		System.out.println("inside userDetail Service "+userName);
		com.retail.auth.pojo.User user = userRepo.findById(userName).orElseThrow(()->new UsernameNotFoundException("User Not Found"));
		return User.withUsername(userName).password(user.getPassword()).build();

	}
	
	public ResponseEntity<?> registerUser(com.retail.auth.pojo.User user) {
		user.setPassword(passwordEncoder().encode(user.getPassword()));
		userRepo.save(user);
		return new ResponseEntity<>("User Details Stored successfully",HttpStatus.OK);
	}
}
