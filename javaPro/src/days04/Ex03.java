package days04;

/**
 * @author beom
 * @date 2026. 11. 26. 오전 11:09:46
 * @subject 오버플로우, 언더플로우
 * @content 
 */

public class Ex03 {
	
	public static void main(String[] args) {
		
		// 할당 가능 범위를 벗어나면 태초로 돌아감.
		int i = 2147483647;
		int j = i+1;		
		System.out.println(j);
		
		int k = 2147483647;
		long q = k + 1L; // 그릇의 크기를 높일 때에는 그릇만이 아닌 그 그릇에 담길 값도 함께 올려줘야댐
		System.out.println(q);
		
		/*
		기본형 -> 기능(메서드) 구현한 물건(클래스) : 래퍼(Wraper) 클래스
		int 기본형 -> Integer 클래스
		int a = Integer.MAX_VALUE; // 2147483647
		int b = Integer.MIN_VALUE; // -2147483648
		*/
		
	}

}
