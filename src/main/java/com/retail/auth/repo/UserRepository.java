package com.retail.auth.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.retail.auth.pojo.User;

@Repository
public interface UserRepository extends MongoRepository<User,String>{

}
