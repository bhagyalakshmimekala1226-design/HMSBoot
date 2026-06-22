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
import com.hms.model.Patient;
import com.hms.service.PatientService;
@RestController
@RequestMapping("/patients")
public class PatientController {
	private PatientService service;
	public PatientController(PatientService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<?> savepatient(@RequestBody Patient patient){
		Patient obj = service.savepatient(patient);
		if(obj != null) {
			return new ResponseEntity<>("Patient added succesfully..",HttpStatus.OK);
		}else {
			return new ResponseEntity<>("Error in adding patient..",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@GetMapping
	public ResponseEntity<?> getAllPatients(){
		List<Patient> patList = service.getAllPatients();
		if(patList.size() != 0) {
			return new ResponseEntity<>(patList, HttpStatus.FOUND);
		}else {
			return new ResponseEntity<>("Empty patient list...", HttpStatus.NO_CONTENT);
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> searchPatient(@PathVariable Integer id){
		Patient patient = service.searchPatient(id);
		if(patient.getId() != null) {
			return new ResponseEntity<>(patient,HttpStatus.FOUND);
		}else {
			return new ResponseEntity<>("Patient not foumd...",HttpStatus.NOT_FOUND);
		}
	}
	
	@PutMapping
	public ResponseEntity<?> updatePatient(@RequestBody Patient patient){
		Patient obj = service.searchPatient(patient.getId());
		if(obj.getId() != null) {
			service.savepatient(patient);
			return new ResponseEntity<>("Patient updated...",HttpStatus.OK);
		}else {
			return new ResponseEntity<>("Invaild patient id...",HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deletePatient(@PathVariable Integer id){
		Patient obj = service.searchPatient(id);
		if(obj.getId() != null) {
			service.deletePatient(id);
			return new ResponseEntity<>("Patient deleted...",HttpStatus.OK);
		}else {
			return new ResponseEntity<>("Invaild patient id...",HttpStatus.BAD_REQUEST);
		}
	}	
}