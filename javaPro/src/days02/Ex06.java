package days02;

public class Ex06 {
	
	public static void main(String[] args) {
		// 각 이름, 등급, 나이, 키 변수를 선언하고 
	    // 임의의 값으로 초기화하여 아래 출력형식으로 출력하는 코딩을 하세요.
	    // [출력형식]
	    // 이름: "이창익", 등급: 'B', 나이: 20살, 키: 184.32cm
		
		String name = "오영범";
		char grade = 'D';
		int age = 32;
		double height = 198.24;
		
		System.out.println("이름: \"" + name + "\", 등급: \'" + grade + "\', 나이: " + age + "살, 키: " + height + "cm");
		
		System.out.println("^".repeat(50));
		
		name = "홍길동";
		grade = 'F';
		age = 28;
		height = 294.86;
		
		System.out.println("이름: \"" + name + "\", 등급: \'" + grade + "\', 나이: " + age + "살, 키: " + height + "cm");
		
		System.out.println("^".repeat(50));
				
		name = "둘리";
		grade = 'A';
		age = 15975;
		height = 127.24;
		
		System.out.printf("이름: \"%s\", 등급: \'%c\', 나이: %d살, 키: %fcm",name,grade,age,height);

	}

}
