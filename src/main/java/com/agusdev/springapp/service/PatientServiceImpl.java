package com.agusdev.springapp.service;

import com.agusdev.springapp.dto.CreatePatientRequest;
import com.agusdev.springapp.dto.PatientResponse;
import com.agusdev.springapp.entity.Patient;
import com.agusdev.springapp.repository.IPatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
		return new PatientResponse(saved.getIdPaciente(), saved.getName(), saved.getAge());
	}

	@Override
	public PatientResponse getByIdPaciente(Long idPaciente) {
		Patient patient = patientRepository.findByIdPaciente(idPaciente);
		if (patient == null) {
			throw new RuntimeException("Patient not found with idPaciente: " + idPaciente);
		}
		return new PatientResponse(patient.getIdPaciente(), patient.getName(), patient.getAge());
	}

	@Override
	public List<PatientResponse> getAll() {
		return patientRepository.findAll()
			.stream()
			.map(p -> new PatientResponse(p.getIdPaciente(), p.getName(), p.getAge()))
			.toList();
	}

	@Override
	public void deleteByIdPaciente(Long idPaciente) {
		Patient patient = patientRepository.findByIdPaciente(idPaciente);
		if (patient == null) {
			throw new RuntimeException("Patient not found with idPaciente: " + idPaciente);
		}
		patientRepository.deleteByIdPaciente(idPaciente);
	}
}


