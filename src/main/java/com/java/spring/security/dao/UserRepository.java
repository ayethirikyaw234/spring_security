package com.java.spring.security.dao;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.java.spring.security.entity.User;



@Repository
public interface UserRepository extends JpaRepository<User, Long>{

	User findByUsername(String username);
}
