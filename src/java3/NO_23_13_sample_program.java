package java3;

import java.util.HashMap;
import java.util.Map; 

public class NO_23_13_sample_program { 
	public static void main(String[] args) { 
		Map<String, String> products = new HashMap<>(); 
		products.put("P001", "りんご"); 
		products.put("P002", "みかん"); 
		
		System.out.println(products.containsKey("P001")); 
		System.out.println(products.containsValue("バナナ")); 
	} 
} 
