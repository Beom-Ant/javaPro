package days03;

/**
 * @author beom
 * @date 2026. 11. 25. 오전 10:32:45
 * @subject Local Variable(지역변수)에 대하여
 * @content 
 */
public class Ex04_02 {

	public static void main(String[] args) {
		
		int age = 10;
		
		// { } 범위(영역) 연산자
		{
			String name = "오영범";
			System.out.println(name);
		}
		
		// 오류문: name cannot be resolved to a variable
		// System.out.println(name);   → name 변수는 이미 } 통해서 종료되었기 때문에 그 밖에서는 출력 불가 
		
	}
}
