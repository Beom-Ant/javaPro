package days04;

public class Ex04_02 {

	public static void main(String[] args) {
		
		char a = 'x';
		
		// 1) a 문자가 숫자인지 체크하는 수식
		/*
		 1. a == '0' || a == '1' || a == '2' || ... || a == '9'
		 2. a == 48 || a == 49 || a == 50 || ... || a == 57
		 3. 48 <= a <= 57
		 4. '0' <= a <= '9' 
		 */
		
		// 2) a 문자가 대문자인지 체크하는 수식
		/*
		1. a == 'A' || a == 'B' || a == 'C' || ... || a == 'Z'
		2. a == 65 || a == 66 || a == 67 || ... || a == 90
		3. 65 <= a && a <= 90
		4. 'A' <= a && a <= 'Z'
		*/
		
		// 3) a 문자가 소문자인지 체크하는 수식
		/*
		1. a == 'a' || a == 'b' || a == 'c' || ... || a == 'z'
 		2. a == 97 || a == 98 || a == 99 || ... || a == 122
		3. 97 <= a && a <= 122
		4. 'a' <= a && a <= 'z'
		 */
		
		// 4) a 가 알파벳인지 체크하는 수식
		/*
		   ('a' <= a && a <= 'z') || ('A' <= a && a <= 'Z')
		*/
		
		
		// Alt + Shift + A
	      System.out.printf("'%c'(%d)\n", '0', (int)'0');
	      System.out.printf("'%c'(%d)\n", '1', (int)'1');
	      System.out.printf("'%c'(%d)\n", '2', (int)'2');
	      System.out.printf("'%c'(%d)\n", '3', (int)'3');
	      System.out.printf("'%c'(%d)\n", '4', (int)'4');
	      System.out.printf("'%c'(%d)\n", '5', (int)'5');
	      System.out.printf("'%c'(%d)\n", '6', (int)'6');
	      System.out.printf("'%c'(%d)\n", '7', (int)'7');
	      System.out.printf("'%c'(%d)\n", '8', (int)'8');
	      System.out.printf("'%c'(%d)\n", '9', (int)'9');
	}
}
