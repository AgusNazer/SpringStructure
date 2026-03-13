package com.agusdev.springapp.repository;

import com.agusdev.springapp.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPatientRepository extends JpaRepository<Patient, Long> {
	Patient findByIdPaciente(Long idPaciente);
	Patient save(Patient patient);
	void deleteByIdPaciente(Long idPaciente);
	java.util.List<Patient> findAll();
}


