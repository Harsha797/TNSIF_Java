package org.tnsif.cg.c2tc.lambdaexpdemo;
@FunctionalInterface
interface Salary{
	
	
	double calculate(double salary,double bonusPercentage);
	
}



public class LambdaWithTwoPara {
public static void main(String[] args) {
	Salary sal=(salary,bonus)->salary+(salary*bonus/100);
	
	double result=sal.calculate(40000, 10);
	
	System.out.println("Total salary after bonus :"+result);

}
}
