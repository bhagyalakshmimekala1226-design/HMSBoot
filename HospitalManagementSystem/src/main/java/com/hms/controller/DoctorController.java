package com.hms.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.model.Doctor;
import com.hms.service.DoctorService;
@RestController
@RequestMapping("/doctors")
public class DoctorController {
  private DoctorService service;
  public DoctorController(DoctorService service) {
	this.service = service;
  }
  @PostMapping
  public ResponseEntity<?> saveDoctor(@RequestBody Doctor doctor){
	 Doctor obj = service.saveDoctor(doctor);
	 if(obj !=null) {
		 return new ResponseEntity<>("Doctor adding successfully..",HttpStatus.ACCEPTED);
		 
	 }else {
		 return new ResponseEntity<>(" Error in adding  Doctor ..",HttpStatus.BAD_REQUEST);
	 }
  }
  
  @GetMapping 
  public ResponseEntity<?> getAllDoctosr(){
		List<Doctor> docList = service.getAllDoctors();
		if(docList.size() !=0) {
			return new ResponseEntity<>(docList,HttpStatus.FOUND);
			
		}else {
			return new ResponseEntity<>("Empty doctors list",HttpStatus.NO_CONTENT);
			
			
		}
		 
  }
  
  @GetMapping("/{id}")
 public ResponseEntity<?> searchDoctor(@PathVariable Integer id){
	  Doctor doctor = service. searchDoctor(id);
	  if(doctor.getId() !=null) {
		  return new ResponseEntity<> (doctor , HttpStatus.FOUND);
		  
	  }else {
		  return new ResponseEntity<> ("Doctor not found...", HttpStatus.NOT_FOUND);
		  
	  }
  }
  
  @PutMapping
  public ResponseEntity<?> updateDoctor(@RequestBody Doctor doctor){
	  Doctor obj = service. searchDoctor(doctor.getId());
	  if(obj.getId() !=null) {
		  service.saveDoctor(doctor);
		  return new ResponseEntity<> ("Doctor updated..." , HttpStatus.OK);
		  
	  }else {
		  return new ResponseEntity<> ("Invalid Doctor id", HttpStatus.BAD_REQUEST);
		  
	  }
  
  }
  
  @DeleteMapping("/{id}")
  public ResponseEntity<?> deleteDoctor(@PathVariable Integer id){
	  Doctor obj = service. searchDoctor(id);
	  if(obj.getId() !=null) {
		  service.deleteDoctor(id);
		  return new ResponseEntity<> ("Doctor deletd..." , HttpStatus.OK);
		  
	  }else {
		  return new ResponseEntity<> ("Invalid Doctor id", HttpStatus.BAD_REQUEST);
		  
	  }
	  
  }
}

