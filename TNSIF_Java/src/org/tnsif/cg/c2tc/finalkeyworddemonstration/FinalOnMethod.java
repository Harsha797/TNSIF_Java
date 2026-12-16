package org.tnsif.cg.c2tc.finalkeyworddemonstration;

class Bank1 {

	final void  showBankrules() {

		System.out.println("Rule : Minimum balance Rs.1000");
	}

	void interest() {
		System.out.println("Bank interest : 4%");
	}
}

class SavingsAccount extends Bank1 {

	void interest() {
		System.out.println("Bank interest : 6%");
	}
}

public class FinalOnMethod {
	public static void main(String[] args) {
		SavingsAccount sa=new SavingsAccount();
		sa.showBankrules();
		sa.interest();
		
		
	}
}
