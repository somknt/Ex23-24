package java3;

import java.util.HashMap;
import java.util.Map; 

public class NO_24_06_sample_program { 
	public static void main(String[] args) { 
		Map<String, String> productMap = new HashMap<>(); 
		productMap.put("P001", "りんご"); 
		productMap.put("P002", "みかん"); 
		productMap.put("P003", "バナナ"); 
		for (Map.Entry<String, String> entry : productMap.entrySet()) { 
			System.out.println(entry.getKey() + "：" + entry.getValue()); 
		} 
	} 
} 