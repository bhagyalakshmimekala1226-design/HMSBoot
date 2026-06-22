package com.hms.model;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
   private Integer id;
   private String name;
   private Double salary;
   private String gender;
   private Integer age;
   private String specilization;
   
   @OneToMany(mappedBy = "doctor")
   @JsonIgnore
   private List<Patient> patients;
   public Doctor() {
	// TODO Auto-generated constructor stub
}
   public Doctor(Integer id, String name, Double salary, String gender, Integer age, String specilization,
		List<Patient> patients) {
	super();
	this.id = id;
	this.name = name;
	this.salary = salary;
	this.gender = gender;
	this.age = age;
	this.specilization = specilization;
	this.patients = patients;
   }
   public Integer getId() {
	return id;
   }
   public void setId(Integer id) {
	this.id = id;
   }
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public Double getSalary() {
	return salary;
   }
   public void setSalary(Double salary) {
	this.salary = salary;
   }
   public String getGender() {
	return gender;
   }
   public void setGender(String gender) {
	this.gender = gender;
   }
   public Integer getAge() {
	return age;
   }
   public void setAge(Integer age) {
	this.age = age;
   }
   public String getSpecilization() {
	return specilization;
   }
   public void setSpecilization(String specilization) {
	this.specilization = specilization;
   }
   public List<Patient> getPatients() {
	return patients;
   }
   public void setPatients(List<Patient> patients) {
	this.patients = patients;
   }
  
   
}
