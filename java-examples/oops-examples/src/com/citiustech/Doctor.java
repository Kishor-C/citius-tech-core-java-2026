package com.citiustech;

public class Doctor extends Person {
	private int doctorId;
	private String specialization;
	public Doctor() {
		System.out.println("Doctor()");
	}
	public Doctor(int doctorId, String name, long phone, String specialization) {
		super(name, phone); //Person(String, long)
		this.doctorId = doctorId;
		this.specialization = specialization;
		System.out.println("Doctor(String, long, String)");
	}
	@Override
	public String toString() {
		return super.toString()+", Specialization="+specialization;
	}
	public int getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}
	public String getSpecialization() {
		return specialization;
	}
	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}	
}
