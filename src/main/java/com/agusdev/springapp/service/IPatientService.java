package com.agusdev.springapp.service;

import com.agusdev.springapp.dto.CreatePatientRequest;
import com.agusdev.springapp.dto.PatientResponse;
import java.util.List;

public interface IPatientService {
	PatientResponse create(CreatePatientRequest request);
	PatientResponse getByIdPaciente(Long idPaciente);
	List<PatientResponse> getAll();
	void deleteByIdPaciente(Long idPaciente);
}


