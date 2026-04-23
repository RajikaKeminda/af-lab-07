package com.example.af_lab_07.repository;

import com.example.af_lab_07.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
    // Custom database queries can be defined here
}
