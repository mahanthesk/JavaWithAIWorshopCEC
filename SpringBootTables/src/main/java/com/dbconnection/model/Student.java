package com.dbconnection.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // to create table
@Table(name="students") //to change table name
public class Student {
	@Id // primary key
	@GeneratedValue(strategy =  GenerationType.IDENTITY) // auto increment
	private Long id;
	
	private String name;
	
	private String email;
	
}
