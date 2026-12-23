package org.tnsif.cg.c2tc.lambdaexpdemo;

@FunctionalInterface
interface Bonus1 {

	double calculate(double salary);
}

public class LambdaWithOnePara {
	public static void main(String[] args) {
		Bonus1 bonus = salary -> salary * 10 / 100;
		double result = bonus.calculate(40000);

		System.out.println("Bonus :" + result);
	}
}
