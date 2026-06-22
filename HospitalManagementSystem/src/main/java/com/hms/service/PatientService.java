package com.hms.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.model.Doctor;
import com.hms.model.Patient;
import com.hms.repository.PatientRepository;
@Service
public class PatientService {
	private PatientRepository repository;
	public PatientService(PatientRepository repository) {
		this.repository = repository;
	}
	public Patient savepatient(Patient patient) {
		return repository.save(patient);
	}
	public List<Patient> getAllPatients() {
		return repository.findAll();
	}
	public Patient searchPatient(Integer id) {
		return repository.findById(id).orElse(new Patient());
	}
	public void deletePatient(Integer id) {
		repository.deleteById(id);
		
	}
	
}