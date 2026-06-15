package com.springenkel.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springenkel.course.entities.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
