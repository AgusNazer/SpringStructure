package com.agusdev.springapp.entity;

public class Patient {
	private Long idPaciente;
	private String name;
	private int age;
	private String email;

	public Patient() {
	}

	public Patient(Long idPaciente, String name, int age, String email) {
		this.idPaciente = idPaciente;
		this.name = name;
		this.age = age;
		this.email = email;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}


