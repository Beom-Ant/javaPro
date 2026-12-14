package practice;

import java.util.Iterator;

public class Practice18 {

	public static void main(String[] args) {
		
		/*
		int sum = 0;
		
		for (int i = 1; i <= 20; i++) {
			if(i % 3 == 0) {
				sum += i;
			} 
		}
		
		System.out.println("합계: " + sum);
		*/
		
		
		/*
		int sum = 0;
		int ea = 0;
		
		for (int i = 1; i <= 30; i++) {
			if(i%2==0) {
				sum += i;
				ea++;
			}
		}
		System.out.println("합계: " + sum);
		System.out.println("개수: " + ea);
		*/
		
		for (int i = 1; i <= 9; i++) {
			
			if (i%7==0) {
				i *= i;
				}System.out.print("%d= " + i);
			
		}
		
	}
}