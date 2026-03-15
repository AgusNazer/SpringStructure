package com.agusdev.springapp.controller;

import com.agusdev.springapp.dto.CreatePatientRequest;
import com.agusdev.springapp.dto.PatientResponse;
import com.agusdev.springapp.service.IPatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

	@Autowired
	private final IPatientService PatientService;

	public PatientController(IPatientService PatientService) {
		this.PatientService = PatientService;
	}

	@PostMapping
	public ResponseEntity<PatientResponse> create(@RequestBody CreatePatientRequest request) {
		PatientResponse response = PatientService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/{patientId}")
	public ResponseEntity<PatientResponse> getByPatientId(@PathVariable Long patientId) {
		try {
			PatientResponse response = PatientService.getByPatientId(patientId);
			return ResponseEntity.ok(response);
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping
	public ResponseEntity<List<PatientResponse>> getAll() {
		List<PatientResponse> responses = PatientService.getAll();
		return ResponseEntity.ok(responses);
	}

	@DeleteMapping("/{patientId}")
	public ResponseEntity<Void> deleteByPatientId(@PathVariable Long patientId) {
		try {
			PatientService.deleteByPatientId(patientId);
			return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}
}


