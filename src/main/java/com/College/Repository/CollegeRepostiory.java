package com.College.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.College.Entity.CollegeEntity;

public interface CollegeRepostiory extends JpaRepository<CollegeEntity,Integer> {

}
