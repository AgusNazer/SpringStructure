package com.agusdev.springapp.service;

import com.agusdev.springapp.dto.CreatePatientRequest;
import com.agusdev.springapp.dto.PatientResponse;
import com.agusdev.springapp.entity.Patient;
import com.agusdev.springapp.repository.IPatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientServiceImpl implements IPatientService {
	@Autowired

	private final IPatientRepository patientRepository;

	public PatientServiceImpl(IPatientRepository patientRepository) {
		this.patientRepository = patientRepository;
	}

	@Override
	public PatientResponse create(CreatePatientRequest request) {
		Patient patient = new Patient();
		patient.setName(request.getName());
		patient.setAge(request.getAge());

		
		Patient saved = patientRepository.save(patient);
		return new PatientResponse(saved.getPatientId(), saved.getName(), saved.getAge());
	}

	@Override
	public PatientResponse getByPatientId(Long patientId) {
		Patient patient = patientRepository.findById(patientId).orElse(null);
		if (patient == null) {
			throw new RuntimeException("Patient not found with patientId: " + patientId);
		}
		return new PatientResponse(patient.getPatientId(), patient.getName(), patient.getAge());
	}

	@Override
	public List<PatientResponse> getAll() {
		return patientRepository.findAll()
			.stream()
			.map(p -> new PatientResponse(p.getPatientId(), p.getName(), p.getAge()))
			.toList();
	}

	@Override
	public void deleteByPatientId(Long patientId) {
		Patient patient = patientRepository.findById(patientId).orElse(null);
		if (patient == null) {
			throw new RuntimeException("Patient not found with patientId: " + patientId);
		}
		patientRepository.deleteById(patientId);
	}
}


