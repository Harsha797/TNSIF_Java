package org.tnsif.cg.c2tc.finalkeyworddemonstration;





public class FinalOnVariable {
public static void main(String[] args) {
	
  final String Bank_Name="SBI Bank";
  final double Min_Balance=1000;
  final long accountNumber=1011;
  
  double balance=5000;
  double withdrawAmount=2000;
  
  System.out.println("Bank :"+Bank_Name);
  System.out.println("Account no "+accountNumber);
  
  if (balance-withdrawAmount>=Min_Balance) {
	
	  
	  balance=balance-withdrawAmount;
	  System.out.println("Withdraw :"+withdrawAmount);
}else {

	
	
	System.out.println("Insuffient balance");
}
  
  System.out.println("balance :"+balance);
	
}
}
