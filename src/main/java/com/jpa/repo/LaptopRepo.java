package com.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpa.entity.Laptop;

public interface LaptopRepo extends JpaRepository<Laptop, Integer> {

}
