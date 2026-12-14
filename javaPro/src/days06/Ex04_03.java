package days06;

public class Ex04_03 {

	public static void main(String[] args) {
		// 5개의 정수 중에 가장 큰 값을 찾아서 출력
		int a = 1, b = 5, c = 10, d = 4, e = 3;

		/* [1]
		int max = a > b ? a : b;
		max = max > c ? max : c;
		max = max > d ? max : d;
		max = max > e ? max : e;
		*/
		
		int max = Math.max(a, b);
		max = Math.max(max, c);
		max = Math.max(max, d);
		max = Math.max(max, e);
		
		System.out.println(max);
		

	} // main
} // class



