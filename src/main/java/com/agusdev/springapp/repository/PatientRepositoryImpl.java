//package com.agusdev.springapp.repository;
//
//import com.agusdev.springapp.entity.Patient;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//import java.util.concurrent.atomic.AtomicLong;
//
//@Repository
//public class PatientRepositoryImpl implements IPatientRepository {
//
//	private final Map<Long, Patient> patients = new ConcurrentHashMap<>();
//	private final AtomicLong sequence = new AtomicLong(0);
//
//	@Override
//	public Patient findByIdPaciente(Long idPaciente) {
//		return patients.get(idPaciente);
//	}
//
//	@Override
//	public Patient save(Patient patient) {
//		if (patient.getIdPaciente() == null) {
//			patient.setIdPaciente(sequence.incrementAndGet());
//		}
//		patients.put(patient.getIdPaciente(), patient);
//		return patient;
//	}
//
//	@Override
//	public void deleteByIdPaciente(Long idPaciente) {
//		patients.remove(idPaciente);
//	}
//
//	@Override
//	public List<Patient> findAll() {
//		return new java.util.ArrayList<>(patients.values());
//	}
//}
//
//
