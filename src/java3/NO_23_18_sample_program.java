package java3;

import java.util.ArrayDeque;
import java.util.Deque; 

public class NO_23_18_sample_program { 
        public static void main(String[] args) { 
                Deque<String> queue = new ArrayDeque<>();
                
                queue.addLast("A"); 
                queue.addLast("B"); 
                queue.addLast("C"); 
                
                System.out.println(queue.removeFirst());  
                System.out.println(queue.removeFirst());  
        } 
} 