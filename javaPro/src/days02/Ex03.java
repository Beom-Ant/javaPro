package days02;

public class Ex03 {
	
	public static void main(String[] args) {
		
		// , 콤마: 나열 연산자
		String name = "오영범", firstName, lastName, fullName;
		
//		name = "오영범";
		System.out.println(name);		
		
		System.out.println("-".repeat(100));		
		name = "고양이";
		System.out.println(name);
		
		System.out.println("-".repeat(100));
		name = "강아지";
		System.out.println(name);
		
		// String name = "박쥐"; ▶ 변수 초기화
		
		System.out.println("-".repeat(100));
		
//		String firstName;
//		String lastName;
//		String fullName;
	
		firstName = "영범";
		lastName = "오";
		
		System.out.println(lastName + " " + firstName);
		
		System.out.println("-".repeat(100));
		fullName = lastName + " " + firstName;
		System.out.println(fullName);
	
		int a = 50;
		int b = 70;
		System.out.println(a + b);
		System.out.println("a" + "b");
		System.out.println('a' + 'b');
		
		// toggle 기능: 여러 블록을 잡아버리고 Ctrl + /
		
	}

}
