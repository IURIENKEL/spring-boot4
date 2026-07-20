package com.springenkel.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springenkel.course.entities.Category;
import com.springenkel.course.entities.User;

public interface CategoryRepository extends JpaRepository<Category, Long>{

}
