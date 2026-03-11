package com.agusdev.springapp.dto;

public class PatientResponse {
	private Long idPaciente;
	private String name;
	private int age;

	public PatientResponse() {
	}

	public PatientResponse(Long idPaciente, String name, int age) {
		this.idPaciente = idPaciente;
		this.name = name;
		this.age = age;
	}

	public Long getIdPaciente() {
		return idPaciente;
	}

	public void setIdPaciente(Long idPaciente) {
		this.idPaciente = idPaciente;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
}


