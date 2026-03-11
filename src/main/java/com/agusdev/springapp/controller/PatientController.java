package com.agusdev.springapp.controller;

import com.agusdev.springapp.dto.CreatePatientRequest;
import com.agusdev.springapp.dto.PatientResponse;
import com.agusdev.springapp.service.IPatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

	private final IPatientService IPatientService;

	public PatientController(IPatientService IPatientService) {
		this.IPatientService = IPatientService;
	}

	@PostMapping
	public ResponseEntity<PatientResponse> create(@RequestBody CreatePatientRequest request) {
		PatientResponse response = IPatientService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/{idPaciente}")
	public ResponseEntity<PatientResponse> getByIdPaciente(@PathVariable Long idPaciente) {
		PatientResponse response = IPatientService.getByIdPaciente(idPaciente);
		return ResponseEntity.ok(response);
	}

	@GetMapping
	public ResponseEntity<List<PatientResponse>> getAll() {
		List<PatientResponse> responses = IPatientService.getAll();
		return ResponseEntity.ok(responses);
	}

	@DeleteMapping("/{idPaciente}")
	public ResponseEntity<Void> deleteByIdPaciente(@PathVariable Long idPaciente) {
		IPatientService.deleteByIdPaciente(idPaciente);
		return ResponseEntity.noContent().build();
	}
}


