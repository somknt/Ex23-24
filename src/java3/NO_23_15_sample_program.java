package java3;

import java.util.Map;
import java.util.TreeMap; 
public class NO_23_15_sample_program { 
	public static void main(String[] args) { 
		Map<String, String> products = new TreeMap<>(); 
		
		products.put("P003", "バナナ"); 
		products.put("P001", "りんご"); 
		products.put("P002", "みかん");
		
		System.out.println(products); 
		
	} 
} 