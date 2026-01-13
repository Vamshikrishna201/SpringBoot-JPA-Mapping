package com.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Laptop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String brand;

    @OneToOne
    @JoinColumn(name = "student_id", unique = true)
    private Stud student;

    public Laptop() {}

    public Laptop(Integer id, String brand, Stud student) {
        this.id = id;
        this.brand = brand;
        this.student = student;
    }

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public Stud getStudent() {
		return student;
	}

	public void setStudent(Stud student) {
		this.student = student;
	}
	
}
