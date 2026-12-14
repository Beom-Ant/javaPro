package days02;

public class Ex05 {
	
	public static void main(String[] args) {
		// 이름, 등급(A,B,C,D,F), 나이, 키 변수 선언 -> 출력
		
		String name = "오영범";
		char grade = 'D';
		int age = 32;
		double height = 196.50;
	
		System.out.println("이름: " + name + ", " + "등급: " + grade + "등급, "+ "나이: " + age + "세, " + "키: " + height + "cm");
		
		String code = "Alexander";
		int year = 1957;
		String job = "conquer";
		
		System.out.println(code + "는 " + year + "년에 전 세계를 " + job + "했다.");
		
		String who = "오영범";
		int when = 2026;
		String what = "IT 수업";
		String how = "요령있게";
		String where = "쌍용정보교육센터";
		String why = "취업";
		
		System.out.println(who + "는 " + when + "년 11월 23일에 " + where + "에서 " + what + "을 " + how + " 수강했다. 오로지 " + why + "을 하기 위해서..");
	}

}
