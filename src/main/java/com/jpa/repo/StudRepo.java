package com.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpa.entity.Stud;

public interface StudRepo extends JpaRepository<Stud, Integer> {

}
