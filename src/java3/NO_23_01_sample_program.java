package java3;

import java.util.HashSet;
import java.util.Set;

public class NO_23_01_sample_program { 
        public static void main(String[] args) {
        	
                Set<String> names = new HashSet<>(); 
                
                names.add("田中"); 
                names.add("鈴木"); 
                names.add("田中"); 
                names.add("山本"); 
                
                System.out.println(names); 
        } 
} 
 