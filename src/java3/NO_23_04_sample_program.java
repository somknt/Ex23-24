package java3;

import java.util.HashSet;
import java.util.Set; 

public class NO_23_04_sample_program { 
        public static void main(String[] args) { 
                Set<String> names = new HashSet<>(); 
                
                names.add("田中"); 
                names.add("鈴木"); 
                names.add("山本"); 
                names.remove("鈴木"); 
                
                System.out.println(names); 
        } 
} 