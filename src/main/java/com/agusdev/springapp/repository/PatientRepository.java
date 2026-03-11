package com.agusdev.springapp.repository;

import com.agusdev.springapp.entity.Patient;

public interface PatientRepository {
	Patient findByIdPaciente(Long idPaciente);
	Patient save(Patient patient);
	void deleteByIdPaciente(Long idPaciente);
	java.util.List<Patient> findAll();
}


