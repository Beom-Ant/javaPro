package days03;

/**
 * @author beom
 * @date 2026. 11. 25. 오전 10:02:13
 * @subject 
 * @content 
 */
public class Ex02 {

	public static void main(String[] args) {
		// char(유니코드 2 바이트)
		// [][][][][][][][] [][][][][][][][]
		char grade = 'A';
		// 전세계 모든 코드를 총 통합한 것이 유니코드임
		
//		System.out.printf("%c\n",grade);
//		System.out.printf("%d\n",(int)grade);
		System.out.printf("%c(%d)\n",grade,(int)grade);
		System.out.printf("%c(%d)\n",'Z',(int)'Z');
		System.out.printf("%c(%d)\n",'a',(int)'a');
		System.out.printf("%c(%d)\n",'z',(int)'z');
		
		// 대문자 + 32 → 소문자 
		// 소문자 - 32 → 대문자
		
		System.out.printf("%c\n",'A'+32);
		System.out.printf("%c\n",'z'-32);
		
		
	}
}
