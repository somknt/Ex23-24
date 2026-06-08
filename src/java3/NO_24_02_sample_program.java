package java3;

import java.util.HashSet;
import java.util.Set; 
public class NO_24_02_sample_program { 
	public static void main(String[] args) { 
		Set<String> users = new HashSet<>(); 
		
		users.add("田中"); 
		users.add("鈴木"); 
		users.add("田中"); 
		
		System.out.println(users); 
	} 
 } 