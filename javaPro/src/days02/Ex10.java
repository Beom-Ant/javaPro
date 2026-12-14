package days02;

public class Ex10 {
	
	public static void main(String[] args) {
		
		String name = "오영범";
//		byte kor = 83;
//		byte eng = 75;
//		byte mat = 6;
		
		byte kor = 83, eng = 75, mat = 6;
		
		short tot = (short) (kor + eng + mat); 
		
		
		System.out.println("국어 점수: " + kor + "점, 영어 점수: " + eng + "점, 수학 점수: " + mat + "점 \n총합 점수: " + tot + "점");

	
	}

}
