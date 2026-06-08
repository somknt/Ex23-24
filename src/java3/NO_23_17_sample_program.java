package java3;

import java.util.ArrayDeque;
import java.util.Deque; 
public class NO_23_17_sample_program { 
        public static void main(String[] args) { 
                Deque<String> stack = new ArrayDeque<>();  
                
                stack.addLast("A"); 
                stack.addLast("B"); 
                stack.addLast("C"); 
                
                System.out.println(stack.removeLast());  
                System.out.println(stack.removeLast());  
        } 
} 