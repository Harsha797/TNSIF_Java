package org.tnsif.cg.c2tc.collections;

import java.util.Stack;

public class StackDemo {
public static void main(String[] args) {
	Stack<String> st=new Stack<>();
	st.push("Type A");
	st.push("Type B");
	st.push("delete C");
	System.out.println("Stack :"+st);
	System.out.println("peek "+st.peek());
	System.out.println("Remove the element :"+st.pop());	
	System.out.println("Remove the element :"+st.pop());	
	System.out.println("Remaining :"+st);
	System.out.println("Is Stack Empty"+st.isEmpty());
}
}
