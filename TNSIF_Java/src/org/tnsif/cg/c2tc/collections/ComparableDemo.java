package org.tnsif.cg.c2tc.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class Person implements Comparable<Person>
{
	String name;
	int age;
	public Person(String name, int age) {
	
		this.name = name;
		this.age = age;
	}
	
	void display() {
		System.out.println("name: "+name +"   Age :"+age);
	}

	@Override
	public int compareTo(Person o) {
		return this.name.compareTo(o.name);
	}
	
	
}


public class ComparableDemo {
	public static void main(String[] args) {

		
		ArrayList<Person> people=new ArrayList<Person>();
		people.add(new Person("John", 30));
		people.add(new Person("Anil", 37));
		people.add(new Person("Sagar", 24));
		people.add(new Person("Nikil", 22));
		
		Collections.sort(people);
		for (Person person : people) {
			
			
			person.display();
		}
		
		
	}
}
