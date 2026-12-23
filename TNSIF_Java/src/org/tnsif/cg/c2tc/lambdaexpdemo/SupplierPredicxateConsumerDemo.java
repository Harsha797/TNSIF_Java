package org.tnsif.cg.c2tc.lambdaexpdemo;

import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class SupplierPredicxateConsumerDemo {
public static void main(String[] args) {
	Supplier<String> bookingId=()->"MOV12345";
	
	Predicate<Integer> checkAge=age->age>=18;
	
	
	Consumer<String> confirmation=id->System.out.println("Booking Confirmed :"+id);
	
	
	int age=20;
	System.out.println("Booking id :"+bookingId.get());
	
	if (checkAge.test(age)) {
		confirmation.accept(bookingId.get());
		
	}else {
		System.out.println(" Booking not allowed");
	}
	
	
}
}
