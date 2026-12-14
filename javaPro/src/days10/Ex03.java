package days10;

public class Ex03 {
	
	public static void main(String[] args) {
		
		Ex03 ex = new Ex03(); // 클래스명 + 객체명 = new + 클래스명 + ();
		int result = ex.sum(15, 67); // 리턴자료형 변수명 = 객체명.메서드명();
		System.out.println(result); // System.out.println(변수명);
		

		
	} // main 메서드
	
	int sum(int a, int b) { // 접근지정자, 기타제어자는 생략했음
		return(a+b); // 합을 구해야하니까 리턴 有
	} // sum 메서드
	
	

	
	
} // class
