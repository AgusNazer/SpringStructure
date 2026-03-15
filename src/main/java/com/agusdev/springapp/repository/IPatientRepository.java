package com.agusdev.springapp.repository;

import com.agusdev.springapp.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IPatientRepository extends JpaRepository<Patient, Long> {
	Optional<Patient> findById(Long patientId);
	Patient save(Patient patient);
	void deleteByPatientId(Long patientId);
	java.util.List<Patient> findAll();
}


