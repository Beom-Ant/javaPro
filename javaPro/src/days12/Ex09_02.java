package days12;

/**
 * @author beom
 * @date 2026. 12. 8. 오후 5:22:20
 * @subject 
 * @content 
 */
public class Ex09_02 {

	public static void main(String[] args) {

		// 좌표 3개 필요
		//		Point [] ps = new Point[3]; // 클래스(Point) 자료형으로 한 배열
		//		ps[0] = new Point(1,2);
		//		ps[1] = new Point(4,5);
		//		ps[2] = new Point(7,8);

		// 클래스 배열 초기화
		Point [] ps = {
				new Point(1,2)
				, new Point(4,5)
				, new Point(7,8)
		};

		for (int i = 0; i < ps.length; i++) {
			ps[i].dispPoint();
		}


	} // main

} // class
