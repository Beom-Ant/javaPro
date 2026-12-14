package days02;

public class Ex10_02 {

	public static void main(String[] args) {
		
	       String name = "오영범";
	       byte kor = 56;
	       byte eng = 87;
	       byte mat = 5;
	       
	       short tot = (short) (kor + eng + mat);
	       double avg = (double)tot/3;
	       
       System.out.printf("이름: %s, 국어: %d, 영어: %d, 수학: %d, 총점: %d, 평균: %f\n", name, kor, eng, mat, tot, avg);
      
	}
}
