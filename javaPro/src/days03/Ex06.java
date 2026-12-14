package days03;


/**
 * @author beom
 * @date 2026. 11. 25. 오전 11:46:29
 * @subject 두 값의 위치 바꾸기
 * @content 
 */
public class Ex06 {

	public static void main(String[] args) {
		
		int x = 10;
		int y = 20;
		
		System.out.printf("> x=%d, y=%d\n",x,y);
		
		// 두 기억공간의 값 바꾸는 코딩
		{
		int i = x; 
		x = y;
		y = i;
		}
		
		System.out.printf("> x=%d, y=%d\n",x,y);
		
		
		int a = 150;
		int b = 200;
		
		System.out.printf("> a=%d, b=%d\n", a, b);
		
		{
			int c = a;
			a = b;
			b = c;
			}
		System.out.printf("> a=%d, b=%d\n", a, b);
	}

}
