package java3;

import java.util.HashSet;
import java.util.Set; 

public class NO_23_02_sample_program { 
        public static void main(String[] args) { 
        	
                Set<String> names = new HashSet<>(); 
                
                System.out.println(names.add("田中")); 
                System.out.println(names.add("鈴木")); 
                System.out.println(names.add("田中")); 
        } 
} 