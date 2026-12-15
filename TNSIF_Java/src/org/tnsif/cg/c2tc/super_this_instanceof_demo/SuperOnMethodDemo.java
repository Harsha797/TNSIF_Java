package org.tnsif.cg.c2tc.super_this_instanceof_demo;

class Patient1 {

	String patientID = "P201";
	String name = "Suresh";

	void showBill() {
		System.out.println("Patient ID: " + patientID);
		System.out.println("name: " + name);

	}

}

class InsuredPatient1 extends Patient1 {
	String insuredCompany = "Star Health";

	void showBill() {
		super.showBill();
		System.out.println("Insurance :" + insuredCompany);
		
	}
}
	public class SuperOnMethodDemo {
		public static void main(String[] args) {

			InsuredPatient1 ip = new InsuredPatient1();
			ip.showBill();

		}
	}
