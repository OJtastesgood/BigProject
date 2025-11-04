package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.category;

public interface categoryRepository extends JpaRepository<category,Long>{
    
}
