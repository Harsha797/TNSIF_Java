package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;


public class IOException {

	
	public static void main(String[] args) 
	{
		try {
			BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\hhars\\Downloads\\16"
					+ "MAR.txt"));
			String data=" ";
			while ((data=br.readLine())!=null) {
			
				System.out.println(data);
				
			}
			br.close();
		} catch (FileNotFoundException e) {
			System.out.println(e);
		} catch (java.io.IOException e) {
			System.out.println(e);
		}
		
	}
}
