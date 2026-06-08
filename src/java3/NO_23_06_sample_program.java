package java3;

import java.util.HashSet;
import java.util.Set; 

public class NO_23_06_sample_program { 
        public static void main(String[] args) { 
                Set<String> setA = new HashSet<>(); 
                Set<String> setB = new HashSet<>(); 
                
                setA.add("田中"); 
                setA.add("鈴木"); 
                setB.add("鈴木"); 
                setB.add("山本"); 
                setA.retainAll(setB); 
                
                System.out.println(setA); 
        } 
} 