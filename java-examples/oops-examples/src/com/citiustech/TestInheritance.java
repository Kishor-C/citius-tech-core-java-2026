package com.citiustech;

public class TestInheritance {
	public static void main(String[] args) {
		Person person1 = new Person();
		System.out.println("-------------------------");
		Person person2 = new Person("Raj", 92392393L);
		System.out.println("-------------------------");
		Doctor doctor1 = new Doctor();
		System.out.println("-------------------------");
		Doctor doctor2 = new Doctor(12345, "Vittal", 9392932923L, "ENT");
		printDoctor(doctor1);
		printDoctor(doctor2);
	}
	
	public static void printDoctor(Doctor doctor) {
		System.out.println(doctor); // doctor.toString()
		System.out.println("Id = "+doctor.getDoctorId()+
				", Name = "+doctor.getName()+
				", Phone = "+doctor.getPhone()+
				", Specialization = "+doctor.getSpecialization()
				);
		System.out.println("___________________________________");
	}
}
