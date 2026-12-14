package practice;

import java.util.Arrays;

public class Practice28 {

	public static void main(String[] args) {

		int [] lotto = new int[6];
	      
	      boolean isDuplicate= false;     
	      int index = 0;
	      int n;
	      
	      while (index <= 5) {
	         do {
	            isDuplicate = false;
	            n = (int)(Math.random()*45)+1;
	            System.out.println(n);
	           
	            for (int i = 0; i < index; i++) {
	               if( lotto[i] == n ) {
	                  isDuplicate = true;
	                  break;
	               }
	            }
	         } while (isDuplicate);         
	         lotto[index++] = n;
	         System.out.println( Arrays.toString(lotto)  );
	      } 
	      
	      

	   }

	

	}


