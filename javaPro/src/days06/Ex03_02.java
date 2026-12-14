package days06;

public class Ex03_02 {
	
	public static void main(String[] args) {
		// 10명의 학생의 이름을 저장할 배열(names)를 선언하세요.
		// 자료형 [] 배열명(변수명) = new 자료형 [배열크기]
		
		String [] names = new String[10];
		names[3] = "이창익";
		System.out.println(names[3]);
		
		// 배열 크기 알아올때 코딩: 배열명.length
		System.out.println(names.length);
		
		
		// 마지막 요소에 본인 이름을 할당하고 출력하는 코딩
		int size = names.length;
		names[size-1] = "오영범";
	 	
		
	}

}
