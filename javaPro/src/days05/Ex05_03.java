package days05;

import java.io.IOException;

public class Ex05_03 {
	
	public static void main(String[] args) throws IOException {
		
		  int ch ;
	      
	      System.out.print("> 한 문자 입력: ");
	      ch = System.in.read();      
	      System.out.println( ch );

	      // 엔터키: \r\n 13, 10 제거
	      System.in.read(); // 13
	      System.in.read(); // 10
	      
//	      System.in.skip( System.in.available() );
	      
	      System.out.print("> 한 문자 입력: ");
	      ch =  System.in.read();      
	      System.out.println( ch );
	       
	      
	      System.out.println("end.");
		
		/*
		char ch;
		
		System.out.print("> 한 문자 입력: ");
		ch = (char) System.in.read();
		
		System.out.println(ch);
		*/
		
		
	}

}
