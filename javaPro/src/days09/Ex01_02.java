package days09;

/**
 * @author beom
 * @date 2026. 12. 3. 오전 9:34:52
 * @subject 
 * @content 
 */

public class Ex01_02 {

	public static void main(String[] args) {

		/*
		int result = sum(250);
		System.out.println(result);
		System.out.println(sum(250));
		 */


	} // main 
	public static int sum(int n) {
		int result = 0;
		for (int i = 1; i <= n; i++) {
			result += i;
		}
		return result;

	}

	// 암기할 것~!
	public static int recursiveSum(int n) {
		if(n == 1) return 1;
		else	   return n + recursiveSum(n-1);
	}



} // class

