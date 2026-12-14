package days13;

/**
 * @author beom
 * @date 2026. 12. 9. 오전 10:31:39
 * @subject 
 * @content 
 */
public class Ex03 {

	public static final double PI = 3.141592653589793;
	// static 역할: 이 값을 객체마다 따로 두지 않고, 클래스에 하나만 두어 모두가 공유한다. 그대로 메모리에 올린다. 객체 생성 x
	// final 역할: double pi 값을 상수로 설정
	// 필드에서 final 사용 시 초기화 해줘야 함.(생성자에서도 가능 , 단 static 있을 시 생성자에서 할 수 없음)

	public static void main(String[] args) {
		

		// 변수와 상수
		final double PI = 3.141592653589793;
		
		// 리터럴(저장공간이 아닌 값 자체)
		// 100, 'A', true or false 등 등

		test(100);

	} // main
	private static void test(final int i) {
		
		
		System.out.println(i);
		
	}

	
	
		
	

} // class
