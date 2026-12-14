package days13;

import days12.Point;

/**
 * @author beom
 * @date 2026. 12. 9. 오후 4:17:30
 * @subject 상속관계
 * @content 	A 클래스			▶			B 클래스
 * 				필드							A필드, B필드
 * 				메서드						A메서드, B메서드
 * 
 * 				부모클래스(Super클래스)  			자식클래스(Sub클래스)
 */
public class Ex07 {

	public static void main(String[] args) {
		
		Point3D p1 = new Point3D(1, 2, 3);
		p1.dispPoint3D();
		
		Point3D p2 = new Point3D(100, 200, 300);
		p2.dispPoint3D();
		
		p1.plusPoint3D(p2).dispPoint3D();
	}
	
}
