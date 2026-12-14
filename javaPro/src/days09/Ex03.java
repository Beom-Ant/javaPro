package days09;

import java.util.Arrays;

/**
 * @author beom
 * @date 2026. 12. 3. 오후 2:05:52
 * @subject 정렬(sort) 
 * @content  ㄴ 특정 기준에 맞게 데이터를 열거하는 알고리즘
 * 		     ㄴ 오름차순 정렬( [Asc]ending sort )
 * 				  1 2 3 4 5 6 7 8 9
 * 				  a b c d e f g h i
 * 				  가 나 다 라 마 바 사 
 * 				  작은 값 -> 큰 값(오름차순)
 * 
 * 			  	내림차순 정렬( [Desc]ending sort )
 * 				  큰 값 -> 작은 값(내림차순)
 */

public class Ex03 {

	public static void main(String[] args) {
		
		// 배열 초기화
		int [] m = {3, 5, 7, 2, 4} ;
		System.out.println(Arrays.toString(m));
		// Arrays: 배열을 다루는 여러 메서드(기능)를 갖고 있는 클래스
//		Arrays.sort(m);
//		System.out.println(Arrays.toString(m));
		bubbleSort(m);
		
		
		
		
	} // main
	
	// 버블정렬
	private static void bubbleSort(int[] m) {
		  // 3 5 2 4 1
	      // 3 2   4   1 [5]        1회전 했을 때의 결과
	      // 2 3   1 [4] [5]        2회전 했을 때의 결과
	      // 2 1 [3] [4] [5]        3회전 했을 때의 결과
	      // 1 2 [3] [4] [5]        4회전 했을 때의 결과
	      
	      // 0-1 1-2 2-3 3-4
	      // 0-1 1-2 2-3
	      // 0-1 1-2
	      // 0-1
	      
	      // 0 1 2 3
	      // 0 1 2
	      // 0 1
	      // 0   
	      
	      // i=0 j=0,1,2,3
	      // i=1 j=0,1,2
	      // i=2 j=0,1
	      // i=3 j=0
	      
	      // i+j=3
	      // j = 3-i
	      
	      for (int i = 0; i <= 3; i++) { // 행 갯수
	         for (int j = 0; j <= 3-i; j++) { // 열(별) 갯수
	            System.out.printf("%d-%d ",j, j+1);
	            if( m[j] > m[j+1] ) {
	               
	               System.out.print(" *** ");
	               int temp = m[j];
	               m[j] = m[j+1];
	               m[j+1] = temp;
	            }
	            System.out.println( Arrays.toString(m));
	         }
	         System.out.println();
	      }
	      
	      
	   }

		
	

} // class
