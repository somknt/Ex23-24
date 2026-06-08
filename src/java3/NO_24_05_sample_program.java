package java3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set; 

public class NO_24_05_sample_program { 
	public static void main(String[] args) { 
		List<String> sampleList = new ArrayList<>(); 
		
		sampleList.add("Java"); 
		sampleList.add("Python"); 
		sampleList.add("Java"); 
		sampleList.add("C"); 
		
		Set<String> sampleSet = new HashSet<>(sampleList); 
		
		System.out.println("元のList：" + sampleList); 
		System.out.println("重複削除後：" + sampleSet); 
	} 
} 