package org.tnsif.cg.c2tc.oops;

	class ShopBill{
		
		
		double calculateBill(double price) {
			return price;
		}
		
		double calculateBill(double price,int quantity) {
			return price*quantity;
		}
		double calculateBill(double price,int quantity,double discountPercent) {
			double total= price*quantity;
			return total-(total-discountPercent/100);
			
		}
		
	}



public class MethodOverloadingDemo {
public static void main(String[] args) {

	
	
	ShopBill bill=new ShopBill();
	System.out.println("Single item bill :"+bill.calculateBill(100));
	System.out.println("bill for 3 items :"+bill.calculateBill(100,3 ));
	System.out.println("bill with 10% discount"+bill.calculateBill(100, 3, 10));
	
	
}
}
